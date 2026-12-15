package app.loveu;
import android.app.*;
import android.graphics.*;
import android.view.*;
import android.widget.*;
import java.util.*;
import java.time.*;
import java.time.format.*;
import org.json.*;

final class Tide {
 static final String[] colors={"rose","teal","gold"};
 static int hue(MainActivity a){return Math.max(0,Arrays.asList(colors).indexOf(a.settings().optString("tidePalette","rose")));}
 static final int[][] theme={{0xffa93259,0xffec8b8b,0xfffae3e7,0xfffcf8f8,0xffffffff,0xff30202f,0xff776771,0xffeadfe3,0xfff2eaec,0xffffffff},
{0xff126b6b,0xff62c7b9,0xffd8f0eb,0xfff4faf8,0xffffffff,0xff163738,0xff557172,0xffd6e5e2,0xffe2eeeb,0xffffffff},
{0xff965018,0xfff1ad50,0xfffae7cd,0xfffffbf5,0xffffffff,0xff392716,0xff7a644f,0xffeadfce,0xfff4ecdf,0xffffffff},
{0xffffa3b9,0xffd45885,0xff492a3d,0xff1d1720,0xff2c222e,0xfffff1f4,0xffcbb6c1,0xff463642,0xff392b39,0xff311828},
{0xff82dec9,0xff2c928e,0xff1d4543,0xff101f22,0xff1a3033,0xffe7fcf6,0xffa4c4bf,0xff30494c,0xff243c40,0xff103530},
{0xffffcb81,0xffce8143,0xff4d3724,0xff241c18,0xff342923,0xfffff4e6,0xffd4beac,0xff513e31,0xff473528,0xff362316}};
 static void apply(MainActivity a){
  WorkbuddyUi.apply(a,"rose",a.settings().optString("tideMode","system"));
  int[] t=theme[hue(a)+(Ui.DARK?3:0)];
  Ui.BERRY=t[0];Ui.HERO_END=t[0];Ui.HERO_START=t[1];Ui.PINK=t[2];Ui.BG=t[3];Ui.SURFACE=t[4];Ui.INK=t[5];Ui.MUTED=t[6];Ui.BORDER=t[7];Ui.ON_ACCENT=t[9];WorkbuddyUi.SUBTLE=t[6];
 }
 static void setting(MainActivity a,String key,Object value){
  a.attempt(()->{if(a.locked)return;a.settings().put(key,value);a.vault.write(a.root);a.workbuddyInsights=null;a.workbuddyPeriod=null;a.show();});
 }
 static LinearLayout.LayoutParams weight(){return new LinearLayout.LayoutParams(0,-2,1);}
 static TextView bold(MainActivity a,String label,int size){TextView t=a.text(label,size,a.ink);WorkbuddyUi.strong(t);return t;}
 static LinearLayout panel(MainActivity a){
  LinearLayout b=WorkbuddyUi.card(a);b.setPadding(a.dp(6),a.dp(3),a.dp(6),a.dp(3));a.content.addView(b);return b;
 }
 static LinearLayout group(MainActivity a,String name){TextView t=bold(a,name,16);t.setPadding(0,a.dp(8),0,a.dp(10));a.content.addView(t);return panel(a);}
 static void line(MainActivity a,LinearLayout b,String name,String value,Runnable run){if(b.getChildCount()>0)b.addView(WorkbuddyUi.line(a));LinearLayout row=(LinearLayout)WorkbuddyUi.row(a,name,value,run);
  int id=name.contains("地点")||name.contains("定位")?R.drawable.tide_pin:name.contains("经")||name.contains("姨妈")?R.drawable.tide_drop:name.contains("时间")?R.drawable.tide_clock:name.contains("分享")?R.drawable.tide_send:name.contains("最近删除")?R.drawable.tide_trash:name.contains("外观")?R.drawable.tide_moon:name.contains("备份")?R.drawable.tide_save:name.contains("语言")?R.drawable.tide_book:name.contains("隐私")?R.drawable.tide_lock:name.contains("偏好")?R.drawable.tide_user:R.drawable.tide_edit;
  ImageView v=symbol(a,id,a.berry,8);v.setBackground(a.shape(Ui.PINK,13));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(a.dp(34),a.dp(34));p.rightMargin=a.dp(10);row.addView(v,0,p);b.addView(row);}
 static LinearLayout hero(MainActivity a,int size,int wash){
  LinearLayout box=a.column();box.setBackground(new TideArt(hue(a),wash));box.setMinimumHeight(a.dp(size));box.setPadding(a.dp(18),a.dp(16),a.dp(18),a.dp(16));
  LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(-1,-2);p.bottomMargin=a.dp(12);a.content.addView(box,p);return box;
 }
 static android.graphics.drawable.Drawable icon(MainActivity a,int id,int tint){
  android.graphics.drawable.Drawable d=a.getDrawable(id).mutate();d.setTint(tint);d.setBounds(0,0,a.dp(19),a.dp(19));return d;
 }
 static ImageView symbol(MainActivity a,int id,int tint,int padding){
  ImageView v=new ImageView(a);v.setImageDrawable(icon(a,id,tint));int pad=a.dp(padding);v.setPadding(pad,pad,pad,pad);return v;
 }
 static void bar(MainActivity a,String title,String action,Runnable task){
  LinearLayout l=new LinearLayout(a);l.setGravity(Gravity.CENTER_VERTICAL);TextView t=bold(a,title,23);
  if(title.equals("Love U")){l.addView(Studio.logo(a,32));t.setPadding(a.dp(9),0,0,0);t.setTypeface(Typeface.SERIF,Typeface.BOLD_ITALIC);t.setTextSize(28);}
  l.addView(t,weight());if(task!=null){int id=title.equals("Love U")?R.drawable.tide_eye:title.equals("洞察")?R.drawable.tide_list:title.equals("日历")?R.drawable.tide_search:R.drawable.tide_moon;
   ImageView b=symbol(a,id,title.equals("Love U")&&a.tideHidden?a.berry:a.ink,13);b.setBackground(a.shape(Ui.SURFACE,24));b.setContentDescription(Language.ui(action));b.setFocusable(true);b.setOnClickListener(v->task.run());l.addView(b,new LinearLayout.LayoutParams(a.dp(48),a.dp(48)));}
  l.setPadding(0,0,0,a.dp(10));a.content.addView(l);
 }
 static void pair(MainActivity a,LinearLayout box,String x,Runnable one,String y,Runnable two){
  LinearLayout row=new LinearLayout(a);row.setBaselineAligned(false);
  for(int i=0;i<2;i++){Button b=a.button(i==0?x:y,i==0?one:two);
   int id=i==0?(x.equals("搜索")?R.drawable.tide_search:R.drawable.tide_plus):y.equals("补记")?R.drawable.tide_edit:R.drawable.tide_play;
   b.setCompoundDrawablesRelative(icon(a,id,i==0?Ui.ON_ACCENT:a.ink),null,null,null);b.setCompoundDrawablePadding(a.dp(4));
   b.setTextColor(i==0?Ui.ON_ACCENT:a.ink);b.setBackground(a.shape(i==0?a.berry:Ui.SURFACE,16));
   LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,a.dp(50),1);if(i==1)p.leftMargin=a.dp(10);row.addView(b,p);
  }box.addView(row);
 }
 static View nav(MainActivity a){
  LinearLayout nav=new LinearLayout(a);nav.setTag("workbuddy-nav");nav.setBackground(a.shape(Ui.SURFACE,24));nav.setPadding(a.dp(4),a.dp(4),a.dp(4),a.dp(4));
  for(String name:new String[]{"今天","日历","洞察","爱人","我的"}){
   boolean active=a.tab.equals(name);LinearLayout item=a.column();item.setGravity(Gravity.CENTER);item.setSelected(active);item.setFocusable(true);
   int tint=active?a.berry:a.muted;
   ImageView iv=symbol(a,name.equals("今天")?R.drawable.tide_home:name.equals("日历")?R.drawable.tide_cal:name.equals("洞察")?R.drawable.tide_chart:name.equals("爱人")?R.drawable.tide_heart:R.drawable.tide_user,tint,0);item.addView(iv,new LinearLayout.LayoutParams(a.dp(22),a.dp(22)));
   TextView label=a.text(name,11,tint);label.setGravity(Gravity.CENTER);label.setSingleLine(true);label.setAutoSizeTextTypeUniformWithConfiguration(9,12,1,2);
   item.addView(label,new LinearLayout.LayoutParams(-1,a.dp(22)));
   if(active)item.setBackground(a.shape(Ui.PINK,20));item.setContentDescription(Language.ui(name));item.setOnClickListener(v->{if(a.tab.equals(name))return;a.workbuddyPage="";a.workbuddyBack.clear();a.tab=name;a.workbuddyPeriod=null;a.tideReturn=false;a.show();});
   nav.addView(item,new LinearLayout.LayoutParams(0,a.dp(56),1));
  }return nav;
 }
 static void home(MainActivity a){
  boolean hide=a.tideHidden;
  bar(a,"Love U",hide?"显示":"隐藏",()->{a.tideHidden=!a.tideHidden;a.show();});
  LocalDate now=LocalDate.now();boolean active=a.root.optJSONObject("timer")!=null;
  LinearLayout box=hero(a,200,1);TextView date=bold(a,now.format(DateTimeFormatter.ofPattern("dd  /  MM",Locale.ROOT)),31);date.setTypeface(Typeface.SERIF);box.addView(date);
  box.addView(a.text(now.getDayOfWeek().getDisplayName(TextStyle.FULL,a.getResources().getConfiguration().getLocales().get(0))+"  ·  "+now.getYear(),13,a.ink));
  box.addView(new View(a),new LinearLayout.LayoutParams(-1,a.dp(46)));
  pair(a,box,"记一次",a::quickSave,active?"查看计时":"开始计时",()->{if(active)a.navigateWorkbuddy("计时");else a.startTimer();});
  if(hide){LinearLayout safe=panel(a);line(a,safe,"记录已隐藏","显示",()->{a.tideHidden=false;a.show();});return;}
  a.viewSnapshot(()->{
   List<Domain.Event> es=RecordSearch.find(a.events(),"",false);
   List<Domain.Event> current=new ArrayList<>();String month=YearMonth.now().toString();for(Domain.Event e:es)if(e.date.startsWith(month))current.add(e);
   Analytics.Summary data=Analytics.analyze(current,YearMonth.now().atDay(1),now);
   LinearLayout summary=panel(a);summary.setOrientation(LinearLayout.HORIZONTAL);summary.setGravity(Gravity.CENTER_VERTICAL);summary.setPadding(a.dp(6),a.dp(14),a.dp(6),a.dp(14));
   long mins=Math.round(data.totalDurationMillis/60000d);
   String[] values={""+data.base.events,""+data.base.days,data.base.knownDurations==0?"—":(mins>=60?mins/60+"h ":"")+mins%60+"m"};
   for(int i=0;i<3;i++){
    if(i>0){View v=new View(a);v.setBackgroundColor(Ui.BORDER);summary.addView(v,new LinearLayout.LayoutParams(a.dp(1),a.dp(28)));}
    LinearLayout cell=a.column();cell.setGravity(Gravity.CENTER);
    TextView n=a.text(values[i],24,a.ink);n.setGravity(Gravity.CENTER);n.setTypeface(Typeface.SERIF);n.setSingleLine(true);n.setAutoSizeTextTypeUniformWithConfiguration(13,25,1,2);cell.addView(n,new LinearLayout.LayoutParams(-1,a.dp(33)));
    TextView caption=a.text(new String[]{"本月次数","记录天数","已知时长"}[i],12,a.muted);caption.setGravity(Gravity.CENTER);cell.addView(caption);summary.addView(cell,weight());
   }
   LinearLayout cycle=panel(a);cycle.setOrientation(LinearLayout.HORIZONTAL);cycle.setGravity(Gravity.CENTER_VERTICAL);cycle.addView(new WorkbuddyDrop(a),new LinearLayout.LayoutParams(a.dp(36),a.dp(36)));cycle.addView(WorkbuddyUi.row(a,WorkbuddyScreens.periodLabel(a),WorkbuddyScreens.periodSubtitle(a),()->WorkbuddyScreens.openPeriod(a)),weight());
   LinearLayout head=new LinearLayout(a);head.setGravity(Gravity.CENTER_VERTICAL);head.addView(bold(a,"最近记录",17),weight());int pending=0;for(Domain.Event e:es)if(e.detailsPending)pending++;
   if(pending>0){Button b=a.button("待补充 "+pending,a::pendingList);WorkbuddyUi.flat(b);head.addView(b,new LinearLayout.LayoutParams(a.dp(96),a.dp(48)));}
   Button all=a.button("全部",()->a.navigateWorkbuddy("全部记录"));WorkbuddyUi.flat(all);all.setTextColor(a.berry);head.addView(all,new LinearLayout.LayoutParams(a.dp(64),a.dp(48)));a.content.addView(head);
   LinearLayout list=panel(a);if(es.isEmpty())line(a,list,"还没有记录","记一次",a::quickSave);
   for(int i=0;i<Math.min(es.size(),3);i++)record(a,list,es.get(i));
  });
 }
 static String place(MainActivity a,Domain.Event e){
  String name=PlaceLabel.summary(e.place);if(name==null)return "未记录地点";
  JSONObject aliases=a.settings().optJSONObject("placeAliases");
  return aliases==null?name:aliases.optString(e.place,name);
 }
 static void record(MainActivity a,LinearLayout list,Domain.Event e){
  if(list.getChildCount()>0)list.addView(WorkbuddyUi.line(a));
  LinearLayout row=new LinearLayout(a);row.setGravity(Gravity.CENTER_VERTICAL);row.setPadding(a.dp(10),a.dp(12),a.dp(8),a.dp(12));
  LinearLayout time=a.column();time.addView(bold(a,e.time==null?"—":e.time,14));time.addView(a.text(e.date.substring(5),12,a.muted));row.addView(time,new LinearLayout.LayoutParams(a.dp(77),-2));
  View stripe=new View(a);stripe.setBackground(a.shape(Ui.HERO_START,3));row.addView(stripe,new LinearLayout.LayoutParams(a.dp(3),a.dp(30)));
  LinearLayout center=a.column();center.setPadding(a.dp(14),0,0,0);center.addView(bold(a,Language.raw(place(a,e)),14));
  center.addView(a.text((e.durationMillis==null?"":String.format(Locale.CHINA,"%.1f 分钟  ·  ",e.durationMillis/60000d))+(e.detailsPending?"待补充":e.protection==null?"已记录":e.protection),12,a.muted));
  row.addView(center,weight());row.addView(a.text(" ›",22,a.muted));row.setOnClickListener(v->a.recordActions(e));list.addView(row);
 }
 static void preferences(MainActivity a){
  bar(a,"我的","外观",()->a.navigateWorkbuddy("外观"));
  LinearLayout b=panel(a);line(a,b,"个人偏好","我与 TA",()->a.navigateWorkbuddy("偏好"));line(a,b,"默认记录模板","",a::defaults);line(a,b,WorkbuddyScreens.periodLabel(a),WorkbuddyScreens.periodSubtitle(a),()->WorkbuddyScreens.openPeriod(a));
  b=group(a,"隐私与资料");line(a,b,"隐私与解锁",a.settings().has("pinHash")?"已保护":"",()->a.navigateWorkbuddy("隐私"));line(a,b,"备份与恢复","",()->a.navigateWorkbuddy("资料管理"));line(a,b,"最近删除","",()->JournalRecovery.trash(a));
  b=group(a,"使用偏好");line(a,b,"外观与风格","潮汐",()->a.navigateWorkbuddy("外观"));line(a,b,"语言 / Language",Language.name(a),()->Language.choose(a));line(a,b,"定位检查","",()->LocationDiagnostics.show(a));
 }
 static void data(MainActivity a){
  LinearLayout b=group(a,"加密备份");line(a,b,"创建加密备份","独立密码",()->a.navigateWorkbuddy("备份"));line(a,b,"恢复加密备份","预览",()->a.navigateWorkbuddy("恢复"));
  b=group(a,"CSV");line(a,b,"导入 CSV","",()->a.navigateWorkbuddy("导入"));line(a,b,"导出 CSV","明文",()->a.navigateWorkbuddy("导出"));
 }
 static void appearance(MainActivity a){
  LinearLayout top=hero(a,168,1);top.addView(bold(a,"潮汐",25));top.addView(a.text("Love U",14,a.ink));a.content.addView(bold(a,"配色",17));
  LinearLayout row=new LinearLayout(a);a.content.addView(row);
  for(int i=0;i<3;i++){final int k=i;LinearLayout item=a.column();item.setGravity(Gravity.CENTER);item.setPadding(a.dp(5),a.dp(12),a.dp(5),a.dp(12));View v=new View(a);v.setBackground(new TideArt(i,0));item.addView(v,new LinearLayout.LayoutParams(-1,a.dp(64)));item.addView(a.text(new String[]{"玫瑰","海盐","琥珀"}[i]+(hue(a)==k?" ✓":""),14,hue(a)==k?a.berry:a.ink));item.setOnClickListener(x->setting(a,"tidePalette",colors[k]));row.addView(item,weight());}
  a.content.addView(bold(a,"显示模式",17));LinearLayout modes=new LinearLayout(a);a.content.addView(modes);
  for(int i=0;i<3;i++){String key=new String[]{"light","dark","system"}[i];Button b=a.button(new String[]{"白天","黑夜","跟随系统"}[i],()->setting(a,"tideMode",key));WorkbuddyUi.style(b,key.equals(a.settings().optString("tideMode","system")));LinearLayout.LayoutParams p=new LinearLayout.LayoutParams(0,a.dp(48),1);p.setMargins(a.dp(3),a.dp(8),a.dp(3),a.dp(12));modes.addView(b,p);}
  LinearLayout b=group(a,"界面方案");line(a,b,"潮汐","当前",a::designSettings);line(a,b,"绮光 · 2.1","",()->a.setDesign("lumi"));line(a,b,"WorkBuddy","",()->a.setDesign("workbuddy"));line(a,b,"经典界面","",()->a.setDesign("classic"));
 }
 static void detail(MainActivity a,Domain.Event e){
  a.attempt(()->{
   LinearLayout box=a.column();LinearLayout art=a.column();art.setBackground(new TideArt(hue(a),1));art.setPadding(a.dp(18),a.dp(15),a.dp(18),a.dp(20));art.setMinimumHeight(a.dp(145));
   art.addView(a.text(e.date,14,a.ink));art.addView(bold(a,a.val(e.time),25));art.addView(a.text(Language.raw(place(a,e)),14,a.ink));box.addView(art);
   AlertDialog d=new LanguageDialog(a).setView(JournalRecovery.scroll(a,box)).setNegativeButton("关闭",null).create();
   line(a,box,"查看 / 编辑",a.dur(e.durationMillis),()->{d.dismiss();a.editor(e,false);});
   line(a,box,"补充记录",e.detailsPending?"待补充":"",()->{d.dismiss();a.followup(e.id);});
   if(e.place!=null&&e.place.contains("●")&&PlaceLabel.summary(e.place)!=null&&PlaceLabel.summary(e.place).contains("●"))line(a,box,"本机地点别名","",()->{d.dismiss();alias(a,e);});
   line(a,box,"分享预览","",()->{d.dismiss();a.attempt(()->WorkbuddyCoupleView.preview(a,Vault.eventToJson(e),"sex",false));});
   line(a,box,"移到最近删除","",()->{d.dismiss();JournalRecovery.deleteEvent(a,e);});JournalRecovery.display(a,d);
  });
 }
 static void alias(MainActivity a,Domain.Event e){
  LinearLayout b=a.column();EditText input=a.field(b,"地点别名",place(a,e),1);b.addView(a.text("仅用于本机相同地点的显示，留空恢复原名。",13,a.muted));
  JournalRecovery.display(a,new LanguageDialog(a).setTitle("本机地点别名").setView(JournalRecovery.scroll(a,b)).setNegativeButton("取消",null).setPositiveButton("保存",(d,w)->a.attempt(()->{
   if(a.locked)return;String v=input.getText().toString().trim();if(v.length()>60)throw new IllegalArgumentException("名称过长");JSONObject aliases=a.settings().optJSONObject("placeAliases");if(aliases==null)aliases=new JSONObject();if(v.isEmpty())aliases.remove(e.place);else aliases.put(e.place,v);a.settings().put("placeAliases",aliases);a.vault.write(a.root);a.show();
  })).create());
 }
 static void toggle(MainActivity a,LinearLayout b,String title,String key,boolean fallback){
  Switch s=new LanguageViews.Toggle(a);s.setText(title);Ui.styleToggle(s);s.setMinHeight(a.dp(54));s.setChecked(a.settings().optBoolean(key,fallback));s.setOnCheckedChangeListener((v,on)->setting(a,key,on));b.addView(s);
 }
 static void privacy(MainActivity a){
  LinearLayout b=group(a,"地点");toggle(a,b,"自动获取地点","autoLocation",true);toggle(a,b,"新记录保留精确坐标","retainCoordinates",false);
  line(a,b,"定位检查","",()->LocationDiagnostics.show(a));
 }
 static void records(MainActivity a){
  pair(a,a.content,"搜索",a::searchHistory,"补记",()->a.editor(a.fresh(),true));
  a.attempt(()->{
   List<Domain.Event> es=RecordSearch.find(a.events(),"",false);LinearLayout list=group(a,"全部记录 · "+es.size());int[] n={0};Button more=a.button("加载更多",()->{});
   Runnable next=()->{int end=Math.min(n[0]+40,es.size());while(n[0]<end)record(a,list,es.get(n[0]++));more.setVisibility(n[0]<es.size()?View.VISIBLE:View.GONE);};more.setOnClickListener(v->next.run());next.run();a.content.addView(more);
  });
 }

 static void search(MainActivity a){
  LinearLayout box=a.column();EditText query=a.field(box,"日期、地点、人物、避孕措施或备注","",1);
  LocalDate[] dates=new LocalDate[2];LinearLayout range=new LinearLayout(a);box.addView(range);
  for(int j=0;j<2;j++){int k=j;String title=k==0?"开始日期":"结束日期";Button pick=a.button(title,()->{});
   pick.setOnClickListener(v->{LocalDate day=dates[k]==null?LocalDate.now():dates[k];DatePickerDialog d=new DatePickerDialog(a,(view,y,m,i)->{dates[k]=LocalDate.of(y,m+1,i);pick.setText(dates[k].toString());},day.getYear(),day.getMonthValue()-1,day.getDayOfMonth());a.dialogs.add(d);d.show();});
   range.addView(pick,new LinearLayout.LayoutParams(0,a.dp(48),1));
  }
  CheckBox pending=new LanguageViews.Check(a),sent=new LanguageViews.Check(a);pending.setText("只看待补充");sent.setText("已分享");
  for(CheckBox b:new CheckBox[]{pending,sent}){Ui.styleToggle(b);b.setMinimumHeight(a.dp(44));box.addView(b);}
  LinearLayout results=a.column();Button search=a.button("搜索",()->a.attempt(()->{
   if(a.locked)return;if(dates[0]!=null&&dates[1]!=null&&dates[1].isBefore(dates[0]))throw new IllegalArgumentException("结束日期早于开始日期");
   Set<String> shared=new HashSet<>();JSONObject couple=a.root.optJSONObject("couple"),cards=couple==null?null:couple.optJSONObject("sharedRecords");
   if(cards!=null){Iterator<String> it=cards.keys();while(it.hasNext()){
    JSONObject p=cards.optJSONObject(it.next());if(p!=null&&!p.optBoolean("withdrawn")&&"sex".equals(p.optString("recordType")))shared.add(p.optString("sourceId"));
   }}
   List<Domain.Event> input=a.events();
   
   List<Domain.Event> matches=RecordSearch.find(input,query.getText().toString(),pending.isChecked());
   if(a.settings().has("placeAliases")&&!query.getText().toString().isEmpty())for(Domain.Event e:input)if(e.place!=null&&!matches.contains(e)&&place(a,e).contains(query.getText().toString())&&(!pending.isChecked()||e.detailsPending))matches.add(e);
   matches.removeIf(e->dates[0]!=null&&e.date.compareTo(dates[0].toString())<0||dates[1]!=null&&e.date.compareTo(dates[1].toString())>0||sent.isChecked()&&(couple==null||!shared.contains(couple.optString("id")+":"+e.id)));
   results.removeAllViews();results.addView(bold(a,"找到 "+matches.size()+" 次记录",15));int[] offset={0};
   Button more=a.button("加载更多",()->{});Runnable next=()->{results.removeView(more);int end=Math.min(matches.size(),offset[0]+25);while(offset[0]<end)record(a,results,matches.get(offset[0]++));if(offset[0]<matches.size())results.addView(more);};
   more.setOnClickListener(v->next.run());next.run();
  }));
  WorkbuddyUi.style(search,true);box.addView(search);box.addView(results);
  JournalRecovery.display(a,new LanguageDialog(a).setTitle("搜索历史记录").setView(JournalRecovery.scroll(a,box)).setNegativeButton("关闭",null).create());
 }
}
