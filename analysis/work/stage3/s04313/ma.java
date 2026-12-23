package net.badlion.a;
import mc.*;

public class ma extends lW {
   private final EN<?> BI;
   private final Ab<?> EH;

   public ma() {
      Es var1 = this.rf();
      zt var2;
      var1.d(new zu[]{var2 = new zt().bT("lite-center-insider-menu-container").d(new zu[]{this.EH = this.rd()})});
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
      this.BI.B(var0 -> {});
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.zy().bg(false);
      this.zy().bf(true);
      this.aT(this.ri());
      this.aM(true);
      this.aL(true);
      this.a(new yX(zc.CENTER, 100L));
   }

   protected boolean ri() {
      return true;
   }
}
