package net.badlion.a;
import mc.*;

import org.joml.Vector3i;
import org.joml.Vector3ic;

public enum UA {
   DOWN(new Vector3i(0, -1, 0)),
   UP(new Vector3i(0, 1, 0)),
   NORTH(new Vector3i(0, 0, -1)),
   SOUTH(new Vector3i(0, 0, 1)),
   WEST(new Vector3i(-1, 0, 0)),
   EAST(new Vector3i(1, 0, 0));

   public static final UA[] VALUES = values();
   private final Vector3ic normal;

   private UA(Vector3ic var3) {
      this.normal = var3;
   }

   public static UA fromOrdinal(int var0) {
      return VALUES[var0];
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static float sleepDirectionToRotation(UA var0) {
      switch (var0) {
         case SOUTH:
            return 90.0F;
         case WEST:
            return 0.0F;
         case NORTH:
            return 270.0F;
         case EAST:
            return 180.0F;
         default:
            return 0.0F;
      }
   }

   public static UA rotationToSleepDirection(float var0) {
      if (var0 == 90.0F) {
         return SOUTH;
      } else if (var0 == 270.0F) {
         return WEST;
      } else if (var0 == 0.0F) {
         return NORTH;
      } else {
         return var0 == 180.0F ? EAST : UP;
      }
   }

   public int getStepX() {
      return this.normal.x();
   }

   public int getStepY() {
      return this.normal.y();
   }

   public int getStepZ() {
      return this.normal.z();
   }
}
