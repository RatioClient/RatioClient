package net.badlion.a;
import mc.*;


// $VF: synthetic class
class aCO {
   static int[] csv = new int[aCN.b.TOP_LEFT.values().length];
   static final int[] cns = new int[aCN.a.values().length];
   static {
      try {
         cns[aCN.a.RAINBOW.ordinal()] = 1;
      } catch (NoSuchFieldError var7) {
      }

      try {
         cns[aCN.a.CHROMA.ordinal()] = 2;
      } catch (NoSuchFieldError var6) {
      }

      try {
         cns[aCN.a.BREATHING.ordinal()] = 3;
      } catch (NoSuchFieldError var5) {
      }

      csv = new int[aCN.a.values().length];

      try {
         csv[aCN.b.TOP_LEFT.ordinal()] = 1;
      } catch (NoSuchFieldError var4) {
      }

      try {
         csv[aCN.b.BOTTOM_LEFT.ordinal()] = 2;
      } catch (NoSuchFieldError var3) {
      }

      try {
         csv[aCN.b.BOTTOM_RIGHT.ordinal()] = 3;
      } catch (NoSuchFieldError var2) {
      }

      try {
         csv[aCN.b.TOP_RIGHT.ordinal()] = 4;
      } catch (NoSuchFieldError var1) {
      }
   }
}
