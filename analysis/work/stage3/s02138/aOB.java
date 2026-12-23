package net.badlion.a;
import mc.*;

public class aOB extends aOC implements UZ {
   private final xo cUm;

   public aOB(xo var1) {
      super(var1);
      this.cUm = var1;
   }

   @Override
   public int ZU() {
      return 9 - this.cUm.e().o_();
   }

   @Override
   public String ZQ() {
      og var1 = this.cUm.e();
      return var1.l_() ? var1.f_().c() : null;
   }

   @Override
   public int ZR() {
      return this.cUm.e().o_();
   }
}
