package app.loveu;

import android.graphics.*;
import android.graphics.drawable.*;
import android.view.*;
import android.widget.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import static android.widget.LinearLayout.LayoutParams;

/** Shared materials for the two original layouts. Tide keeps its own components. */
final class Studio {
 static void bars(MainActivity a,boolean darkHeader){
  a.getWindow().setStatusBarColor(darkHeader?Lumi.PLUM:Ui.BG);
  int style=(!Ui.DARK&&!darkHeader?View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR:0)|(!Ui.DARK?View.SYSTEM_UI_FLAG_LIGHT_NAVIGATION_BAR:0);
  a.getWindow().getDecorView().setSystemUiVisibility(style);
  if(android.os.Build.VERSION.SDK_INT>=30){
   android.view.WindowInsetsController c=a.getWindow().getInsetsController();
   int status=android.view.WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS,nav=android.view.WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS;
   if(c!=null)c.setSystemBarsAppearance((Ui.DARK||darkHeader?0:status)|(Ui.DARK?0:nav),status|nav);
  }
 }
 static int tint(int from,int to,float strength){
  float x=1-strength;
  return Color.rgb(Math.round(Color.red(from)*x+Color.red(to)*strength),
   Math.round(Color.green(from)*x+Color.green(to)*strength),Math.round(Color.blue(from)*x+Color.blue(to)*strength));
 }
 static int accent(){return Ui.DARK?Ui.BERRY:tint(Ui.BERRY,Ui.INK,Ui.WORKBUDDY?.29f:.13f);}
 static Drawable control(android.content.Context c,boolean primary,int r){
  if(Ui.TIDE)return Ui.stroke(primary?Ui.BERRY:Ui.SURFACE,primary?Ui.BERRY:Ui.BORDER,r,c);
  int x=primary?Ui.BERRY:Ui.SURFACE;
  GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{x,
   primary?tint(x,Ui.DARK?Color.WHITE:Ui.INK,.18f):tint(x,Ui.PINK,.30f)});
  d.setCornerRadius(Ui.dp(c,r));d.setStroke(Math.max(1,Ui.dp(c,1)),primary?x:Ui.BORDER);return d;
 }
 static void panel(View v,int radius){
  if(Ui.TIDE)return;
  float dp=v.getResources().getDisplayMetrics().density;
  GradientDrawable d=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{
    tint(Ui.SURFACE,Ui.PINK,Ui.DARK?.33f:.15f),Ui.SURFACE,tint(Ui.SURFACE,Ui.PINK,.09f)});
  d.setCornerRadius(dp*radius);d.setStroke(Math.max(1,Math.round(dp*.65f)),tint(Ui.BORDER,Ui.SURFACE,.17f));
  v.setBackground(d);v.setElevation(dp*(Ui.DARK?1:2));
  if(android.os.Build.VERSION.SDK_INT>=28){
   v.setOutlineAmbientShadowColor(Ui.BERRY);v.setOutlineSpotShadowColor(tint(Ui.BERRY,Ui.BG,.52f));
  }
 }
 static void wash(View v){
  if(!Ui.TIDE)v.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM,
    new int[]{Ui.BG,tint(Ui.BG,Ui.PINK,.58f),Ui.BG,Ui.BG,Ui.BG}));
 }
 static ImageView logo(MainActivity a,int size){
  ImageView v=new ImageView(a);v.setImageResource(R.drawable.love_u_studio);v.setScaleType(ImageView.ScaleType.CENTER_CROP);
  v.setBackground(Ui.stroke(0xffffece4,0xffffece4,size/3,a));v.setClipToOutline(true);
  v.setLayoutParams(new LayoutParams(a.dp(size),a.dp(size)));v.setImportantForAccessibility(View.IMPORTANT_FOR_ACCESSIBILITY_NO);return v;
 }
 static LinearLayout brand(MainActivity a){
  LinearLayout b=new LinearLayout(a);b.setGravity(Gravity.CENTER_VERTICAL);b.setPadding(a.dp(2),a.dp(5),0,a.dp(9));
  b.addView(logo(a,36));TextView t=a.text("Love U",25,Ui.INK);t.setTypeface(Typeface.SERIF,Typeface.BOLD_ITALIC);
  t.setPadding(a.dp(10),0,0,0);b.addView(t,new LayoutParams(0,-2,1));
  ImageView search=Tide.symbol(a,R.drawable.tide_search,accent(),12);panel(search,22);
  search.setContentDescription(Language.ui("搜索全部历史"));search.setOnClickListener(v->a.searchHistory());
  b.addView(search,new LayoutParams(a.dp(44),a.dp(44)));return b;
 }
 static int navIcon(String name){
  switch(name){case "今天":return R.drawable.tide_home;case "日历":return R.drawable.tide_cal;case "洞察":return R.drawable.tide_chart;
   case "爱人":return R.drawable.tide_heart;default:return R.drawable.tide_user;}
 }
 static int glyph(String s){
  if(s.contains("删除"))return R.drawable.tide_trash;
  if(s.contains("定位"))return R.drawable.tide_pin;
  if(s.contains("TA")||s.contains("爱人")||s.contains("配对")||s.contains("共同"))return R.drawable.tide_heart;
  if(s.contains("日历")||s.contains("日期")||s.contains("月"))return R.drawable.tide_cal;
  if(s.contains("大姨妈")||s.contains("经期"))return R.drawable.tide_drop;
  if(s.contains("时长")||s.contains("时间")||s.contains("计时"))return R.drawable.tide_clock;
  if(s.contains("指纹")||s.contains("生物"))return R.drawable.tide_finger;
  if(s.contains("隐私")||s.contains("解锁")||s.contains("PIN"))return R.drawable.tide_lock;
  if(s.contains("记录")||s.contains("模板"))return R.drawable.tide_book;
  if(s.contains("偏好")||s.contains("空间"))return R.drawable.tide_user;
  if(s.contains("语言"))return R.drawable.tide_chat;
  if(s.contains("外观")||s.contains("主题")||s.contains("界面"))return R.drawable.tide_moon;
  if(s.contains("导")||s.contains("备份")||s.contains("恢复"))return R.drawable.tide_save;
  if(s.contains("位置")||s.contains("地点"))return R.drawable.tide_pin;
  if(s.contains("搜索"))return R.drawable.tide_search;
  return R.drawable.tide_filter;
 }
 static void leading(MainActivity a,LinearLayout row,int id){
  ImageView icon=Tide.symbol(a,id,accent(),7);icon.setBackground(Ui.stroke(Ui.PINK,Ui.PINK,12,a));
  LayoutParams lp=new LayoutParams(a.dp(34),a.dp(34));lp.setMarginEnd(a.dp(10));row.addView(icon,0,lp);
 }
 static LinearLayout link(MainActivity a,String label,Runnable task){
  LinearLayout row=WorkbuddyUi.row(a,label,"",task);panel(row,18);
  LayoutParams p=new LayoutParams(-1,-2);p.bottomMargin=a.dp(9);row.setLayoutParams(p);return row;
 }
 static void fit(TextView t,int min,int max){
  t.setSingleLine(true);t.setAutoSizeTextTypeUniformWithConfiguration(min,max,1,android.util.TypedValue.COMPLEX_UNIT_SP);
 }
 static LinearLayout cover(MainActivity a,boolean running,boolean silk){
  LinearLayout box=Ui.card(a);box.setPadding(a.dp(19),a.dp(17),a.dp(19),a.dp(17));
  int fg=silk?Color.WHITE:Ui.INK,detail=silk?0xffffe7d4:accent();
  box.setBackground(new Cover(a,silk));box.setElevation(a.dp(4));
  LocalDate now=LocalDate.now();Locale locale=Locale.forLanguageTag(Language.code);
  String weekday=now.format(DateTimeFormatter.ofPattern("EEEE",locale));
  TextView label=a.text(running?"亲密计时":weekday+"    /    "+now.getYear(),13,detail);
  label.setPadding(0,0,0,0);label.setLetterSpacing(.06f);label.setGravity(Gravity.CENTER_VERTICAL);fit(label,10,13);
  box.addView(label,new LayoutParams(-1,a.dp(24)));
  String pattern=Language.code.startsWith("zh")||Language.code.startsWith("ja")?"M月d日":"d MMMM";
  TextView display=a.text(running?"00:00:00":now.format(DateTimeFormatter.ofPattern(pattern,locale)),36,fg);
  display.setTypeface(Typeface.create(silk?"sans-serif-medium":"serif",Typeface.NORMAL));
  display.setGravity(Gravity.CENTER_VERTICAL);display.setPadding(0,0,0,a.dp(6));fit(display,14,36);
  LayoutParams date=new LayoutParams(-1,a.dp(65));date.setMarginEnd(a.dp(68));box.addView(display,date);
  a.clock=running?display:null;if(running)a.updateClock();
  return box;
 }
 static void actions(MainActivity a,LinearLayout box,String start,Runnable run,Runnable quick){
  LinearLayout row=new LinearLayout(a);
  for(int j=0;j<2;j++){
   boolean first=j==0,silk=Ui.WORKBUDDY;
   Button b=a.button(first?start:"记一次",first?run:quick);
   int bg=silk?(first?0xfffff8ef:0x770f0813):(first?accent():Ui.SURFACE);
   int fg=silk?(first?tint(Ui.HERO_END,Color.BLACK,.36f):Color.WHITE):(first?Ui.ON_ACCENT:accent());
   b.setBackgroundTintList(null);b.setBackground(new RippleDrawable(android.content.res.ColorStateList.valueOf(0x41888888),
    Ui.stroke(bg,first?bg:silk?0x99ffffff:Ui.BORDER,silk?16:24,a),null));b.setTextColor(fg);
   b.setCompoundDrawablesRelative(Tide.icon(a,first?R.drawable.tide_play:R.drawable.tide_plus,fg),null,null,null);
   b.setPadding(a.dp(12),0,a.dp(10),0);fit(b,9,15);
   LayoutParams p=new LayoutParams(0,a.dp(48),first?1.12f:1);if(first)p.setMarginEnd(a.dp(10));row.addView(b,p);
  }box.addView(row);
 }
 static ImageView metric(MainActivity a,int index){
  ImageView v=Tide.symbol(a,index==0?R.drawable.tide_heart:index==1?R.drawable.tide_cal:R.drawable.tide_clock,accent(),1);
  v.setLayoutParams(new LayoutParams(a.dp(21),a.dp(21)));return v;
 }
 static void record(MainActivity a,Domain.Event e){
  LinearLayout row=new LinearLayout(a);row.setGravity(Gravity.CENTER_VERTICAL);panel(row,Ui.WORKBUDDY?22:18);
  row.setPadding(a.dp(10),a.dp(10),a.dp(12),a.dp(10));
  LinearLayout left=a.column();left.setGravity(Gravity.CENTER);left.setBackground(Ui.stroke(Ui.PINK,Ui.PINK,13,a));
  TextView time=a.text(e.time==null?"未知":e.time,15,accent());time.setPadding(0,0,0,0);time.setGravity(Gravity.CENTER);fit(time,10,15);
  time.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));left.addView(time,new LayoutParams(-1,a.dp(24)));
  TextView date=a.text(e.date.substring(5),11,accent());date.setPadding(0,0,0,0);date.setGravity(Gravity.CENTER);left.addView(date,new LayoutParams(-1,a.dp(20)));
  row.addView(left,new LayoutParams(a.dp(80),a.dp(56)));
  LinearLayout info=a.column();info.setPadding(a.dp(12),0,a.dp(5),0);
  String duration=e.durationMillis==null?"时长未知":String.format(Locale.CHINA,"%.1f 分钟",e.durationMillis/60000.0);
  boolean place=e.place!=null&&!e.place.trim().isEmpty();
  TextView title=a.text(place?Language.raw(PlaceLabel.display(e.place)):duration,15,Ui.INK);
  title.setMaxLines(2);title.setEllipsize(android.text.TextUtils.TruncateAt.END);title.setTypeface(Typeface.create("sans-serif-medium",Typeface.NORMAL));info.addView(title);
  String meta=place?duration:"";
  for(String part:new String[]{e.protection,e.detailsPending?"待补充":null})if(part!=null&&!part.isEmpty())meta+=(meta.isEmpty()?"":"  ·  ")+part;
  if(!meta.isEmpty())info.addView(a.text(meta,12,Ui.MUTED));
  row.addView(info,new LayoutParams(0,-2,1));row.addView(Tide.symbol(a,R.drawable.tide_right,Ui.MUTED,0),new LayoutParams(a.dp(16),a.dp(16)));
  row.setOnClickListener(v->a.recordActions(e));row.setContentDescription(Language.ui(e.date+" "+a.val(e.time)+" 查看记录"));
  LayoutParams p=new LayoutParams(-1,-2);p.setMargins(0,a.dp(4),0,a.dp(7));a.content.addView(row,p);
 }

 // Paths and shaders are rebuilt only when the header size changes.
 static final class Cover extends Drawable {
  final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
  final Path clip=new Path(),back=new Path(),front=new Path(),hem=new Path();
  final boolean silk,night=Ui.DARK;
  final int berry=Ui.BERRY,base=Ui.SURFACE,pink=Ui.PINK,deep=Ui.HERO_END;
  final float radius;
  Shader paper,ribbon,fold,pearl,halo;
  float cx,cy,r;
  Cover(MainActivity a,boolean silk){this.silk=silk;radius=a.dp(silk?28:22);}
  @Override protected void onBoundsChange(Rect b){
   float w=b.width(),h=b.height();if(w<1||h<1)return;
   clip.reset();clip.addRoundRect(new RectF(b),radius,radius,Path.Direction.CW);
   int top=silk?tint(deep,0xff100c1e,.67f):base;
   int edge=silk?tint(deep,0xff181223,.18f):tint(pink,berry,night?.19f:.14f);
   paper=new LinearGradient(0,0,w,h*.48f,new int[]{top,silk?tint(top,deep,.34f):pink,edge},null,Shader.TileMode.CLAMP);
   cx=w*.78f;cy=Math.min(h*.31f,84*w/350f);r=Math.min(w*.088f,h*.17f);
   int light=0xffffe2bc;
   halo=new RadialGradient(cx,cy,r*2.35f,0x88ffcca4,0x00ffcca4,Shader.TileMode.CLAMP);
   pearl=new RadialGradient(cx-r*.35f,cy-r*.47f,r*1.6f,new int[]{Color.WHITE,0xfffff7e9,0xffffd6b3,
     tint(berry,0xffcf856a,.46f),0xffffd9b8},new float[]{0,.25f,.53f,.82f,1},Shader.TileMode.CLAMP);
   back.reset();back.moveTo(w*.37f,h*.86f);back.cubicTo(.72f*w,.64f*h,.59f*w,.02f*h,1.04f*w,-.16f*h);
   back.lineTo(1.05f*w,.34f*h);back.cubicTo(.79f*w,.01f*h,.71f*w,h*.94f,w*.37f,h*.86f);
   ribbon=new LinearGradient(w*.52f,h*.54f,w,.02f*h,new int[]{top,deep,tint(berry,light,.54f),deep,top},null,Shader.TileMode.CLAMP);
   hem.reset();hem.moveTo(w*.32f,h*.87f);hem.cubicTo(w*.63f,h*.29f,w*.83f,h*.62f,w*1.05f,h*.035f);
   front.set(hem);front.lineTo(w*1.06f,h*.58f);front.cubicTo(.85f*w,h*.92f,.65f*w,h*.39f,.32f*w,.87f*h);
   fold=new LinearGradient(.38f*w,.78f*h,w,.38f*h,new int[]{top,deep,tint(berry,light,.65f),deep,
       tint(berry,light,.38f)},new float[]{0,.38f,.62f,.87f,1},Shader.TileMode.CLAMP);
  }
  void fill(Canvas c,Path path,Shader s){
   p.setStyle(Paint.Style.FILL);p.setShader(s);c.drawPath(path,p);p.setShader(null);
  }
  @Override public void draw(Canvas c){
   if(paper==null)return;
   c.save();c.clipPath(clip);fill(c,clip,paper);
   if(silk)fill(c,back,ribbon);
   p.setShader(halo);c.drawCircle(cx,cy,r*2.35f,p);p.setShader(null);
   c.save();c.rotate(-31,cx,cy);p.setStyle(Paint.Style.STROKE);
   for(int j=0;j<4;j++){
    p.setStrokeWidth(r*(j==0?.032f:.016f));p.setColor(silk||night?0x88ffe9cc:berry);
    p.setAlpha(j==0?130:60);float rx=r*(2.18f+j*.52f),ry=r*(1.15f+j*.26f);
    c.drawOval(cx-rx,cy-ry,cx+rx,cy+ry,p);
   }c.restore();p.setColor(Color.WHITE);p.setStyle(Paint.Style.FILL);
   p.setShader(pearl);c.drawCircle(cx,cy,r,p);p.setShader(null);
   if(silk){fill(c,front,fold);p.setStyle(Paint.Style.STROKE);p.setColor(0xafffead2);p.setStrokeWidth(r*.031f);c.drawPath(hem,p);}
   p.setStyle(Paint.Style.FILL);p.setColor(silk||night?0xffffe1b5:berry);
   c.drawCircle(cx-r*1.46f,cy-r*.58f,r*.085f,p);c.drawCircle(cx+r*1.63f,cy-r*.93f,r*.05f,p);
   c.restore();
  }
  @Override public void getOutline(Outline o){o.setRoundRect(getBounds(),radius);}
  @Override public int getOpacity(){return PixelFormat.TRANSLUCENT;}
  @Override public void setAlpha(int a){}
  @Override public void setColorFilter(ColorFilter f){}
 }
}
