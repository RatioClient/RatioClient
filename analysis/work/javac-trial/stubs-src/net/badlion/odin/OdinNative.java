package net.badlion.odin;

public class OdinNative {
   private static OdinNative instance;
   public static OdinNative getInstance() { return instance; }
   public static boolean isAvailable() { return false; }
   public Object version() { return null; }
}
