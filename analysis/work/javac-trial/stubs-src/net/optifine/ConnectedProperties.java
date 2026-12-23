package net.optifine;

public class ConnectedProperties {
   public String name = null;
   public String matchBlocks = null;
   public int[] metadata = null;
   public String[] biomes = null;
   public int[] matchTileIconsType = null;
   public Object[] matchTileIcons = null;
   public Object[] tileIcons = null;
   public int method = 1;
   public int connect = 0;
   public Object connectBlocks = null;
   public Object connectTileIcons = null;
   public int faces = 63;
   public boolean innerSeams = false;
   public int width = 0;
   public int height = 0;
   public int[] weights = null;
   public int sumWeights = 0;
   public int sumAllWeights = 0;
   public int symmetry = 1;
   public int[] randomLoops = null;
   public int layer = 0;
   public boolean linked = false;
   public int tintIndex = -1;
   public Object tintBlockState = null;
   public Object tint = null;

   public ConnectedProperties(Object props, Object path) {}
   public boolean isValid(String path) { return true; }
   public boolean matchesBlockId(int blockId) { return false; }
   public boolean matchesIcon(Object icon) { return false; }
   public boolean matchesMetadata(int metadata) { return false; }
   public void updateIcons(Object iconBuffer) {}
   public void addQuad(Object quadOverlay, Object sprite, Object tintBlockState, Object tint) {}
   public Object getListQuadsOverlay(Object sprites, int quadrant) { return null; }
   public Object getArrayQuadsCtm(Object sprites, int quadrant) { return null; }
   public Object getSprite(Object[] sprites) { return null; }
   public float getSpriteU16(Object icon) { return 0.0F; }
   public float getSpriteV16(Object icon) { return 0.0F; }
   public int getBorderFlags(int i) { return 0; }
   public int getBorderFlags2(int i) { return 0; }
   public int getBorderFlags3(int i) { return 0; }
   public int getBlockId(Object state) { return 0; }
   public int getMetadata(Object state) { return 0; }
   public boolean isFullQuad(Object[] sprites) { return false; }
   public void setOverlaysRendered(Object[] sprites, boolean rendered) {}
   public static Object propertyListToArray(java.util.List<ConnectedProperties> list) { return null; }
   public int getIndexInMap(Object icon, Object icons) { return 0; }
}
