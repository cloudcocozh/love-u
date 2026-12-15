package app.loveu;

/** Provider names only, without road/house details. Display helpers never rewrite history. */
final class PlaceLabel {
 static String clean(String s){return s==null?"":s.trim();}
 static String format(String city,String province,String subAdmin,String district,String street,String number,String feature,String line,boolean precise){
  return format(city,province,subAdmin,district,street,number,feature,null,line,precise);
 }
 static String format(String city,String province,String subAdmin,String district,String street,String number,String feature,String premises,String line,boolean precise){
  city=clean(city);province=clean(province);subAdmin=clean(subAdmin);district=clean(district);street=clean(street);number=clean(number);
  if(city.isEmpty()&&province.matches("北京[市]?|上海[市]?|天津[市]?|重庆[市]?"))city=province;
  if(city.isEmpty()&&subAdmin.endsWith("市"))city=subAdmin;
  String detail="";
  if(precise){
   String[] areas={province,city,subAdmin,district};
   for(String source:new String[]{premises,feature,line,district}){
    String candidate=placeName(stripAreas(source,areas),street,number);
    if(meaningful(candidate,areas)){detail=candidate;break;}
   }
  }
  return join(city,detail);
 }
 private static String join(String city,String place){if(place.isEmpty())return city.isEmpty()?null:city;return city.isEmpty()?place:city+"●"+place;}
 /** Only automatically formatted city/place labels are simplified; custom text is retained. */
 static String summary(String stored){
  if(stored==null)return null;
  String v=clean(display(stored));
  if(v.isEmpty()||v.matches(".*[-+]?\\d+\\.\\d+[,， /]+[-+]?\\d+\\.\\d+.*"))return null;
  if(!v.contains("●"))v=placeName(v,"","");
  if(v.matches(".*(?:[0-9]+号|[0-9]+栋|[0-9]+室).*"))return null;
  return v.isEmpty()?null:v;
 }
 static String display(String stored){
  if(stored==null)return null;int split=stored.indexOf('●');if(split<0)return stored;
  String city=stored.substring(0,split),place=placeName(stored.substring(split+1),"","");
  if(!meaningful(place,new String[]{city}))place="";
  String result=join(city,place);return result==null?stored:result;
 }
 private static String placeName(String value,String street,String number){
  value=clean(value);
  // A street name may be part of a venue name: 南京路酒店 must remain intact.
  if(!street.isEmpty()&&value.startsWith(street)){
   String rest=value.substring(street.length());
   if(rest.isEmpty()||rest.matches("^[,，\\s0-9].*"))value=separators(rest);
  }
  if(!number.isEmpty()&&value.startsWith(number))value=separators(value.substring(number.length()));
  // Recognizable street/house prefix only; never remove road characters inside venue names.
  value=value.replaceFirst("^[^,，()（）]{1,60}?(?:大道|大街|路|街|道|巷|弄)\\s*[0-9]+(?:[-－][0-9]+)?号\\s*","");
  value=value.replaceFirst("^[0-9]+(?:[-－][0-9]+)?号\\s*","");
  value=value.replaceFirst("\\s*[(（][^()（）]*(?:[0-9]+号|入口|出口|[东西南北]门)[^()（）]*[)）]$","");
  value=value.replaceFirst("[,，\\s]+[^,，]*(?:路|街|道|巷|弄)\\s*[0-9]+号.*$","");
  value=value.replaceFirst("\\s*(?:东南|东北|西南|西北|东|南|西|北)(?:大门|门)$","");
  value=value.replaceFirst("\\s*[A-Za-z0-9]+(?:号楼|栋|幢|单元|室|楼|层|座).*$","").trim();
  // A pure road or door number is not a place name.
  if(value.equals(street)||value.matches(".*(?:大道|大街|路|街|道|巷|弄)(?:\\s*[0-9]+(?:[-－][0-9]+)?号)?$")||value.matches("[0-9]+(?:号|室|楼|层)?"))return "";
  return value;
 }
 private static String separators(String s){return s.replaceFirst("^[,，\\s]+","");}
 private static boolean administrative(String s){return s.matches(".*(?:省|市|区|县|乡|镇|街道|自治州)$")&&!s.endsWith("小区")&&!s.endsWith("社区")&&!s.endsWith("住宅区");}
 private static String stripAreas(String source,String[] areas){
  String value=clean(source);
  for(String country:new String[]{"中华人民共和国","中国"})if(value.startsWith(country))value=separators(value.substring(country.length()));
  for(String prefix:areas)if(!prefix.isEmpty()&&administrative(prefix)&&value.startsWith(prefix))value=separators(value.substring(prefix.length()));
  return value;
 }
 private static boolean meaningful(String value,String[] areas){
  if(value.isEmpty()||value.equals("中国")||value.equals("中华人民共和国")||!value.matches(".*\\p{L}.*"))return false;
  for(String area:areas)if(value.equals(area)&&administrative(area))return false;
  return !value.matches("(?:未知|小区未知|地点未知|未命名|无名|入口|出口|大门)");
 }
}
