package net.badlion.a;
import mc.*;

public class lZ extends lV {
   private final net.badlion.a.gz DP = new net.badlion.a.gz();

   public lZ() {
      super("center-insider-menu");
      Es var1 = this.rf();
      zt var2;
      var1.d(
         new zu[]{
            var2 = new zt().bT("lite-center-insider-menu-container").d(new zu[]{this.Ew = new zV().bT("center-insider-menu-container-search").n(this.qW())})
         }
      );
      if (var1 instanceof oR || db.eX()) {
         var2.bT("skyblock-lite-center-insider-menu-container");
      }

      var1.a(aHj.PREMIUM);
      if (var1 instanceof EA) {
         EA var3 = (EA)var1;
         var3.DJ();
         var3.ss();
      }

      this.BI = var1.sk();
      this.BI.B(var1x -> this.Ew.aK(var1x));
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.zy().bg(false);
      this.zy().bf(true);
      this.aT(this.ri());
      this.aL(true);
      this.a(new yX(zc.CENTER, 100L));
   }

   @Override
   protected void qr() {
      super.qr();
      this.DP.render();
   }

   @Override
   public boolean e(int var1, int var2, boolean var3) {
      boolean var4 = super.e(var1, var2, var3);
      this.DP.c(var1, var2, var4 || this.H(var1, var2));
      return var4;
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4 && !this.H(var1, var2)) {
         this.DP.z(var1, var2);
      }

      return var4;
   }

   @Override
   public gG.a B(int var1, int var2) {
      gG.a var3 = super.B(var1, var2);
      if (var3 == null) {
         var3 = this.DP.B(var1, var2);
      }

      return var3;
   }

   protected Es<?> rf() {
      return new EA();
   }

   protected boolean ri() {
      return true;
   }
}
