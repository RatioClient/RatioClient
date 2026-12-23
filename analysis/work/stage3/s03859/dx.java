package net.badlion.a;
import mc.*;

public final class dx {
   private final int[] mQ;
   private final net.badlion.clientcommon.util.j.a hL;

   public dx(int[] var1, net.badlion.clientcommon.util.j.a var2) {
      this.mQ = var1;
      this.hL = var2;
   }

   public int P(int var1) {
      if (var1 >= 0) {
         int[] var2 = this.mQ;
         if (var1 < this.mQ.length) {
            return var2[var1];
         }
      }

      return -1;
   }

   public int[] gx() {
      return this.mQ;
   }

   public net.badlion.clientcommon.util.j.a eK() {
      return this.hL;
   }
}
