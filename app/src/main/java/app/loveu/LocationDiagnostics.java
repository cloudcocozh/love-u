package app.loveu;
import android.Manifest;
import android.app.AlertDialog;
import android.content.*;
import android.content.pm.PackageManager;
import android.location.Address;
import android.view.WindowManager;
import android.widget.*;
import java.util.*;

/** User-started inspection only: never saves events, settings, raw addresses or coordinates. */
final class LocationDiagnostics {
 static Map<String,String> fields(Address a){
  Map<String,String> raw=new LinkedHashMap<>();if(a==null)return raw;
  StringBuilder lines=new StringBuilder();for(int i=0;i<=a.getMaxAddressLineIndex();i++){if(i>0)lines.append('\n');lines.append(a.getAddressLine(i));}
  String[] values={a.getLocality(),a.getAdminArea(),a.getSubAdminArea(),a.getSubLocality(),a.getThoroughfare(),a.getSubThoroughfare(),a.getFeatureName(),a.getPremises(),lines.toString()};
  for(int n=0;n<values.length;n++)raw.put(LocationDiagnosticReport.FIELDS[n],values[n]);return raw;
 }
 static AlertDialog show(MainActivity a){
  if(a.locked||!a.resumed)return null;
  LinearLayout box=a.column();box.setPadding(a.dp(20),a.dp(8),a.dp(20),a.dp(8));
  TextView status=a.text("只检查本次位置，不新增或修改记录。",14,a.ink);box.addView(status);
  TextView local=a.text("",13,a.muted);local.setTextIsSelectable(true);
  final LocationDiagnosticReport[] report={null};final Runnable[] cancel={()->{}};final boolean[] open={true};
  final Button[] run={null};
  run[0]=a.button("开始检查",()->{
   if(a.locked||!a.resumed)return;
   if(a.checkSelfPermission(Manifest.permission.ACCESS_COARSE_LOCATION)!=PackageManager.PERMISSION_GRANTED){status.setText("当前应用没有定位授权，本次未请求位置。已有权限可在系统设置中查看。");return;}
   report[0]=null;local.setText("");run[0].setEnabled(false);status.setText("正在获取本次位置和系统地址，请保持页面打开（最多25秒）…");
   boolean precise=a.settings().optBoolean("precise",true),fine=a.checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION)==PackageManager.PERMISSION_GRANTED;
   final String[] stage={"NOT_STARTED"};final Address[] address={null};
   cancel[0]=LocationCapture.inspect(a,precise,()->open[0]&&a.resumed&&!a.locked,result->{
    if(!open[0]||a.locked)return;
    run[0].setEnabled(true);
    String version="";try{version=a.getPackageManager().getPackageInfo(a.getPackageName(),0).versionName;}catch(Exception ignored){}
    report[0]=new LocationDiagnosticReport(version,precise,fine,result!=null,result==null?0:result.accuracy,stage[0],fields(address[0]),result==null?null:result.label);
    status.setText(report[0].summary());
    local.setText("原始地址（仅本机显示，不会复制到摘要）\n"+report[0].localDetails());
   },(stageValue,raw)->{stage[0]=stageValue;address[0]=raw;});
  });box.addView(run[0]);box.addView(local);
  ScrollView scroll=new ScrollView(a);scroll.setVerticalScrollBarEnabled(false);scroll.addView(box);
  AlertDialog dialog=new LanguageDialog(a).setTitle("定位检查").setView(scroll).setNegativeButton("关闭",null).setNeutralButton("复制诊断摘要",null).create();
  a.dialogs.add(dialog);
  dialog.setOnDismissListener(d->{open[0]=false;cancel[0].run();cancel[0]=()->{};report[0]=null;status.setText("");local.setText("");});
  dialog.setOnShowListener(d->dialog.getButton(AlertDialog.BUTTON_NEUTRAL).setOnClickListener(v->{
   if(report[0]==null){Toast.makeText(a,"请先完成一次检查",Toast.LENGTH_SHORT).show();return;}
   android.content.ClipboardManager clipboard=(android.content.ClipboardManager)a.getSystemService(Context.CLIPBOARD_SERVICE);
   ClipData clip=ClipData.newPlainText("Love U 定位检查",report[0].summary());
   if(android.os.Build.VERSION.SDK_INT>=33){android.os.PersistableBundle extras=new android.os.PersistableBundle();extras.putBoolean(android.content.ClipDescription.EXTRA_IS_SENSITIVE,true);clip.getDescription().setExtras(extras);}
   clipboard.setPrimaryClip(clip);Toast.makeText(a,"已复制摘要，不含坐标和完整地址",Toast.LENGTH_SHORT).show();
  }));
  if(a.settings().optBoolean("secure",true))dialog.getWindow().addFlags(WindowManager.LayoutParams.FLAG_SECURE);
  dialog.show();if(a.workbuddy())WorkbuddyUi.decorate(dialog);return dialog;
 }
}
