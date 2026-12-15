package app.loveu;
public final class PlaceLabelTest {
 static void eq(String expected,String actual){if(!java.util.Objects.equals(expected,actual))throw new AssertionError(actual);}
 public static void main(String[] args){
  eq("杭州市●幸福花园",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号","幸福花园3幢","中国浙江省杭州市西湖区测试路12号幸福花园3幢",true));
  eq("北京市●阳光小区",PlaceLabel.format(null,"北京市",null,"朝阳区",null,null,"阳光小区",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号","12号",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,null,null,null,"幸福花园",null,false));
  eq("阳光小区",PlaceLabel.format(null,null,null,null,null,null,"阳光小区",null,true));
  eq(null,PlaceLabel.format(null,null,null,null,null,null,"中国","中国",true));
  // A building number following the name must not erase the community.
  eq("杭州市●幸福花园",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号","幸福花园3号楼",null,true));
  eq("杭州市●幸福华府",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"幸福华府",null,true));
  // Community names sometimes live in subLocality; it is not always a district.
  eq("杭州市●幸福家园",PlaceLabel.format("杭州市","浙江省",null,"幸福家园",null,null,null,"中国浙江省杭州市幸福家园",true));
  eq("杭州市●幸福小区",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号",null,"中国浙江省杭州市西湖区测试路12号幸福小区3号楼",true));
  eq("杭州市●浙江花园",PlaceLabel.format("杭州市","浙江",null,"西湖区",null,null,"浙江花园",null,true));
  eq("杭州市●幸福花园",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"幸福花园(南门)",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"幸福花园路",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号",null,"中国浙江省杭州市西湖区测试路12号",true));
  eq("杭州市●幸福公馆",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"12号","幸福公馆",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,null,"幸福公馆",null,false));
  eq("杭州市●幸福花园超市",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"幸福花园超市",null,true));
  eq("杭州市●都市花园",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"都市花园",null,true));
  eq("杭州市●幸福花园",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"杭州市西湖区幸福花园",null,true));
  eq("杭州市●锦绣天地",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"锦绣天地",null,true));
  eq("杭州市●Park One",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,null,"Park One",null,true));
  eq("杭州市●幸福天境",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号","12号",null,"中国浙江省杭州市西湖区测试路12号幸福天境3号楼",true));
  eq("杭州市●锦绣天地",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号","测试路",null,"中国浙江省杭州市西湖区测试路12号锦绣天地",true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"杭州市",null,"中国浙江省杭州市",true));
  eq("杭州市●都市花园",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"都市花园",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"12号",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号","测试路",null,true));
  eq("杭州市●河畔天地",PlaceLabel.format("杭州市","浙江省",null,"河畔天地",null,null,null,null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,null,null,true));
  eq("杭州市●滨江壹号",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"滨江壹号",null,true));
  eq("杭州市●云栖酒店",PlaceLabel.format("杭州市","浙江省",null,"西湖区","测试路","12号","测试路12号云栖酒店6楼",null,true));
  eq("杭州市●悦泉温泉",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"悦泉温泉",null,true));
  eq("杭州市●山水度假村",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,null,null,"中国浙江省杭州市西湖区测试路88号山水度假村2号楼",true));
  eq("杭州市●南京路酒店",PlaceLabel.format("杭州市","浙江省",null,"西湖区","南京路","18号","南京路酒店",null,true));
  eq("杭州市●7天酒店",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"7天酒店",null,true));
  eq("杭州市●云栖酒店",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,"云栖酒店（测试路12号）",null,true));
  eq("杭州市",PlaceLabel.format("杭州市","浙江省",null,"西湖区",null,null,null,"测试路88号",true));
  eq("杭州市●幸福花园",PlaceLabel.display("杭州市●测试路12号幸福花园3号楼"));
  eq("杭州市",PlaceLabel.display("杭州市●测试路12号"));
  eq("杭州市",PlaceLabel.display("杭州市●小区未知"));
  eq("朋友家",PlaceLabel.display("朋友家"));
  System.out.println("PASS 41 place labels: venues, residential names, road and number removal, legacy display, missing and coarse addresses");
 }
}


