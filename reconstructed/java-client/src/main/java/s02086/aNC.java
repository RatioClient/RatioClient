package net.badlion.a;
import mc.*;


import org.joml.Quaternionf;

public class aNC implements aNE<Quaternionf> {




   public Quaternionf get() {
      return this.bHm();
   }


   public void ab(Quaternionf var1) {
   }

   public void setTarget(Quaternionf var1) {
      this.c(var1);
   }

   public Quaternionf getTarget() {
      return this.bHn();
   }

   private float ale;
   private Quaternionf cTm;
   private Quaternionf cTn;
   private long tL = -1L;

   public aNC(Quaternionf var1, float var2) {
      this.cTm = var1;
      this.cTn = var1;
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
      this.cTn.nlerp(this.cTm, Math.min(1.0F, var3 * this.ale));
   }

   public Quaternionf bHm() {
      return this.cTn;
   }

   public Quaternionf bHn() {
      return this.cTm;
   }

   public void b(Quaternionf var1) {
      this.cTm = var1;
   }

   @Override
   public void ej(float var1) {
      this.ale = var1;
   }

   public void c(Quaternionf var1) {
      this.cTn = var1;
   }

   @Override
   public boolean isFinished() {
      return this.cTn.equals(this.cTm);
   }
}
