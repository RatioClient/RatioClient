package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;
import com.google.common.collect.Iterators;
import com.google.common.collect.Maps;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import org.joml.Vector3i;

public enum Xe {
   DOWN(1, -1, "Down", Xe.b.NEGATIVE, Xe.a.Y, new Vector3i(0, -1, 0)),
   UP(0, -1, "Up", Xe.b.POSITIVE, Xe.a.Y, new Vector3i(0, 1, 0)),
   NORTH(3, 2, "North", Xe.b.NEGATIVE, Xe.a.Z, new Vector3i(0, 0, -1)),
   SOUTH(2, 0, "South", Xe.b.POSITIVE, Xe.a.Z, new Vector3i(0, 0, 1)),
   WEST(5, 1, "West", Xe.b.NEGATIVE, Xe.a.X, new Vector3i(-1, 0, 0)),
   EAST(4, 3, "East", Xe.b.POSITIVE, Xe.a.X, new Vector3i(1, 0, 0));

   private static final Xe[] HORIZONTALS = new Xe[4];
   public static final Xe[] VALUES = values();
   private final String displayName;
   private final Xe.a axis;
   private final Xe.b axisDirection;
   private final Vector3i vector;
   private final int oppositeDirection;
   private final int horizontalIndex;

   private Xe(int var3, int var4, String var5, Xe.b var6, Xe.a var7, Vector3i var8) {
      this.oppositeDirection = var3;
      this.horizontalIndex = var4;
      this.displayName = var5;
      this.axis = var7;
      this.axisDirection = var6;
      this.vector = var8;
   }

   public static Xe getHorizontal(int var0) {
      return HORIZONTALS[(int)XG.abs(var0 % HORIZONTALS.length)];
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public Xe.a getAxis() {
      return this.axis;
   }

   public Xe.b getAxisDirection() {
      return this.axisDirection;
   }

   public Vector3i getVector() {
      return this.vector;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Xe getClockWise() {
      switch (this) {
         case NORTH:
            return EAST;
         case EAST:
            return SOUTH;
         case SOUTH:
            return WEST;
         case WEST:
            return NORTH;
         default:
            throw new IllegalStateException("Unable to get Y-rotated facing of " + this);
      }
   }

   public Xe getOpposite() {
      return VALUES[this.oppositeDirection];
   }

   public static Xe fromMinecraftFacing(Enum<?> var0) {
      return var0 == null ? null : fromMinecraftFacing(var0.ordinal());
   }

   public static Xe fromMinecraftFacing(int var0) {
      return VALUES[var0];
   }

   static {
      for (Xe var3 : VALUES) {
         if (var3.getAxis().isHorizontal()) {
            HORIZONTALS[var3.horizontalIndex] = var3;
         }
      }
   }

   public static enum a implements Predicate<Xe> {
      X("x", Xe.c.HORIZONTAL),
      Y("y", Xe.c.VERTICAL),
      Z("z", Xe.c.HORIZONTAL);

      private static final Map<String, Xe.a> NAME_LOOKUP = Maps.newHashMap();
      private final String name;
      private final Xe.c plane;

      private a(String var3, Xe.c var4) {
         this.name = var3;
         this.plane = var4;
      }

      public static Xe.a byName(String var0) {
         return var0 == null ? null : NAME_LOOKUP.get(var0.toLowerCase(Locale.ROOT));
      }

      public String getName2() {
         return this.name;
      }

      public boolean isVertical() {
         return this.plane == Xe.c.VERTICAL;
      }

      public boolean isHorizontal() {
         return this.plane == Xe.c.HORIZONTAL;
      }

      @Override
      public String toString() {
         return this.name;
      }

      public boolean apply(Xe var1) {
         return var1 != null && var1.getAxis() == this;
      }

      public Xe.c getPlane() {
         return this.plane;
      }

      public String getName() {
         return this.name;
      }

      static {
         for (Xe.a var3 : values()) {
            NAME_LOOKUP.put(var3.getName2().toLowerCase(Locale.ROOT), var3);
         }
      }
   }

   public static enum b {
      POSITIVE(1, LC.cW("Towards positive")),
      NEGATIVE(-1, LC.cW("Towards negative"));

      private final int offset;
      private final String description;

      private b(int var3, String var4) {
         this.offset = var3;
         this.description = var4;
      }

      public int getOffset() {
         return this.offset;
      }

      @Override
      public String toString() {
         return LC.translate(this.description);
      }
   }

   public static enum c implements Predicate<Xe>, Iterable<Xe> {
      HORIZONTAL,
      VERTICAL;

      public Xe[] facings() {
         switch (this) {
            case HORIZONTAL:
               return new Xe[]{Xe.NORTH, Xe.EAST, Xe.SOUTH, Xe.WEST};
            case VERTICAL:
               return new Xe[]{Xe.UP, Xe.DOWN};
            default:
               throw new Error("Someone's been tampering with the universe!");
         }
      }

      public Xe random(Random var1) {
         Xe[] var2 = this.facings();
         return var2[var1.nextInt(var2.length)];
      }

      public boolean apply(Xe var1) {
         return var1 != null && var1.getAxis().getPlane() == this;
      }

      @Override
      public Iterator<Xe> iterator() {
         return Iterators.forArray(this.facings());
      }
   }
}
