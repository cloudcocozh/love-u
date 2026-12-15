package app.loveu;

/** Process memory only. No authentication result is persisted across process death. */
final class UnlockSession {
 private String authenticatedPin;
 boolean requiresUnlock(String pin,boolean deviceLocked,boolean interactive){
  if(deviceLocked||!interactive||pin==null||!pin.equals(authenticatedPin))authenticatedPin=null;
  return pin!=null&&!pin.equals(authenticatedPin);
 }
 void authenticated(String pin){authenticatedPin=pin;}
 void screenOff(){authenticatedPin=null;}

 /** One automatic request per foreground visit; returning from the system dialog is not a new visit. */
 static final class Prompt {
  private boolean attempted;
  boolean take(boolean locked,boolean enabled,boolean available,boolean resumed,boolean focused,boolean interactive,boolean deviceLocked,boolean inProgress){
   if(attempted||!locked||!enabled||!available||!resumed||!focused||!interactive||deviceLocked||inProgress)return false;
   attempted=true;return true;
  }
  void leftForeground(){attempted=false;}
 }
}
