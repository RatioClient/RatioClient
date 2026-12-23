package net.badlion.clientcommon.util;
import mc.*;

public enum bb {
   WATER,
   NIGHT_VISION,
   INVISIBILITY,
   LEAPING,
   FIRE_RESISTANCE,
   SWIFTNESS,
   SLOWNESS,
   WATER_BREATHING,
   HEALING,
   HARMING,
   POISON,
   REGENERATION,
   STRENGTH,
   WEAKNESS;

   private static final int POTION_BIT = 15;

   public static bb fromDamage(int var0) {
      bb var1;
      switch (var0 & 15) {
         case 1:
            var1 = REGENERATION;
            break;
         case 2:
            var1 = SWIFTNESS;
            break;
         case 3:
            var1 = FIRE_RESISTANCE;
            break;
         case 4:
            var1 = POISON;
            break;
         case 5:
            var1 = HEALING;
            break;
         case 6:
            var1 = NIGHT_VISION;
            break;
         case 7:
         default:
            var1 = WATER;
            break;
         case 8:
            var1 = WEAKNESS;
            break;
         case 9:
            var1 = STRENGTH;
            break;
         case 10:
            var1 = SLOWNESS;
            break;
         case 11:
            var1 = LEAPING;
            break;
         case 12:
            var1 = HARMING;
            break;
         case 13:
            var1 = WATER_BREATHING;
            break;
         case 14:
            var1 = INVISIBILITY;
      }

      return var1;
   }
}
