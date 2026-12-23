package net.badlion.a;
import mc.*;

public abstract class aJw<B> {
   protected final B cJN;
   private final byte[] cJO;
   private final int cJP;
   private final int cJQ;
   private int index;

   public aJw(B var1, byte[] var2, int var3, int var4) {
      this.cJN = (B)var1;
      this.cJO = var2;
      this.cJP = var3;
      this.cJQ = var4;
   }

   public aJw(B var1, byte[] var2, int var3) {
      this((B)var1, var2, 0, var3);
   }

   public aJw(B var1, byte[] var2) {
      this((B)var1, var2, 0, var2.length);
   }

   public aJw(B var1, int var2) {
      this((B)var1, new byte[var2]);
   }

   public final void k(byte var1) {
      int var2 = this.index;
      byte[] var3 = this.cJO;
      if (var2 == this.cJQ) {
         this.c(var3, this.cJP, var2);
         var2 = 0;
         this.index = 1;
      } else {
         this.index = var2 + 1;
      }

      var3[var2] = var1;
   }

   public final void flush() {
      int var1 = this.index;
      if (var1 != 0) {
         this.c(this.cJO, this.cJP, var1);
         this.index = 0;
      }
   }

   public final B bDu() {
      return this.cJN;
   }

   protected abstract void c(byte[] var1, int var2, int var3);
}
