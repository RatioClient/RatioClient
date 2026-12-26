package net.badlion.a;
import mc.*;


// $VF: synthetic class
class Nh {
   static int[] aAq = new int[Nc.c.COLOR_FLOAT.values().length];
   static final int[] aAn = new int[Nc.b.values().length];
   static {
      try {
         aAn[Nc.b.BUFFER.ordinal()] = 1;
      } catch (NoSuchFieldError var9) {
      }

      try {
         aAn[Nc.b.BUFFER_MULTI_SAMPLE.ordinal()] = 2;
      } catch (NoSuchFieldError var8) {
      }

      try {
         aAn[Nc.b.TEXTURE.ordinal()] = 3;
      } catch (NoSuchFieldError var7) {
      }

      aAq = new int[Nc.b.values().length];

      try {
         aAq[Nc.c.COLOR_FLOAT.ordinal()] = 1;
      } catch (NoSuchFieldError var6) {
      }

      try {
         aAq[Nc.c.COLOR.ordinal()] = 2;
      } catch (NoSuchFieldError var5) {
      }

      try {
         aAq[Nc.c.DEPTH.ordinal()] = 3;
      } catch (NoSuchFieldError var4) {
      }

      try {
         aAq[Nc.c.DEPTH_16.ordinal()] = 4;
      } catch (NoSuchFieldError var3) {
      }

      try {
         aAq[Nc.c.MC_DEPTH.ordinal()] = 5;
      } catch (NoSuchFieldError var2) {
      }

      try {
         aAq[Nc.c.STENCIL.ordinal()] = 6;
      } catch (NoSuchFieldError var1) {
      }
   }
}
