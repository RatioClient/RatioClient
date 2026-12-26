package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.gb;

// $VF: synthetic class
class cL {
   static int[] cew = new int[cJ.a.ICON.values().length];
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

      cew = new int[cJ.a.values().length];

      try {
         cew[cJ.a.ICON.ordinal()] = 1;
      } catch (NoSuchFieldError var2) {
      }

      try {
         cew[cJ.a.TEXT.ordinal()] = 2;
      } catch (NoSuchFieldError var1) {
      }
   }
}
