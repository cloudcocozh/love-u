package app.loveu;
import android.graphics.*;
import android.view.View;
import java.util.*;

final class TideCycle extends View {
 final List<Map.Entry<String,Integer>> series;
 final Paint p=new Paint(Paint.ANTI_ALIAS_FLAG);
 TideCycle(MainActivity a,TreeMap<String,Integer> cycles){
  super(a);series=new ArrayList<>(cycles.entrySet()).subList(Math.max(0,cycles.size()-6),cycles.size());
  setContentDescription(Language.ui("周期变化")+" "+series);
 }
 protected void onDraw(Canvas c){
  float d=getResources().getDisplayMetrics().density,w=getWidth(),step=(w-50*d)/Math.max(1,series.size()-1);
  int min=Integer.MAX_VALUE,max=0;for(Map.Entry<String,Integer> e:series){min=Math.min(min,e.getValue());max=Math.max(max,e.getValue());}
  p.setTextAlign(Paint.Align.CENTER);p.setTextSize(12*d);p.setStrokeWidth(d);p.setColor(Ui.BORDER);
  for(int j=0;j<3;j++)c.drawLine(12*d,(32+28*j)*d,w-12*d,(32+28*j)*d,p);
  float last=0;
  for(int j=0;j<series.size();j++){
   int n=series.get(j).getValue();float x=series.size()==1?w/2:25*d+j*step,y=(max==min?60:88-56f*(n-min)/(max-min))*d;
   p.setColor(Ui.BERRY);p.setStrokeWidth(2*d);if(j>0)c.drawLine(x-step,last,x,y,p);c.drawCircle(x,y,4*d,p);
   p.setColor(Ui.INK);c.drawText(String.valueOf(n),x,y-10*d,p);String key=series.get(j).getKey();p.setColor(Ui.MUTED);
   c.drawText(key.length()>=7?key.substring(5,7)+Language.ui("月"):key,x,113*d,p);last=y;
  }
 }
}
