package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.aBR;
import net.badlion.a.gb;

// $VF: synthetic class
class cB {
   static int[] ceh = new int[aBR.DOT.values().length];
   static int[] cef = new int[cz.b.COMPASS.values().length];
   static int[] ceg = new int[cz.a.NW.values().length];
   static final int[] bEO = new int[gb.values().length];
   static {
      try {
         bEO[gb.TEXT.ordinal()] = 1;
      } catch (NoSuchFieldError var18) {
      }

      try {
         bEO[gb.GRAPHICS.ordinal()] = 2;
      } catch (NoSuchFieldError var17) {
      }

      ceh = new int[aBR.values().length];

      try {
         ceh[aBR.DOT.ordinal()] = 1;
      } catch (NoSuchFieldError var16) {
      }

      try {
         ceh[aBR.SMALL_DOT.ordinal()] = 2;
      } catch (NoSuchFieldError var15) {
      }

      try {
         ceh[aBR.ICON.ordinal()] = 3;
      } catch (NoSuchFieldError var14) {
      }

      ceg = new int[cz.a.values().length];

      try {
         ceg[cz.a.NW.ordinal()] = 1;
      } catch (NoSuchFieldError var13) {
      }

      try {
         ceg[cz.a.N.ordinal()] = 2;
      } catch (NoSuchFieldError var12) {
      }

      try {
         ceg[cz.a.NE.ordinal()] = 3;
      } catch (NoSuchFieldError var11) {
      }

      try {
         ceg[cz.a.E.ordinal()] = 4;
      } catch (NoSuchFieldError var10) {
      }

      try {
         ceg[cz.a.SE.ordinal()] = 5;
      } catch (NoSuchFieldError var9) {
      }

      try {
         ceg[cz.a.S.ordinal()] = 6;
      } catch (NoSuchFieldError var8) {
      }

      try {
         ceg[cz.a.SW.ordinal()] = 7;
      } catch (NoSuchFieldError var7) {
      }

      try {
         ceg[cz.a.W.ordinal()] = 8;
      } catch (NoSuchFieldError var6) {
      }

      cef = new int[cz.a.values().length];

      try {
         cef[cz.b.COMPASS.ordinal()] = 1;
      } catch (NoSuchFieldError var5) {
      }

      try {
         cef[cz.b.SIMPLE.ordinal()] = 2;
      } catch (NoSuchFieldError var4) {
      }

      try {
         cef[cz.b.CLASSIC.ordinal()] = 3;
      } catch (NoSuchFieldError var3) {
      }

      try {
         cef[cz.b.FANCY_COMPASS.ordinal()] = 4;
      } catch (NoSuchFieldError var2) {
      }

      try {
         cef[cz.b.REAL_COMPASS.ordinal()] = 5;
      } catch (NoSuchFieldError var1) {
      }
   }
}
