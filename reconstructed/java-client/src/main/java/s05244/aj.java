package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;


import net.badlion.a.Xe;

// $VF: synthetic class
class aj {
   static final int[] aNC;
   static final int[] bKk = new int[ai.a.values().length];

   static {
      try {
         bKk[ai.a.UP.ordinal()] = 1;
      } catch (NoSuchFieldError var8) {
      }

      try {
         bKk[ai.a.DOWN.ordinal()] = 2;
      } catch (NoSuchFieldError var7) {
      }

      try {
         bKk[ai.a.LEFT.ordinal()] = 3;
      } catch (NoSuchFieldError var6) {
      }

      try {
         bKk[ai.a.RIGHT.ordinal()] = 4;
      } catch (NoSuchFieldError var5) {
      }

      aNC = new int[Xe.values().length];

      try {
         aNC[Xe.NORTH.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         aNC[Xe.EAST.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         aNC[Xe.SOUTH.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         aNC[Xe.WEST.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
