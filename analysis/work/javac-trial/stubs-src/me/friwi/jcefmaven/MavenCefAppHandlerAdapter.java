package me.friwi.jcefmaven;

public abstract class MavenCefAppHandlerAdapter {
   public abstract void stateChanged(EnumProgress state, float percent);
   public void onAppInitialized(Object app) {}
}
