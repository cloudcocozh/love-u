package app.loveu;
import android.graphics.*;
import android.graphics.drawable.Drawable;

/** Vector landscape painted at the view's own resolution. */
final class TideArt extends Drawable {
 static final int[][] PALETTES={{0xfff9e4e6,0xffffb79b,0xffffefcc,0xffe99a96,0xffcb7789,0xff94516d,0xff60374f,0xfff3aba1},
{0xffd8f2ef,0xff93d6c6,0xffffe8b5,0xff7abcd0,0xff559ba0,0xff327a83,0xff225561,0xffa3e2cf},
{0xfffff1d3,0xffffce94,0xfffff7cc,0xffe6ac73,0xffbf784e,0xff955336,0xff653746,0xfff4bd86},
{0xff30213e,0xff8b4e73,0xffffe4c7,0xff935c86,0xff6f4268,0xff502e55,0xff321f3d,0xffab6d89},
{0xff133348,0xff277075,0xffd5fff2,0xff42848a,0xff296575,0xff20485b,0xff102b3e,0xff59a59c},
{0xff382737,0xffa26047,0xffffdfae,0xffa76854,0xff805245,0xff53353d,0xff352532,0xffc47c55}};
 final int[] c;final boolean night;final int wash,background;
 final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
 TideArt(int hue,int wash){night=Ui.DARK;this.wash=wash;this.background=Ui.BG;c=PALETTES[hue+(night?3:0)];}
 void area(Canvas v,int color,float... q){Path z=new Path();z.moveTo(q[0],q[1]);for(int i=2;i<q.length;i+=2)z.lineTo(q[i],q[i+1]);z.close();p.setColor(color);v.drawPath(z,p);}
 void gradient(Canvas v,int a,int b,float from,float to){p.setShader(new LinearGradient(0,from,0,to,a,b,Shader.TileMode.CLAMP));v.drawRect(0,from,354,to,p);p.setShader(null);}
 public void draw(Canvas v){
  Rect r=getBounds();if(r.isEmpty())return;
  v.save();v.translate(r.left,r.top);float corner=Math.min(r.height()*.22f,r.width()*.071f);
  Path clip=new Path();clip.addRoundRect(0,0,r.width(),r.height(),corner,corner,Path.Direction.CW);v.clipPath(clip);
  v.scale(r.width()/354f,r.height()/201f);
  gradient(v,c[0],c[1],0,110);p.setShader(new RadialGradient(250,69,90,c[2],c[2]&0xffffff,Shader.TileMode.CLAMP));v.drawCircle(250,69,90,p);p.setShader(null);
  p.setColor(c[2]);v.save();v.scale(1,(r.width()*201f)/(r.height()*354f),250,69);v.drawCircle(250,69,22,p);v.restore();
  if(night)for(int j=0;j<32;j++)v.drawCircle(j*73%354,j*37%85,j%3*.35f+.3f,p);
  else{p.setColor(c[5]);p.setStrokeWidth(1.2f);v.drawLines(new float[]{177,44,185,47,185,47,193,41,171,57,177,59,177,59,183,54},p);}
  area(v,c[3],0,85,25,78,52,82,75,88,97,84,135,75,148,74,164,83,181,81,209,91,241,88,263,92,314,67,354,74,354,115,0,115);
  area(v,c[4],0,77,35,79,63,94,104,91,148,99,169,97,210,103,354,103,354,112,0,112);
  gradient(v,c[7],c[5],104,201);
  p.setColor(c[2]);p.setStrokeWidth(1.25f);for(int j=0;j<48;j++){float x=241+(float)Math.sin(j*95)*j*.65f,y=108+j*1.7f;p.setAlpha(170-j*3);v.drawLine(x,y,x+3+j*17%19,y,p);}
  area(v,c[5],354,66,338,73,315,78,290,92,252,103,303,107,354,105);
  area(v,c[5],0,90,24,92,48,104,111,116,146,124,0,139);
  area(v,c[6],354,98,335,102,321,109,298,114,280,116,316,120,354,118);
  Path bank=new Path();bank.moveTo(0,126);bank.quadTo(54,123,96,146);bank.quadTo(138,169,196,167);bank.quadTo(255,162,288,145);bank.quadTo(321,128,354,128);bank.lineTo(354,201);bank.lineTo(0,201);bank.close();
  p.setShader(new LinearGradient(0,126,0,201,c[4],c[6],Shader.TileMode.CLAMP));v.drawPath(bank,p);p.setShader(null);
  area(v,c[6],180,124,207,124,202,127,184,127);
  area(v,0xfffff5da,194,96,194,122,181,122,190,109);
  area(v,0xfffff5da,196,104,205,122,196,122);
  if(wash>0){
   int clear=background&0xffffff;
   p.setShader(new LinearGradient(0,0,wash==2?0:245,wash==2?133:0,new int[]{background,clear|0xc6000000,clear},new float[]{0,.44f,1},Shader.TileMode.CLAMP));v.drawRect(0,0,354,201,p);p.setShader(null);
  }
  v.restore();
 }
 public int getOpacity(){return PixelFormat.TRANSLUCENT;}
 public void setAlpha(int a){} public void setColorFilter(ColorFilter f){}
}
