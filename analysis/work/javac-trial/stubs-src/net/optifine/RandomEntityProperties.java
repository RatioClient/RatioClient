package net.optifine;

public class RandomEntityProperties {
   public String name = null;
   public String basePath = null;
   public String[] resourceLocations = null;
   public String textureLocationBase = null;
   public Object[] textures = null;

   public RandomEntityProperties(String path, Object resourceLocations) {}
   public RandomEntityProperties(String path, Object resourceLocations, Object icons) {}
   public boolean isValid(String path) { return true; }
   public Object load(Object entity, Object resourceLocation, Object rand) { return null; }
   public Object getTextureLocation(Object baseLocation, int index) { return null; }
}
