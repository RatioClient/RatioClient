package net.badlion.clientcommon.util;
import mc.*;

import java.util.Arrays;

public final class aL {
   private static final int[] cGm = new int[0];
   private int[] cGn;
   private int position;

   public aL(int[] var1, int var2) {
      this.cGn = var1;
      this.position = var2;
   }

   public aL(int[] var1) {
      this.cGn = var1;
   }

   public aL(int var1) {
      this.cGn = new int[var1];
   }

   public aL() {
      this.cGn = cGm;
   }

   public void add(int var1) {
      int var2 = this.position++;
      this.is(var2)[var2] = var1;
   }

   public int[] s(int[] var1) {
      int var2 = this.position;
      if (var1.length < var2) {
         var1 = Arrays.copyOf(var1, var2);
      }

      System.arraycopy(this.cGn, 0, var1, 0, var2);
      return var1;
   }

   public int[] toArray() {
      return Arrays.copyOf(this.cGn, this.position);
   }

   public void setPosition(int var1) {
      this.position = var1;
   }

   private int[] is(int var1) {
      int[] var2 = this.cGn;
      byte var3 = 1;
      if (var2 == cGm) {
         var1 = 16;
         var3 = 0;
      }

      if (var1 >= var2.length) {
         var2 = Arrays.copyOf(var2, var1 + (var1 >> var3));
         return this.cGn = var2;
      } else {
         return var2;
      }
   }
}
