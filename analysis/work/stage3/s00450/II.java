package net.badlion.a;
import mc.*;

public class II extends IJ<II> {
   private final Ah<?> CG;
   private boolean alk = false;

   public II(String var1, String... var2) {
      ((IJ)this.bT("hover-text-tooltip")).d(new zu[]{this.CG = new Ah<Ah<Ah<?>>>(var1).bT("hover-text-tooltip-text").aH(7)});
      if (var2 != null) {
         for (String var6 : var2) {
            this.bT(var6 + "-hover-text-tooltip");
            this.CG.bT(var6 + "-hover-text-tooltip-text");
         }
      }
   }

   public II cB(boolean var1) {
      this.CG.N(var1);
      return this;
   }

   public II cA(String var1) {
      if (!this.CG.getText().equals(var1) && this.sW != JZ.UNINITIALIZED) {
         this.CG.ca(var1);
         this.bm(true);
         return this;
      } else {
         return this;
      }
   }

   public II cC(boolean var1) {
      this.alk = var1;
      return this;
   }

   public String getText() {
      return this.CG.getText();
   }

   @Override
   protected void nR() {
      super.nR();
      this.CG.tO = this.tO;
   }

   public IJ<II> cD(boolean var1) {
      return (IJ<II>)(var1 || !this.alk || this.CG.getText() != null && !this.CG.getText().trim().isEmpty() ? (IJ)super.bj(var1) : this);
   }
}
