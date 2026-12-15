package app.loveu;
import java.util.*;
/** Ephemeral diagnostics: raw address values are local-only; the copyable summary is allowlisted. */
final class LocationDiagnosticReport {
 static final String[] FIELDS={"城市","省级区域","下级区域","街区","道路","门牌","地点名称","楼盘名称","完整地址"};
 final String version,status,label;final boolean precise,fine,fix;final float accuracy;final Map<String,String> fields;
 LocationDiagnosticReport(String v,boolean p,boolean f,boolean hasFix,float a,String s,Map<String,String> raw,String display){
  version=v;precise=p;fine=f;fix=hasFix;accuracy=a;status=s;label=display;fields=new LinkedHashMap<>(raw);
 }
 boolean hasDetail(){return label!=null&&label.contains("●")&&!label.endsWith("●小区未知");}
 String conclusion(){
  if(!fix)return "没有取得本次位置；请保持页面打开后重试。";
  if(!precise)return "默认模板使用大致位置，本次没有提取小区。";
  if(!fine)return "本次系统仅提供近似位置，没有提取小区。";
  if(!Float.isFinite(accuracy)||accuracy>100)return "本次位置误差范围较大，不能据此确认具体小区。";
  if("TIMEOUT".equals(status))return "坐标已取得，系统地址解析超时。";
  if("UNAVAILABLE".equals(status))return "手机没有可用的系统地址解析服务。";
  if("ERROR".equals(status))return "坐标已取得，系统地址解析失败。";
  if(!"RESOLVED".equals(status))return "坐标已取得，系统没有返回地址。";
  if(hasDetail())return "本次已保留系统返回的场所名称，不代表已确认小区；历史记录不会自动改写。";
  return "系统已返回地址，但未提取到详细地点；可对照下方原始字段。";
 }
 String summary(){
  StringBuilder b=new StringBuilder("Love U 定位检查 ").append(version)
   .append("\n模板精确定位：").append(precise?"开启":"关闭").append("\n系统精确权限：").append(fine?"有":"无")
   .append("\n本次坐标：").append(fix?"已取得":"未取得");
  if(fix)b.append("\n精度约：").append(Float.isFinite(accuracy)?Math.round(accuracy):"未知").append(" 米");
  b.append("\n解析状态：").append(status).append("\n提取到详细地点：").append(hasDetail()?"是":"否");
  for(String key:FIELDS)b.append("\n").append(key).append("：").append(present(fields.get(key))?"有":"无");
  return b.append("\n结论：").append(conclusion()).toString();
 }
 String localDetails(){StringBuilder b=new StringBuilder();for(String key:FIELDS)b.append(key).append("：").append(present(fields.get(key))?fields.get(key):"未返回").append('\n');return b.toString();}
 static boolean present(String v){return v!=null&&!v.trim().isEmpty();}
}

