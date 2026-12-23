package net.badlion.a;
import mc.*;

public class aB extends avs {
   private final Qg<?> eT;
   private boolean eP;
   private float eU;

   public aB(Qg<?> var1, int var2, int var3) {
      super(var1.getId(), var2, var3, var1.getWidth(), var1.getHeight(), var1.getText());
      this.eT = var1;
      this.eU = var1.TS();
   }

   @Override
   protected void b(ave var1, int var2, int var3) {
      if (this.m) {
         if (this.eP) {
            this.E(var2);
         }

         var1.P().a(avs.a);
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         this.b(this.h + (int)(this.eU * (this.f - 8)), this.i, 0, 66, 4, 20);
         this.b(this.h + (int)(this.eU * (this.f - 8)) + 4, this.i, 196, 66, 4, 20);
      }
   }

   @Override
   public boolean c(ave var1, int var2, int var3) {
      if (super.c(var1, var2, var3)) {
         this.E(var2);
         this.eP = true;
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void a(int var1, int var2) {
      if (this.eP) {
         this.eT.TR();
      }

      this.eP = false;
   }

   @Override
   protected int a(boolean var1) {
      return 0;
   }

   private void E(int var1) {
      var1 -= 8;
      float var2 = this.eU;
      this.eU = (var1 - this.h + 4.0F) / (this.f - 8.0F);
      this.eU = ns.a(this.eU, 0.0F, 1.0F);
      if (this.eU != var2) {
         this.eT.bT(this.eU);
         this.eT.TQ();
         this.j = this.eT.getText();
      }

      this.eU = this.eT.TS();
   }
}
