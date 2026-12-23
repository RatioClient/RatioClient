package net.optifine;

public class BlockDir {
   public static final BlockDir DOWN = new BlockDir("DOWN");
   public static final BlockDir UP = new BlockDir("UP");
   public static final BlockDir NORTH = new BlockDir("NORTH");
   public static final BlockDir SOUTH = new BlockDir("SOUTH");
   public static final BlockDir WEST = new BlockDir("WEST");
   public static final BlockDir EAST = new BlockDir("EAST");
   public static final BlockDir DOWN_NORTH = new BlockDir("DOWN_NORTH");
   public static final BlockDir DOWN_SOUTH = new BlockDir("DOWN_SOUTH");
   public static final BlockDir DOWN_WEST = new BlockDir("DOWN_WEST");
   public static final BlockDir DOWN_EAST = new BlockDir("DOWN_EAST");
   public static final BlockDir UP_NORTH = new BlockDir("UP_NORTH");
   public static final BlockDir UP_SOUTH = new BlockDir("UP_SOUTH");
   public static final BlockDir UP_WEST = new BlockDir("UP_WEST");
   public static final BlockDir UP_EAST = new BlockDir("UP_EAST");
   public static final BlockDir NORTH_WEST = new BlockDir("NORTH_WEST");
   public static final BlockDir NORTH_EAST = new BlockDir("NORTH_EAST");
   public static final BlockDir SOUTH_WEST = new BlockDir("SOUTH_WEST");
   public static final BlockDir SOUTH_EAST = new BlockDir("SOUTH_EAST");

   private final String name;
   private BlockDir(String name) { this.name = name; }
   public int a() { return 0; }
   public int b() { return 0; }
   public int c() { return 0; }
   public int d() { return 0; }
   public int e() { return 0; }
   public int f() { return 0; }
   public int getIndexInMap() { return 0; }
   public boolean isValid() { return true; }
   public Object getSprite(Object[] sprites) { return null; }
   public Object offset(Object pos) { return pos; }
   @Override public String toString() { return this.name; }
}
