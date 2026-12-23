package net.badlion.a;
import mc.*;

class s implements Runnable {
   s(r var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      this.cS = var1;
      this.cM = var2;
      this.cN = var4;
      this.cO = var6;
      this.cP = var8;
      this.cQ = var10;
      this.cR = var12;
   }

   @Override
   public void run() {
      wx var1 = new wx(this.cS.cL.o, this.cM, this.cN, this.cO);
      var1.c(this.cP, this.cQ, this.cR, 1.0F, 0.0F);
      this.cS.cL.o.d(var1);
   }
}
