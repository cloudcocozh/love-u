package app.loveu;

public final class UnlockSessionTest {
 static void check(boolean ok,String label){if(!ok)throw new AssertionError(label);}
 public static void main(String[] args){
  UnlockSession session=new UnlockSession();
  check(session.requiresUnlock("pin-a",false,true),"cold process is locked");
  session.authenticated("pin-a");
  for(int n=0;n<20;n++)check(!session.requiresUnlock("pin-a",false,true),"app switching and new Activity retain session");
  check(new UnlockSession().requiresUnlock("pin-a",false,true),"process restart never restores an unlock flag");
  session.screenOff();check(session.requiresUnlock("pin-a",false,true),"screen off invalidates even after system unlock");
  session.authenticated("pin-a");check(session.requiresUnlock("pin-a",true,true),"device lock invalidates");
  check(session.requiresUnlock("pin-a",false,true),"device unlock cannot restore old app session");
  session.authenticated("pin-a");check(session.requiresUnlock("pin-a",false,false),"noninteractive screen invalidates");
  session.authenticated("pin-a");check(session.requiresUnlock("pin-b",false,true),"changed PIN requires new authentication");
  check(session.requiresUnlock("pin-a",false,true),"old credential cannot revive invalidated session");
  check(!session.requiresUnlock(null,false,true),"no PIN leaves app accessible");
  check(session.requiresUnlock("pin-a",false,true),"enabling protection after no PIN requires authentication");
  UnlockSession.Prompt prompt=new UnlockSession.Prompt();
  check(!prompt.take(true,true,true,false,true,true,false,false),"never prompt while paused");
  check(!prompt.take(true,true,true,true,false,true,false,false),"wait for window focus");
  check(!prompt.take(true,true,true,true,true,false,false,false),"no prompt on dark screen");
  check(!prompt.take(true,true,true,true,true,true,true,false),"no prompt over keyguard");
  check(!prompt.take(true,false,true,true,true,true,false,false),"respect opt-out");
  check(!prompt.take(true,true,false,true,true,true,false,false),"unavailable fingerprint uses PIN");
  check(!prompt.take(true,true,true,true,true,true,false,true),"do not replace an active manual prompt");
  check(prompt.take(true,true,true,true,true,true,false,false),"first foreground prompts automatically");
  check(!prompt.take(true,true,true,true,true,true,false,false),"cancel or focus regain does not loop");
  prompt.leftForeground();
  check(!prompt.take(false,true,true,true,true,true,false,false),"already unlocked return does not prompt");
  check(prompt.take(true,true,true,true,true,true,false,false),"next locked foreground can prompt again");
  System.out.println("UnlockSessionTest PASS cold start, switching, recreation, screen/keyguard invalidation, PIN changes, one-shot biometric and fallback guards");
 }
}
