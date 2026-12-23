package net.badlion.a;
import mc.*;

public class Qi extends Qg<Float> {
   private final float aeQ;
   private final float aeR;
   private final boolean aHw;
   private float value;

   public Qi(Qa var1, int var2, int var3, float var4, float var5, boolean var6, Um<Float> var7, Ui<Float> var8) {
      super(var1, var2, var3, var7, var8);
      this.aeQ = var4;
      this.aeR = var5;
      this.aHw = var6;
   }

   public void c(Float var1) {
      this.value = Math.min(this.aeR, Math.max(this.aeQ, var1));
      super.bT((this.value - this.aeQ) / (this.aeR - this.aeQ));
   }

   public Float TT() {
      return this.value;
   }

   @Override
   protected void bS(float var1) {
      var1 *= this.aeR - this.aeQ;
      var1 += this.aeQ;
      this.value = var1;
      if (this.aHw) {
         this.value = (int)this.value;
      } else {
         this.value = (int)(this.value * 100.0F) / 100.0F;
      }
   }
}
