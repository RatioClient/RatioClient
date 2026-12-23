package net.optifine.player;

public class PlayerConfiguration {
   public PlayerConfiguration() {}
   public boolean isInitialized() { return false; }
   public static PlayerConfiguration getPlayerConfiguration(Object abstractClientPlayer) { return null; }
   public static String getNameClear(Object name) { return null; }
   public void renderPlayerItems(Object entityPlayer, Object scale, boolean translucent) {}
}
