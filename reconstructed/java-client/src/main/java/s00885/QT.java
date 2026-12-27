package net.badlion.a;
import mc.*;


class QT implements Um<Integer> {





   private final Qw aHM;
   private final Uh aHG;
   private final String aIa;
   private final String[] aIb;
   QT(Qw var1, Uh var2, String var3, String[] var4) {
      this.aHM = var1;
      this.aHG = var2;
      this.aIa = var3;
      this.aIb = var4;
   }

   public String format(Integer var1) {
      return this.aHG.c(this.aIa, this.aIb[var1]);
   }
}
