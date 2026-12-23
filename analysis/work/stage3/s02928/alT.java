package net.badlion.a;
import mc.*;

public class alT extends alQ {
   private final int bwD;
   private final int bwE;
   private final int bwF;
   private final int bwG;

   public alT(int var1, int var2, int var3, int var4) {
      this.bwD = var1;
      this.bwE = var2;
      this.bwF = var3;
      this.bwG = var4;
   }

   @Override
   public void g(alH var1) {
      var1.fB(this.bwE);
      var1.fC(this.bwG);
   }

   @Override
   public void h(alH var1) {
      var1.fB(this.bwD);
      var1.fC(this.bwF);
   }
}
