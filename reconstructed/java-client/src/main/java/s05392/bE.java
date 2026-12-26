package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.gb;

// $VF: synthetic class
class bE {
   static int[] ccI = new int[bC.a.NOT_ON_TARGET.values().length];
   static final int[] bEO = new int[gb.values().length];
   static {
      try {
         bEO[gb.TEXT.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         bEO[gb.GRAPHICS.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      ccI = new int[bC.a.values().length];

      try {
         ccI[bC.a.NOT_ON_TARGET.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         ccI[bC.a.HAS_NOT_ATTACKED.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ccI[bC.a.ATTACKING.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
