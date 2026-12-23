package net.badlion.a;
import mc.*;

public class WO implements WM {
   float aMN;
   float aMO;
   float aMP;
   float aMQ;
   float aMR;

   public WO(float var1, float var2, float var3, float var4, float var5) {
      this.aMN = var1;
      this.aMO = var2;
      this.aMP = var3;
      this.aMQ = var4;
      this.aMR = var5;
   }

   @Override
   public float aiC() {
      return this.aMN;
   }

   @Override
   public float aiD() {
      return this.aMO;
   }

   @Override
   public float aiE() {
      return this.aMP;
   }

   @Override
   public float aiF() {
      return this.aMQ;
   }

   @Override
   public float getWidth() {
      return this.aMR;
   }
}
