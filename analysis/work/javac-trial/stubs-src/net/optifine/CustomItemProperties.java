package net.optifine;

public class CustomItemProperties {
   public String name = null;
   public String basePath = null;
   public int type = 0;
   public String[] items = null;
   public int[] damage = null;
   public boolean[] damagePercent = null;
   public int damageMask = 0;
   public int[] stackSize = null;
   public String[] enchantmentIds = null;
   public int[] enchantmentLevels = null;
   public String[] nbtNames = null;
   public String hand = null;
   public int blend = 1;
   public int layer = 0;
   public int layerSpeed = 0;
   public int rotation = 0;
   public int speed = 0;
   public float scale = 1.0F;
   public Object textureLocation = null;
   public Object[] mapTextureLocations = null;
   public Object[] models = null;
   public String[] pathsTexture = null;
   public Object customItems = null;
   public int customItemsId = -1;

   public CustomItemProperties(Object props, Object path) {}
   public boolean isValid(String path) { return true; }
   public void updateIcons(Object iconBuffer) {}
   public Object getSprite(Object item) { return null; }
   public String getTexture(LocationKind kind) { return null; }
   public static final int TYPE_ITEM = 0;
   public static final int TYPE_ENCHANTMENT = 1;
   public enum LocationKind { TEXTURE, MODEL }
}
