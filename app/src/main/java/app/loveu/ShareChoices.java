package app.loveu;
import android.widget.*;
import org.json.*;
final class ShareChoices {
 interface Format {String text(JSONObject data);}
 final JSONObject raw;final String type;int scope;boolean time=true,tags=true;JSONObject shown;
 ShareChoices(MainActivity a,LinearLayout box,JSONObject original,String kind,TextView details,Format format)throws Exception{
  raw=new JSONObject(original.toString());type=kind;
  Runnable update=()->{shown=null;a.attempt(()->{JSONObject data=SharedCoupleRecords.project(raw,type,scope,time,tags);details.setText(format.text(data));shown=data;});};
  if("sex".equals(kind)){
   box.removeView(details);
   String[] names={"不分享地点","仅城市","场所名","精确坐标（仅本次）"};
   RadioGroup group=new RadioGroup(a);
   for(int i=0;i<4;i++){RadioButton b=new RadioButton(a);b.setText(Language.ui(names[i]));b.setTextColor(a.ink);b.setId(android.view.View.generateViewId());b.setMinHeight(a.dp(46));group.addView(b);if(i==0)b.setChecked(true);}
   group.setOnCheckedChangeListener((g,id)->{scope=g.indexOfChild(g.findViewById(id));update.run();});box.addView(group);
   for(boolean isTime:new boolean[]{true,false}){
    CheckBox c=new LanguageViews.Check(a);c.setText(isTime?"包含具体时间":"包含感受与标签");Ui.styleToggle(c);c.setChecked(true);box.addView(c);
    c.setOnCheckedChangeListener((v,on)->{if(isTime)time=on;else tags=on;update.run();});
   }
   box.addView(a.text("对方将看到",16,a.berry));box.addView(details);
  }
  update.run();
 }
 JSONObject reviewed()throws Exception{
  if(shown==null)throw new IllegalStateException("请重新核对分享内容");
  return new JSONObject(shown.toString());
 }
}
