package net.badlion.a;
import mc.*;


// $VF: synthetic class
class ld {
   static final int[] DA;
   static final int[] DB;

   static {
      DB = new int[Xv.a.values().length];

      try {
         DB[Xv.a.KEY_UP.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         DB[Xv.a.KEY_DOWN.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         DB[Xv.a.KEY_LEFT.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      try {
         DB[Xv.a.KEY_RIGHT.ordinal()] = 4;
      } catch (NoSuchFieldError var4) {
      }

      DA = new int[dH.a.values().length];

      try {
         DA[dH.a.TRANSPARENT.ordinal()] = 1;
      } catch (NoSuchFieldError var3) {
      }

      try {
         DA[dH.a.DARK.ordinal()] = 2;
      } catch (NoSuchFieldError var2) {
      }

      try {
         DA[dH.a.LIGHT.ordinal()] = 3;
      } catch (NoSuchFieldError var1) {
      }
   }
}
