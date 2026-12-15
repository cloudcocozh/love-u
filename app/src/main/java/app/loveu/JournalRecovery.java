package app.loveu;

import android.app.AlertDialog;
import android.widget.*;
import java.util.*;
import java.time.*;
import org.json.*;

/** All operations prepare a fresh vault snapshot and commit only after validation. */
final class JournalRecovery {
 static final String[] KEYS={"events","menstrualSelf","menstrualPartner"};
 static final String[] LABELS={"亲密记录","我的经期","为 TA 记录的经期"};
 static final long AGE=30L*86400000;
 static int index(String key) throws Exception {
  int n=Arrays.asList(KEYS).indexOf(key);if(n<0)throw new JSONException("未知记录类型");return n;
 }
 static JSONArray rows(JSONObject r,String k)throws Exception{
  if(r.isNull(k))return new JSONArray();return r.getJSONArray(k);
 }
 static boolean prune(JSONObject r,long now)throws Exception{
  JSONArray a=rows(r,"recentlyDeleted");int count=a.length();
  for(int i=count-1;i>=0;i--)if(a.getJSONObject(i).getLong("at")<=now-AGE)a.remove(i);
  if(a.length()==count)return false;
  if(a.length()==0)r.remove("recentlyDeleted");return true;
 }
 static void move(JSONObject r,String key,String id,long now)throws Exception{
  index(key);prune(r,now);JSONArray src=rows(r,key),bin=rows(r,"recentlyDeleted");
  for(int i=0;i<src.length();i++)if(id.equals(src.getJSONObject(i).getString("id"))){
   JSONObject item=new JSONObject().put("bucket",key).put("at",now).put("token",UUID.randomUUID().toString()).put("data",src.getJSONObject(i));
   bin.put(item);r.put("recentlyDeleted",bin);src.remove(i);return;
  }
  throw new IllegalStateException("记录已变更，请刷新");
 }
 static void commit(MainActivity a,JSONObject r)throws Exception{
  if(a.locked||a.isFinishing()||a.isDestroyed())throw new IllegalStateException("请先解锁");
  a.vault.write(r);a.root=r;a.workbuddyInsights=null;
 }
 static void remove(MainActivity a,String key,String id)throws Exception{
  JSONObject r=a.vault.read();move(r,key,id,System.currentTimeMillis());commit(a,r);
 }
 static void deleteEvent(MainActivity a,Domain.Event e){
  a.confirm("将 "+e.date+" "+a.val(e.time)+" 移到最近删除？30 天内可恢复。已分享的副本请单独撤回。",()->a.attempt(()->{remove(a,"events",e.id);a.show();}));
 }
 static PeriodAnalysis.Entry entry(JSONObject p)throws Exception{
  return new PeriodAnalysis.Entry(p.getString("start"),p.isNull("end")?null:p.getString("end"));
 }
 static class Plan {
  final JSONObject result;
  int[] added=new int[3], duplicates=new int[3],conflicts=new int[3];
  StringBuilder detail=new StringBuilder();int total;
  Plan(JSONObject current,JSONObject source,boolean[] include)throws Exception{
   result=new JSONObject(current.toString());
   for(int k=0;k<3;k++){
    if(!include[k])continue;
    String key=KEYS[k];JSONArray dest=rows(result,key),incoming=rows(source,key);
    HashMap<String,JSONObject> ids=new HashMap<>();List<PeriodAnalysis.Entry> periods=new ArrayList<>();
    for(int i=0;i<dest.length();i++){JSONObject p=dest.getJSONObject(i);ids.put(p.getString("id"),p);if(k>0)periods.add(entry(p));}
    JSONArray bin=rows(result,"recentlyDeleted");
    for(int i=0;i<bin.length();i++){JSONObject t=bin.getJSONObject(i);if(key.equals(t.getString("bucket")))ids.putIfAbsent(t.getJSONObject("data").getString("id"),t);}
    for(int i=0;i<incoming.length();i++){
     JSONObject row=incoming.getJSONObject(i);String id=row.getString("id");
     if(id.trim().isEmpty())throw new JSONException("备份缺少记录编号");
     if(k==0)Vault.eventFromJson(row);
     else PeriodAnalysis.validate(entry(row),Collections.emptyList(),LocalDate.now());
     JSONObject old=ids.get(id);
     if(old!=null&&old.toString().equals(row.toString())){duplicates[k]++;continue;}
     boolean conflict=old!=null;
     if(!conflict&&k!=0)try{PeriodAnalysis.validate(entry(row),periods,LocalDate.now());}catch(IllegalArgumentException ex){conflict=true;}
     if(conflict){
      conflicts[k]++;if(detail.length()<1500)detail.append("\n").append(LABELS[k]).append(" · ").append(row.optString(k==0?"date":"start"));continue;
     }
     if(k>0)periods.add(entry(row));ids.put(id,row);dest.put(row);added[k]++;total++;
    }
    if(added[k]>0)result.put(key,dest);
   }
  }
  String summary(){
   StringBuilder b=new StringBuilder();
   for(int i=0;i<3;i++)b.append(LABELS[i]).append("\n新增 ").append(added[i]).append("　重复 ").append(duplicates[i]).append("　冲突 ").append(conflicts[i]).append("\n\n");
   return b+"仅合并新增项，保留本机设置、配对和 PIN。"+(detail.length()==0?"":"\n冲突项保留本机版本"+detail);
  }
 }
 static void resolve(JSONObject r,String token,boolean restore,long now)throws Exception{
  prune(r,now);JSONArray bin=rows(r,"recentlyDeleted");
  for(int i=0;i<bin.length();i++){
   JSONObject t=bin.getJSONObject(i);if(!t.getString("token").equals(token))continue;
   String key=t.getString("bucket");index(key);bin.remove(i);
   if(restore){
    Plan p=new Plan(r,new JSONObject().put(key,new JSONArray().put(t.getJSONObject("data"))),new boolean[]{true,true,true});
    if(p.total!=1)throw new IllegalStateException("与本机记录冲突，请先核对日期和时间");
    r.put(key,p.result.getJSONArray(key));
   }
   if(bin.length()==0)r.remove("recentlyDeleted");return;
  }
  throw new IllegalStateException("记录已处理或过期");
 }
 static void display(MainActivity a,AlertDialog d){
  a.dialogs.add(d);d.show();if(a.workbuddy())WorkbuddyUi.decorate(d);
 }
 static ScrollView scroll(MainActivity a,LinearLayout content){
  content.setPadding(a.dp(20),a.dp(12),a.dp(20),a.dp(20));ScrollView s=new ScrollView(a);s.setVerticalScrollBarEnabled(false);s.addView(content);return s;
 }
 static void trash(MainActivity a){a.attempt(()->{
  if(a.locked)return;JSONArray bin=rows(a.root,"recentlyDeleted");LinearLayout box=a.column();
  AlertDialog d=new LanguageDialog(a).setTitle("最近删除").setView(scroll(a,box)).setNegativeButton("关闭",null).create();
  box.addView(a.text(bin.length()==0?"暂无已删除记录":"本机保留 30 天，恢复后不会自动分享。",14,a.muted));
  for(int i=bin.length()-1;i>=0;i--){
   JSONObject item=bin.getJSONObject(i),data=item.getJSONObject("data");int k=index(item.getString("bucket"));String token=item.getString("token");
   String title=LABELS[k]+" · "+(k==0?data.getString("date")+" "+(data.isNull("time")?"":data.getString("time")):data.getString("start"));
   box.addView(a.text(title,15,a.ink));box.addView(a.text("剩余 "+Math.max(1,(item.getLong("at")+AGE-System.currentTimeMillis()+86399999)/86400000)+" 天",12,a.muted));
   LinearLayout line=new LinearLayout(a);box.addView(line);
   for(boolean restore:new boolean[]{true,false}){
    Button b=a.button(restore?"恢复":"彻底删除",()->a.confirm((restore?"恢复 ":"永久删除，无法撤销\n")+title+"？",()->a.attempt(()->{
     JSONObject latest=a.vault.read();resolve(latest,token,restore,System.currentTimeMillis());commit(a,latest);d.dismiss();a.workbuddyPeriod=null;a.show();trash(a);
    })));line.addView(b,new LinearLayout.LayoutParams(0,-2,1));
   }
  }
  display(a,d);
 });}
 static void preview(MainActivity a,JSONObject source)throws Exception{
  LinearLayout box=a.column();boolean[] on={true,true,true};TextView info=a.text("",14,a.ink);
  AlertDialog d=new LanguageDialog(a).setTitle("恢复预览").setView(scroll(a,box)).setNegativeButton("取消",null).setPositiveButton("合并新增项",null).create();
  Plan[] shown={null};
  Runnable update=()->{d.getButton(-1).setEnabled(false);a.attempt(()->{
   shown[0]=new Plan(a.root,source,on);info.setText(shown[0].summary());d.getButton(-1).setEnabled(shown[0].total>0);
  });};
  for(int i=0;i<3;i++){final int k=i;CheckBox c=new LanguageViews.Check(a);c.setText(LABELS[i]);c.setChecked(true);Ui.styleToggle(c);box.addView(c);c.setOnCheckedChangeListener((v,checked)->{on[k]=checked;update.run();});}
  box.addView(info);display(a,d);update.run();
  d.getButton(-1).setOnClickListener(v->a.attempt(()->{
   Plan p=new Plan(a.vault.read(),source,on);
   if(!p.summary().equals(shown[0].summary())){update.run();throw new IllegalStateException("资料发生变化，请重新核对");}
   if(p.total==0)return;commit(a,p.result);d.dismiss();a.workbuddyPeriod=null;a.show();
   Toast.makeText(a,"已合并 "+p.total+" 条记录",Toast.LENGTH_LONG).show();
  }));
 }
}
