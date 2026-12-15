package app.loveu;
import java.time.*;import java.util.*;
public final class MonthIndexTest {
 public static void main(String[] args){
  List<Domain.Event> records=new ArrayList<>();
  for(int n=0;n<740;n++){Domain.Event e=new Domain.Event();e.id="synthetic-"+n;e.date=LocalDate.of(2019,1,1).plusDays(n).toString();e.durationMillis=n%3==0?null:600000L+n*1000;e.time=n%4==0?null:"12:34:56";records.add(e);}
  Map<String,List<Domain.Event>> index=Analytics.monthIndex(records);
  for(YearMonth m=YearMonth.of(2018,12);m.isBefore(YearMonth.of(2022,1));m=m.plusMonths(1))for(int begin:new int[]{1,12}){
   LocalDate start=m.atDay(begin),end=m.atEndOfMonth();Analytics.Summary a=Analytics.analyze(records,start,end),b=Analytics.analyze(index.getOrDefault(m.toString(),Collections.emptyList()),start,end);
   if(a.base.events!=b.base.events||a.base.days!=b.base.days||a.knownTimes!=b.knownTimes||!Objects.equals(a.totalDurationMillis,b.totalDurationMillis)||!Objects.equals(a.base.meanDuration,b.base.meanDuration)||!Objects.equals(a.base.medianDuration,b.base.medianDuration)||!Arrays.equals(a.weekdays,b.weekdays))throw new AssertionError(m.toString());
  }
  System.out.println("PASS month index parity: partial months, leap day, unknown times/durations, empty months");
 }
}
