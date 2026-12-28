package net.badlion.a;
import mc.*;


// $VF: synthetic class
class zs {
   static final int[] VS = new int[net.badlion.clientcommon.mods.render.dq.values().length];
   static final int[] VR;

   static {
      try {
         VS[net.badlion.clientcommon.mods.render.dq.TOP.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         VS[net.badlion.clientcommon.mods.render.dq.MIDDLE.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         VS[net.badlion.clientcommon.mods.render.dq.BOTTOM.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      VR = new int[net.badlion.clientcommon.mods.render.aY.values().length];

      try {
         VR[net.badlion.clientcommon.mods.render.aY.LEFT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         VR[net.badlion.clientcommon.mods.render.aY.CENTER.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         VR[net.badlion.clientcommon.mods.render.aY.RIGHT.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
