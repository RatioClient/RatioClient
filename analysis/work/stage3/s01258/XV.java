package net.badlion.a;
import mc.*;

public enum XV {
   SURVIVAL,
   CREATIVE,
   ADVENTURE,
   SPECTATOR;

   private static final boolean SHIFT_DOWN = !db.getInstance().fr().is1_17AndUp();

   public static XV fromMinecraftEnum(Enum<?> var0) {
      int var1 = var0.ordinal();
      if (SHIFT_DOWN) {
         var1--;
      }

      switch (var1) {
         case 0:
            return SURVIVAL;
         case 1:
            return CREATIVE;
         case 2:
            return ADVENTURE;
         case 3:
            return SPECTATOR;
         default:
            return null;
      }
   }
}
