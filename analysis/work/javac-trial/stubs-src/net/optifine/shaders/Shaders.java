package net.optifine.shaders;

public class Shaders {
   public static String shaderPackName = null;
   public static boolean canRenderQuads() { return true; }
   public static void enableTexture2D() {}
   public static void disableTexture2D() {}
   public static String getShaderPackName() { return shaderPackName; }
   public static boolean isDynamicHandLight() { return false; }
   public static boolean isMoon() { return false; }
   public static boolean isSun() { return false; }
   public static boolean isVignette() { return false; }
   public static void setShaderPack(String name) { shaderPackName = name; }
   public static void startup() {}
}
