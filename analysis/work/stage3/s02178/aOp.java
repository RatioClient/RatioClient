package net.badlion.a;
import mc.*;

public class aOp extends aOq implements UH {
   private UI cTV;
   private Xk cTW;
   private XX cTX;

   public aOp(wq var1) {
      super(var1);
   }

   @Override
   public UI Zz() {
      UI var1 = this.cTV;
      if (var1 == null) {
         pk var2 = ((wq)this.bJe()).c;
         if (var2 != null) {
            return this.cTV = var2.getBadlionEntity();
         }
      }

      return var1;
   }

   @Override
   public Xk Ww() {
      Xk var1 = this.cTW;
      if (var1 == null) {
         wq var2 = (wq)this.bJe();
         return !var2.i ? null : (this.cTW = new aQt(new cj(var2.d, var2.e, var2.f)));
      } else {
         return var1;
      }
   }

   @Override
   public XX Wx() {
      XX var1 = this.cTX;
      if (var1 == null) {
         wq var2 = (wq)this.bJe();
         return !var2.i ? null : (this.cTX = new aQE(var2.e().p(new cj(var2.d, var2.e, var2.f))));
      } else {
         return var1;
      }
   }
}
