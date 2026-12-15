package app.loveu;

import android.app.AlertDialog;
import android.widget.*;
import android.graphics.Typeface;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;

final class PeriodForecastCard {
 static LinearLayout create(MainActivity a,boolean partner){
  PeriodForecast.Result r=PeriodForecast.analyze(PeriodRecords.entries(a.root,partner),LocalDate.now());LinearLayout card=Ui.card(a);card.setTag("period-forecast");
  LinearLayout hero=card;if(a.lumi()){
   hero=a.column();hero.setBackground(Ui.gradient(Lumi.PLUM,0xff88253d,24,a));
   hero.setPadding(a.dp(20),a.dp(16),a.dp(20),a.dp(18));card.addView(hero);
  }else if(a.tide()){
   hero=a.column();hero.setBackground(new TideArt(Tide.hue(a),1));hero.setMinimumHeight(a.dp(165));hero.setPadding(a.dp(18),a.dp(18),a.dp(18),a.dp(12));card.addView(hero);
  }
  TextView title=a.text("下次经期预测",a.lumi()?14:17,a.lumi()?0xffffc9bf:Ui.INK);title.setTypeface(null,Typeface.BOLD);hero.addView(title);
  TextView countdown=a.text(r.countdown(LocalDate.now()),a.lumi()?30:23,a.lumi()?0xfffff6ec:a.tide()?Ui.INK:Ui.BERRY);countdown.setTag("period-countdown");hero.addView(countdown);
  if(r.expected!=null){hero.addView(a.text("预计 "+Language.shortDate(r.expected),17,a.lumi()?0xffffc9bf:Ui.INK));card.addView(a.text("估计范围 "+r.earliest+" ～ "+r.latestExpected,12,Ui.MUTED));}
  else hero.addView(a.text("至少需要 3 段不同的经期记录",12,a.lumi()?0xffffdfd6:Ui.MUTED));
  if(r.samples>0)card.addView(a.text(String.format(Locale.CHINA,"周期约 %.1f 天 · 依据最近 %d 个间隔",r.medianCycle,r.samples),12,Ui.MUTED));
  Button details=a.button("ⓘ 预测依据",()->{AlertDialog d=new LanguageDialog(a).setTitle("预测依据").setMessage("依据本机及已接收的同一人的经期记录；同一开始日期只计一次，本机记录优先。保留全部历史，预测采用最近最多6个开始日期间隔的中位数，范围取这些间隔的最短至最长。\n\n这是日期估计，不是确定时间，也不能用于避孕或诊断。超过预计日但没有新记录时，不会自动假设新经期已经发生。妊娠、哺乳、用药等可能影响周期。记录不足、重叠或无效日期不用于预测。").setPositiveButton("知道了",null).create();a.dialogs.add(d);d.show();if(a.workbuddy())WorkbuddyUi.decorate(d);});card.addView(details);return card;
 }
}
