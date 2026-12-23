package net.badlion.a;
import mc.*;

public abstract class aJx<B> {
   protected final B cJN;
   private final float[] cJR;
   private final int cJP;
   private final int cJQ;
   private int index;

   public aJx(B var1, float[] var2, int var3, int var4) {
      this.cJN = (B)var1;
      this.cJR = var2;
      this.cJP = var3;
      this.cJQ = var4;
   }

   public aJx(B var1, float[] var2, int var3) {
      this((B)var1, var2, 0, var3);
   }

   public aJx(B var1, float[] var2) {
      this((B)var1, var2, 0, var2.length);
   }

   public aJx(B var1, int var2) {
      this((B)var1, new float[var2]);
   }

   public final void ed(float var1) {
      int var2 = this.index;
      float[] var3 = this.cJR;
      if (var2 == this.cJQ) {
         this.b(var3, this.cJP, var2);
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
         this.b(this.cJR, this.cJP, var1);
         this.index = 0;
      }
   }

   public final B bDu() {
      return this.cJN;
   }

   protected abstract void b(float[] var1, int var2, int var3);
}
