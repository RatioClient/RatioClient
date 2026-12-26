package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.gb;

// $VF: synthetic class
class bm {
   static int[] ccb = new int[bh.a.PERCENT.values().length];
   static final int[] bEO = new int[gb.values().length];
   static {
      try {
         bEO[gb.TEXT.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         bEO[gb.GRAPHICS.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      ccb = new int[bh.a.values().length];

      try {
         ccb[bh.a.PERCENT.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         ccb[bh.a.TOTAL.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
