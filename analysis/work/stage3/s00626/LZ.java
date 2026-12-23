package net.badlion.a;
import mc.*;

import org.joml.Vector3i;

public enum LZ {
   SOLID,
   CUTOUT_MIPPED,
   CUTOUT,
   TRANSLUCENT,
   TRIPWIRE;

   public static final LZ[] VALUES = values();

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int getSizeForLayer(LZ var0, Vector3i var1) {
      switch (var0) {
         case SOLID:
            if (var1.y == 0) {
               if (!db.minecraft.getGameSettings().agt()) {
                  return 5000000;
               }

               return 1000000;
            }

            return var1.y < 0 ? 700000 : 100000;
         case CUTOUT:
            return 100000;
         case CUTOUT_MIPPED:
            if (!db.minecraft.getGameSettings().agt()) {
               return 100000;
            }

            return 1000000;
         case TRANSLUCENT:
            if (var1.y == 0) {
               return 500000;
            }

            return var1.y < 0 ? 100000 : 10000;
         case TRIPWIRE:
            return 10000;
         default:
            throw new UnsupportedOperationException("RenderType :" + var0 + " unsupported");
      }
   }
}
