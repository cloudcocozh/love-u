package app.loveu;

import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.widget.*;
import java.util.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
import static android.widget.LinearLayout.LayoutParams;

/** An independent journal layout. All writes still use MainActivity's existing flows. */
final class Lumi {
 final MainActivity a;
 final LinearLayout body;
 final int ink=Ui.INK,sub=Ui.MUTED,accent=Ui.BERRY,ivory=0xfffff6ec;
 static final int PLUM=0xff210919;
 static void apply(MainActivity a){
  WorkbuddyUi.apply(a,"rose",a.settings().optString("lumiMode","system"));
  boolean n=Ui.DARK;
  Ui.BG=n?0xff190f19:0xfff9f4f1;Ui.SURFACE=n?0xff2b1c28:0xfffffdfb;
  Ui.BERRY=n?0xffffa4a9:0xffa52548;Ui.INK=n?0xffffefe7:0xff321725;Ui.MUTED=n?0xffc7adb7:0xff775d68;
  Ui.BORDER=n?0xff4c3241:0xffecdfdd;Ui.PINK=n?0xff4b2534:0xffffe4df;
  Ui.HERO_START=0xff782035;Ui.HERO_END=PLUM;
 }
 Lumi(MainActivity a){this.a=a;body=a.content;}
 int d(int n){return a.dp(n);}
 LayoutParams size(int w,int h){return new LayoutParams(w<0?w:d(w),h<0?h:d(h));}
 LayoutParams flex(int h){return new LayoutParams(0,h<0?h:d(h),1);}
 LinearLayout row(){LinearLayout r=new LinearLayout(a);r.setGravity(Gravity.CENTER_VERTICAL);return r;}
 TextView t(String s,int sp,int color){TextView v=a.text(s,sp,color);v.setPadding(0,0,0,0);v.setGravity(Gravity.CENTER_VERTICAL);return v;}
 TextView strong(String s,int sp,int color){TextView v=t(s,sp,color);WorkbuddyUi.strong(v);return v;}
 void pad(View v,int l,int top,int r,int b){v.setPadding(d(l),d(top),d(r),d(b));}
 void space(LinearLayout b,int h){b.addView(new Space(a),size(-1,h));}
 void line(LinearLayout b){View v=new View(a);v.setBackgroundColor(Ui.BORDER);b.addView(v,new LayoutParams(-1,1));}
 void tap(View v,String label,Runnable task){v.setContentDescription(Language.ui(label));v.setFocusable(true);v.setOnClickListener(x->task.run());}
 ImageView tool(int icon,String label,boolean glass,Runnable task){
  ImageView v=Tide.symbol(a,icon,glass?ivory:ink,11);
  v.setBackground(Ui.stroke(glass?0x3c240b15:Ui.SURFACE,glass?0x70ffe9d6:Ui.BORDER,24,a));
  tap(v,label,task);return v;
 }
 void go(String tab){
  a.workbuddyPage="";a.workbuddyBack.clear();a.tab=tab;a.workbuddyPeriod=null;a.show();
 }
 void avatar(LinearLayout b,boolean glass){
  LayoutParams lp=size(42,42);lp.setMarginStart(d(9));b.addView(tool(R.drawable.tide_user,"我的",glass,()->go("我的")),lp);
 }
 LinearLayout title(String label,int icon,String taskName,Runnable task){
  LinearLayout b=row();pad(b,0,6,0,14);b.addView(strong(label,26,ink),flex(46));
  if(task!=null)b.addView(tool(icon,taskName,false,task),size(42,42));
  if(!a.tab.equals("我的"))avatar(b,false);
  body.addView(b);return b;
 }
 Drawable metal(){
  GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xffffb3a5,0xffe8546a,0xffad103c,0xff620f2d});
  g.setCornerRadius(d(40));g.setStroke(d(1),0xffffb8ad);return g;
 }
 View nav(){
  FrameLayout dock=new FrameLayout(a);dock.setTag("workbuddy-nav");dock.setClipChildren(false);
  LinearLayout strip=row();strip.setBackground(Ui.stroke(Ui.SURFACE,Ui.BORDER,32,a));strip.setElevation(d(6));pad(strip,6,0,6,0);
  FrameLayout.LayoutParams lp=new FrameLayout.LayoutParams(-1,d(62),Gravity.BOTTOM);lp.setMargins(d(12),0,d(12),d(6));dock.addView(strip,lp);
  for(String name:new String[]{"今天","日历","","洞察","爱人"}){
   if(name.isEmpty()){strip.addView(new Space(a),size(62,1));continue;}
   boolean on=a.tab.equals(name)||a.tab.equals("经期")&&a.periodOrigin.equals(name);
   LinearLayout key=a.column();key.setGravity(Gravity.CENTER);int color=on?accent:sub;
   key.addView(Tide.symbol(a,Studio.navIcon(name),color,0),size(22,22));TextView label=t(name,11,color);
   label.setGravity(Gravity.CENTER);Studio.fit(label,8,11);if(on)WorkbuddyUi.strong(label);key.addView(label,size(-1,21));
   if(on){View dot=new View(a);dot.setBackground(a.shape(accent,2));key.addView(dot,size(13,3));}
   tap(key,name,()->go(name));key.setSelected(on);strip.addView(key,flex(58));
  }
  ImageView plus=Tide.symbol(a,R.drawable.tide_plus,Color.WHITE,14);plus.setBackground(metal());plus.setElevation(d(10));
  if(android.os.Build.VERSION.SDK_INT>=28)plus.setOutlineSpotShadowColor(0xff9a062f);
  tap(plus,"记一次",a::quickSave);dock.addView(plus,new FrameLayout.LayoutParams(d(56),d(56),Gravity.TOP|Gravity.CENTER_HORIZONTAL));
  dock.setLayoutParams(size(-1,80));return dock;
 }
 void home(){
  LinearLayout hero=a.column();hero.setBackgroundResource(R.drawable.lumi_heart);pad(hero,20,10,16,0);
  int width=(int)(a.getResources().getDisplayMetrics().widthPixels/a.getResources().getDisplayMetrics().density);
  int h=Math.max(242,Math.min(345,width*2/3+10));body.addView(hero,size(-1,h));
  LinearLayout bar=row();bar.addView(Studio.logo(a,30));TextView name=t("Love U",23,ivory);name.setTypeface(Typeface.SERIF,Typeface.BOLD_ITALIC);pad(name,8,0,0,0);
  bar.addView(name,flex(42));bar.addView(tool(R.drawable.tide_eye,a.tideHidden?"显示":"隐藏",true,()->{a.tideHidden=!a.tideHidden;a.show();}),size(42,42));avatar(bar,true);hero.addView(bar);
  LocalDate today=LocalDate.now();Locale locale=Locale.forLanguageTag(Language.code);
  boolean timing=a.root.optJSONObject("timer")!=null;
  hero.addView(new Space(a),new LayoutParams(-1,0,1));
  String shortDay=today.format(DateTimeFormatter.ofPattern("EEEE",locale));
  TextView weekday=t(shortDay+"  ·  "+today.getYear(),12,0xfff5c5b9);weekday.setLetterSpacing(.08f);Studio.fit(weekday,9,12);hero.addView(weekday,size(145,22));
  TextView date=t(timing?"00:00:00":today.format(DateTimeFormatter.ofPattern("MM.dd",Locale.ROOT)),46,ivory);
  date.setTypeface(Typeface.SERIF);Studio.fit(date,18,timing?32:46);hero.addView(date,size(Math.min(163,width/2-24),60));
  if(timing){a.clock=date;a.updateClock();}
  space(hero,7);
  String timer=timing?"查看计时":"开始计时";
  TextView start=strong(timer,14,PLUM);start.setCompoundDrawablesRelative(Tide.icon(a,R.drawable.tide_play,PLUM),null,null,null);
  start.setCompoundDrawablePadding(d(7));pad(start,14,0,14,0);start.setGravity(Gravity.CENTER);Studio.fit(start,9,14);
  start.setBackground(Ui.gradient(0xfffff7df,0xffffbaae,24,a));start.setElevation(d(4));
  tap(start,timer,()->{if(timing)a.navigateWorkbuddy("计时");else a.startTimer();});hero.addView(start,size(Math.min(138,width/2-22),44));
  hero.addView(new Space(a),new LayoutParams(-1,0,1));space(hero,24);
  LinearLayout sheet=a.column();GradientDrawable g=new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,new int[]{Ui.SURFACE,Ui.BG,Ui.BG});
  g.setCornerRadii(new float[]{d(30),d(30),d(30),d(30),0,0,0,0});sheet.setBackground(g);pad(sheet,18,8,18,20);
  LayoutParams overlap=size(-1,-2);overlap.topMargin=-d(24);body.addView(sheet,overlap);
  if(a.tideHidden){sheet.addView(Studio.link(a,"记录已隐藏",()->{a.tideHidden=false;a.show();}));return;}
  a.viewSnapshot(()->{
   java.util.List<Domain.Event> es=RecordSearch.find(a.events(),"",false);
   Analytics.Summary stats=Analytics.analyze(es,today.withDayOfMonth(1),today);
   metrics(sheet,stats);
   LinearLayout cycle=row();cycle.setBackground(Ui.gradient(Ui.PINK,Ui.SURFACE,24,a));pad(cycle,12,10,14,10);
   ImageView drop=Tide.symbol(a,R.drawable.tide_drop,Color.WHITE,10);drop.setBackground(metal());cycle.addView(drop,size(38,38));
   TextView cycleName=strong(WorkbuddyScreens.periodLabel(a),15,ink);pad(cycleName,10,0,4,0);cycle.addView(cycleName,flex(-2));
   TextView info=t(WorkbuddyScreens.periodSubtitle(a),12,accent);info.setMaxWidth(d(118));cycle.addView(info);
   cycle.addView(Tide.symbol(a,R.drawable.tide_right,accent,2),size(19,19));tap(cycle,WorkbuddyScreens.periodLabel(a),()->WorkbuddyScreens.openPeriod(a));sheet.addView(cycle);
   LinearLayout recent=row();TextView title=strong("最近记录",18,ink);recent.addView(title,flex(60));
   int pending=0;for(Domain.Event e:es)if(e.detailsPending)pending++;
   if(pending>0){TextView q=strong("待补充 "+pending,12,accent);pad(q,6,0,12,0);tap(q,"待补充",a::pendingList);recent.addView(q,size(-2,46));}
   TextView all=t("全部",13,sub);all.setGravity(Gravity.CENTER);tap(all,"全部记录",()->a.navigateWorkbuddy("全部记录"));recent.addView(all,size(44,46));
   recent.addView(tool(R.drawable.tide_search,"搜索全部历史",false,a::searchHistory),size(40,40));sheet.addView(recent);
   if(es.isEmpty())sheet.addView(Studio.link(a,"记一次",a::quickSave));
   for(int j=0;j<Math.min(es.size(),4);j++)entry(sheet,es.get(j));
   if(a.undoId!=null)sheet.addView(a.button("撤销刚才的记录",()->a.attempt(()->{java.util.List<Domain.Event> list=a.events();list.removeIf(e->e.id.equals(a.undoId));a.saveEvents(list);a.undoId=null;a.show();})));
  });
 }
 void metrics(LinearLayout b,Analytics.Summary s){
  LinearLayout strip=row();long mins=Math.round(s.totalDurationMillis/60000d);
  String[] numbers={""+s.base.events,""+s.base.days,s.base.knownDurations==0?"—":(mins>=60?mins/60+"h ":"")+mins%60+"m"};
  String[] labels={"本月次数","记录天数","本月时长"};
  for(int j=0;j<3;j++){
   if(j>0){View v=new View(a);v.setBackgroundColor(Ui.BORDER);strip.addView(v,new LayoutParams(1,d(32)));}
   LinearLayout unit=a.column();unit.setGravity(Gravity.CENTER);TextView value=t(numbers[j],27,ink);value.setTypeface(Typeface.SERIF,Typeface.BOLD);value.setGravity(Gravity.CENTER);Studio.fit(value,13,27);
   unit.addView(value,size(-1,39));TextView cap=t(labels[j],12,sub);cap.setGravity(Gravity.CENTER);Studio.fit(cap,9,12);unit.addView(cap,size(-1,23));strip.addView(unit,flex(86));
  }b.addView(strip);space(b,6);
 }
 void entry(LinearLayout b,Domain.Event e){
  LinearLayout r=row();pad(r,0,10,0,10);LocalDate date=LocalDate.parse(e.date);
  LinearLayout day=a.column();day.setGravity(Gravity.CENTER);
  TextView n=t(String.format(Locale.ROOT,"%02d",date.getDayOfMonth()),23,ink);n.setTypeface(Typeface.SERIF,Typeface.BOLD);
  day.addView(n);day.addView(t(date.toString().substring(0,7),10,sub));r.addView(day,size(59,-2));
  View bead=new View(a);bead.setBackground(metal());LayoutParams dot=size(9,9);dot.setMargins(d(8),0,d(12),0);r.addView(bead,dot);
  LinearLayout content=a.column();TextView where=strong(e.place==null?(e.time==null?"时间未记录":e.time):Language.raw(PlaceLabel.display(e.place)),15,ink);
  where.setMaxLines(2);where.setEllipsize(android.text.TextUtils.TruncateAt.END);content.addView(where);
  String detail=e.place!=null&&e.time!=null?e.time:"";if(e.durationMillis!=null)detail+=(detail.isEmpty()?"":"   ·   ")+String.format(Locale.CHINA,"%.1f 分钟",e.durationMillis/60000d);
  if(e.detailsPending)detail+=(detail.isEmpty()?"":"   ·   ")+"待补充";
  if(!detail.isEmpty()){space(content,4);content.addView(t(detail,12,sub));}
  r.addView(content,flex(-2));r.addView(Tide.symbol(a,R.drawable.tide_right,sub,0),size(17,17));tap(r,e.date+" "+a.val(e.time)+" 查看记录",()->a.recordActions(e));b.addView(r);line(b);
 }

 void calendar(){
  title("日历",R.drawable.tide_search,"搜索全部历史",a::searchHistory);
  a.viewSnapshot(()->{
   YearMonth m=a.month;java.util.List<Domain.Event> es=RecordSearch.find(a.events(),"",false);
   Map<String,Integer> counts=new HashMap<>();int total=0;
   for(Domain.Event e:es)if(e.date.startsWith(m.toString())){counts.put(e.date,counts.getOrDefault(e.date,0)+1);total++;}
   LinearLayout book=a.column();book.setBackground(Ui.gradient(0xff351025,0xff842736,26,a));pad(book,14,9,14,29);
   LinearLayout flip=row();
   flip.addView(tool(R.drawable.tide_left,"上月",true,()->{a.month=m.minusMonths(1);a.filter=null;a.show();}),size(40,40));
   TextView center=strong(m.getYear()+"年"+m.getMonthValue()+"月",20,ivory);center.setGravity(Gravity.CENTER);Studio.fit(center,12,20);
   tap(center,"选择年份和月份",a::chooseMonth);flip.addView(center,flex(49));
   flip.addView(tool(R.drawable.tide_right,"下月",true,()->{a.month=m.plusMonths(1);a.filter=null;a.show();}),size(40,40));
   book.addView(flip);TextView note=t("本月 "+total+" 次 · "+counts.size()+" 个记录日",12,0xfffbd3c8);note.setGravity(Gravity.CENTER);
   book.addView(note,size(-1,23));body.addView(book);
   LinearLayout grid=a.column();Studio.panel(grid,24);pad(grid,7,12,7,9);LayoutParams overlap=size(-1,-2);overlap.topMargin=-d(20);body.addView(grid,overlap);
   LinearLayout week=row();for(String label:Language.weekdays()){TextView day=t(label,11,sub);day.setGravity(Gravity.CENTER);Studio.fit(day,8,11);week.addView(day,flex(28));}grid.addView(week);
   int begin=m.atDay(1).getDayOfWeek().getValue()%7;LinearLayout r=null;
   for(int k=0;k<((begin+m.lengthOfMonth()+6)/7)*7;k++){
    if(k%7==0){r=row();grid.addView(r);}
    int day=k-begin+1;if(day<1||day>m.lengthOfMonth()){r.addView(new Space(a),flex(46));continue;}
    String date=m.atDay(day).toString();int n=counts.getOrDefault(date,0);boolean selected=date.equals(a.filter),today=date.equals(LocalDate.now().toString());
    LinearLayout cell=a.column();cell.setGravity(Gravity.CENTER);
    if(selected)cell.setBackground(metal());else if(n>0||today)cell.setBackground(Ui.stroke(n>0?Ui.PINK:Ui.SURFACE,today?accent:Ui.PINK,15,a));
    TextView num=t(""+day,15,selected?Color.WHITE:n>0?accent:ink);num.setGravity(Gravity.CENTER);cell.addView(num,size(-1,22));
    if(n>0){TextView count=strong(""+n,11,selected?Color.WHITE:accent);count.setGravity(Gravity.CENTER);Studio.fit(count,8,11);cell.addView(count,size(-1,15));}
    tap(cell,date+" · "+n,()->{a.filter=date.equals(a.filter)?null:date;a.show();});
    LayoutParams slot=flex(44);slot.setMargins(d(1),d(1),d(1),d(1));r.addView(cell,slot);
   }
   space(body,12);LinearLayout tools=row();
   tools.addView(WorkbuddyScreens.calendarAction(a,"今天",()->{a.month=YearMonth.now();a.filter=LocalDate.now().toString();a.show();}),flex(46));
   tools.addView(new Space(a),size(8,1));tools.addView(WorkbuddyScreens.calendarAction(a,"补记",()->{Domain.Event e=a.fresh();if(a.filter!=null)e.date=a.filter;a.editor(e,true);}),flex(46));body.addView(tools);
   LinearLayout summary=row();summary.addView(strong(a.filter==null?"本月记录":a.filter,18,ink),flex(54));
   if(a.filter!=null)summary.addView(a.button("查看整月",()->{a.filter=null;a.show();}),size(108,43));body.addView(summary);
   int shown=0;for(Domain.Event e:es)if(counts.containsKey(e.date)&&(a.filter==null||e.date.equals(a.filter))){entry(body,e);shown++;}
   if(shown==0)body.addView(t("这段日期没有记录",14,sub));
  });
 }
 LinearLayout timeFace(){
  LinearLayout face=a.column();face.setGravity(Gravity.CENTER);
  face.setBackground(new Studio.Cover(a,true));pad(face,12,24,12,20);
  TextView icon=strong("亲密计时",14,ivory);icon.setGravity(Gravity.CENTER);
  face.addView(icon,size(-1,30));body.addView(face);space(body,18);return face;
 }
 void section(String name){
  TextView label=strong(name,14,accent);pad(label,0,20,0,7);body.addView(label);
 }
 void option(String name,String value,int icon,Runnable task){
  LinearLayout b=row();b.setMinimumHeight(d(56));pad(b,0,6,0,6);
  b.addView(Tide.symbol(a,icon,accent,2),size(25,25));
  TextView title=t(name,15,ink);pad(title,12,0,4,0);b.addView(title,flex(-2));
  if(value!=null){TextView detail=t(value,13,sub);detail.setMaxWidth(d(118));b.addView(detail);}
  b.addView(Tide.symbol(a,R.drawable.tide_right,sub,3),size(22,22));tap(b,name,task);body.addView(b);line(body);
 }
 void settings(){
  LinearLayout head=row();head.addView(tool(R.drawable.tide_left,"返回",false,()->go("今天")),size(42,42));
  TextView title=strong("我的",24,ink);pad(title,14,0,0,0);head.addView(title,flex(58));body.addView(head);
  LinearLayout identity=row();identity.setBackground(Ui.gradient(PLUM,0xff832539,26,a));pad(identity,18,21,18,21);
  identity.addView(Studio.logo(a,58));LinearLayout info=a.column();pad(info,15,0,0,0);
  TextView name=t("Love U",25,ivory);name.setTypeface(Typeface.SERIF,Typeface.BOLD_ITALIC);info.addView(name);
  info.addView(t("绮光   /   2.1",12,0xffffc6b3));identity.addView(info,flex(-2));identity.addView(Tide.symbol(a,R.drawable.tide_right,ivory,0),size(20,20));
  tap(identity,"界面方案",a::designSettings);body.addView(identity);
  section("外观");option("界面方案","绮光",R.drawable.tide_star,a::designSettings);
  LinearLayout modes=row();space(body,8);String[] codes={"system","light","dark"},labels={"跟随系统","白天","黑夜"};
  for(int j=0;j<3;j++){String code=codes[j];Button b=a.button(labels[j],()->a.attempt(()->{a.settings().put("lumiMode",code);a.vault.write(a.root);a.show();}));
   if(code.equals(a.settings().optString("lumiMode","system")))WorkbuddyUi.style(b,true);
   LayoutParams p=flex(43);p.setMargins(d(2),0,d(2),0);modes.addView(b,p);
  }body.addView(modes);space(body,6);
  option("语言 / Language",Language.name(a),R.drawable.tide_chat,()->Language.choose(a));
  section("个人偏好");option("个人偏好",null,R.drawable.tide_user,()->a.navigateWorkbuddy("偏好"));option("默认记录模板",null,R.drawable.tide_book,a::defaults);
  option("定位检查",null,R.drawable.tide_pin,()->LocationDiagnostics.show(a));
  option(WorkbuddyScreens.periodLabel(a),WorkbuddyScreens.periodSubtitle(a),R.drawable.tide_drop,()->WorkbuddyScreens.openPeriod(a));
  option("你和TA",null,R.drawable.tide_heart,()->go("爱人"));
  section("隐私与安全");option("隐私与安全设置",null,R.drawable.tide_safe,()->a.navigateWorkbuddy("隐私"));
  option("PIN 解锁",a.settings().has("pinHash")?"已开启":"未开启",R.drawable.tide_lock,a::pinSettings);
  option("生物识别解锁",a.biometric.enabled()?"已启用":"未启用",R.drawable.tide_finger,a::biometricSettings);
  section("资料管理");option("最近删除",null,R.drawable.tide_trash,()->JournalRecovery.trash(a));
  String[] labels2={"CSV 导入","CSV 明文导出","创建加密备份","恢复加密备份"},pages={"导入","导出","备份","恢复"};
  for(int i=0;i<pages.length;i++){String key=pages[i];option(labels2[i],null,R.drawable.tide_save,()->a.navigateWorkbuddy(key));}
 }
 LinearLayout pairArt(String label,String state){
  LinearLayout v=a.column();v.setBackgroundResource(R.drawable.lumi_rings);v.setClipToOutline(true);
  v.setOutlineProvider(new ViewOutlineProvider(){public void getOutline(View view,Outline out){out.setRoundRect(0,0,view.getWidth(),view.getHeight(),d(28));}});
  v.setGravity(Gravity.CENTER_VERTICAL);pad(v,17,14,8,14);
  v.addView(Tide.symbol(a,R.drawable.tide_heart,0xffffd6bd,0),size(28,28));space(v,9);
  TextView title=strong(label,19,ivory);v.addView(title,size(134,-2));space(v,6);v.addView(t(state,12,0xfff9cdc9),size(126,-2));
  LayoutParams lp=size(-1,197);lp.bottomMargin=d(14);v.setLayoutParams(lp);return v;
 }
 LinearLayout analysis(Analytics.Summary s){
  LinearLayout b=row();b.setBackground(Ui.gradient(0xff270d1b,0xff8e293e,24,a));pad(b,10,15,10,15);
  for(int j=0;j<2;j++){LinearLayout col=a.column();col.setGravity(Gravity.CENTER);
   TextView number=t(""+(j==0?s.base.events:s.base.days),32,ivory);number.setTypeface(Typeface.SERIF,Typeface.BOLD);number.setGravity(Gravity.CENTER);col.addView(number,size(-1,44));
   TextView cap=t(j==0?"总次数":"记录天数",12,0xffffd1c5);cap.setGravity(Gravity.CENTER);col.addView(cap,size(-1,23));b.addView(col,flex(-2));
   if(j==0){View seam=new View(a);seam.setBackgroundColor(0x55ffdbba);b.addView(seam,new LayoutParams(1,d(40)));}
  }LayoutParams lp=size(-1,-2);lp.setMargins(0,d(8),0,d(13));b.setLayoutParams(lp);return b;
 }
}
