package net.badlion.a;
import mc.*;


public class aND implements aNE<Float> {
   @Override
   public void ab(Float var1) {
      this.h(var1);
   }

   @Override
   public void setTarget(Float var1) {
      this.g(var1);
   }

   @Override
   public Float get() {
      return this.bHo();
   }

   @Override
   public Float getTarget() {
      return this.bHp();
   }
   private float ale;
   private float afR;
   private float afQ;
   private long tL = -1L;

   public aND(float var1, float var2) {
      this.afR = var1;
      this.afQ = var1;
      this.ale = var2;
   }

   @Override
   public void update() {
      long var1 = System.nanoTime();
      float var3 = 0.0F;
      if (this.tL != -1L) {
         var3 = (float)(var1 - this.tL) / 1.0E9F;
      }

      this.tL = var1;
      float var4 = this.afR - this.afQ;
      float var5 = var4 * Math.min(1.0F, var3 * this.ale);
      this.afQ += var5;
      if (Math.abs(this.afQ - this.afR) < 0.001F) {
         this.afQ = this.afR;
      }
   }

   public Float bHo() {
      return this.afQ;
   }

   public Float bHp() {
      return this.afR;
   }

   public void g(Float var1) {
      this.afR = var1;
   }

   @Override
   public void ej(float var1) {
      this.ale = var1;
   }

   public void h(Float var1) {
      this.afQ = var1;
   }

   @Override
   public boolean isFinished() {
      return this.afQ == this.afR;
   }
}
