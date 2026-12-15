package app.loveu;
import android.app.Application;import android.content.*;import android.os.Build;
public final class LoveUApplication extends Application {
 final UnlockSession unlockSession=new UnlockSession();
 private final BroadcastReceiver screenOff=new BroadcastReceiver(){public void onReceive(Context context,Intent intent){unlockSession.screenOff();}};
 protected void attachBaseContext(Context base){super.attachBaseContext(Language.wrap(base));}
 @Override @android.annotation.SuppressLint("UnspecifiedRegisterReceiverFlag") public void onCreate(){super.onCreate();if(Build.VERSION.SDK_INT>=33)registerReceiver(screenOff,new IntentFilter(Intent.ACTION_SCREEN_OFF),Context.RECEIVER_NOT_EXPORTED);else registerReceiver(screenOff,new IntentFilter(Intent.ACTION_SCREEN_OFF));}
}
