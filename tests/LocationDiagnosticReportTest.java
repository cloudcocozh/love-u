package app.loveu;
import java.util.*;
public final class LocationDiagnosticReportTest {
 static void check(boolean ok,String label){if(!ok)throw new AssertionError(label);}
 public static void main(String[] args){
  Map<String,String> raw=new LinkedHashMap<>();raw.put("城市","测试市");raw.put("完整地址","测试市秘密路99号私密住宅");
  LocationDiagnosticReport r=new LocationDiagnosticReport("1.9.3",true,true,true,12f,"RESOLVED",raw,"测试市●小区未知");
  check(r.conclusion().contains("未提取到详细地点"),"missing extracted detail distinguished");
  check(r.localDetails().contains("秘密路99号"),"raw address available locally");
  check(!r.summary().contains("秘密路")&&!r.summary().contains("测试市")&&!r.summary().contains("私密住宅"),"clipboard never contains field values or label");
  check(r.summary().contains("完整地址：有")&&r.summary().contains("12"),"sanitized evidence retains presence and accuracy");
  check(new LocationDiagnosticReport("1",false,true,true,12f,"RESOLVED",raw,null).conclusion().contains("模板"),"disabled preference distinguished");
  check(new LocationDiagnosticReport("1",true,false,true,1500f,"RESOLVED",raw,null).conclusion().contains("近似"),"OS precision distinguished");
  check(new LocationDiagnosticReport("1",true,true,false,0,"NOT_STARTED",raw,null).conclusion().contains("没有取得"),"no fix not blamed on parsing");
  check(new LocationDiagnosticReport("1",true,true,true,20,"TIMEOUT",raw,null).conclusion().contains("超时"),"timeout distinguished");
  check(new LocationDiagnosticReport("1",true,true,true,20,"EMPTY",Collections.emptyMap(),null).conclusion().contains("没有返回"),"empty service distinguished");
  check(new LocationDiagnosticReport("1",true,true,true,12,"RESOLVED",raw,"测试市●幸福花园").conclusion().contains("已保留"),"successful extraction");
  check(new LocationDiagnosticReport("1",true,true,true,12,"RESOLVED",raw,"测试市●测试路12号").conclusion().contains("不代表已确认小区"),"road detail is not claimed as residential identification");
  check(new LocationDiagnosticReport("1",true,true,true,800,"RESOLVED",raw,"测试市●幸福花园").conclusion().contains("范围较大"),"accuracy caveat before precise claim");
  raw.put("not-an-allowed-key","must-not-be-copied");check(!r.summary().contains("not-an-allowed-key"),"whitelisted diagnostic keys only");
  System.out.println("PASS diagnostic classification and clipboard privacy");
 }
}
