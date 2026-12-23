package net.badlion.a;
import mc.*;

import java.util.Arrays;

public class awc {
   private static final int[] cjw = new int[2304];
   public static final awc cjx = new awc(cjw);
   private final int[] cjy;

   public awc(int[] var1) {
      this.cjy = var1;
   }

   public int[] bjN() {
      return this.cjy;
   }

   static {
      Arrays.fill(cjw, 0);
   }
}
