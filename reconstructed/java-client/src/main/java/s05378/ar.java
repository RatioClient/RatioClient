package net.badlion.clientcommon.mods.render;
import mc.*;


// $VF: synthetic class
class ar {
   static int[] cbm = new int[aq.b.CIRCLE.values().length];
   static int[] cbl = new int[net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM.values().length];
   static final int[] aba = new int[net.badlion.clientcommon.mods.render.crosshair.b.values().length];
   static {
      try {
         aba[net.badlion.clientcommon.mods.render.crosshair.b.AUTO.ordinal()] = 1;
      } catch (NoSuchFieldError var15) {
      }

      try {
         aba[net.badlion.clientcommon.mods.render.crosshair.b.SMALL.ordinal()] = 2;
      } catch (NoSuchFieldError var14) {
      }

      try {
         aba[net.badlion.clientcommon.mods.render.crosshair.b.MEDIUM.ordinal()] = 3;
      } catch (NoSuchFieldError var13) {
      }

      try {
         aba[net.badlion.clientcommon.mods.render.crosshair.b.LARGE.ordinal()] = 4;
      } catch (NoSuchFieldError var12) {
      }

      cbm = new int[aq.b.values().length];

      try {
         cbm[aq.b.CIRCLE.ordinal()] = 1;
      } catch (NoSuchFieldError var11) {
      }

      try {
         cbm[aq.b.SQUARE.ordinal()] = 2;
      } catch (NoSuchFieldError var10) {
      }

      try {
         cbm[aq.b.ARROW.ordinal()] = 3;
      } catch (NoSuchFieldError var9) {
      }

      try {
         cbm[aq.b.CROSS.ordinal()] = 4;
      } catch (NoSuchFieldError var8) {
      }

      try {
         cbm[aq.b.X.ordinal()] = 5;
      } catch (NoSuchFieldError var7) {
      }

      try {
         cbm[aq.b.DOT.ordinal()] = 6;
      } catch (NoSuchFieldError var6) {
      }

      try {
         cbm[aq.b.CIRCLE_DOT.ordinal()] = 7;
      } catch (NoSuchFieldError var5) {
      }

      try {
         cbm[aq.b.TRIANGLE.ordinal()] = 8;
      } catch (NoSuchFieldError var4) {
      }

      cbl = new int[net.badlion.clientcommon.mods.render.crosshair.b.values().length];

      try {
         cbl[net.badlion.clientcommon.mods.render.crosshair.a.CUSTOM.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         cbl[net.badlion.clientcommon.mods.render.crosshair.a.PRESET.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         cbl[net.badlion.clientcommon.mods.render.crosshair.a.CANVAS.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
