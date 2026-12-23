package net.badlion.a;
import mc.*;

public class lF extends yM {
   public lF() {
      dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      zu var2 = new zt()
         .bT("lite-editing-popup")
         .d(
            new zu[]{
               new zt()
                  .bT("lite-editing-anchor-popup")
                  .d(
                     new zu[]{
                        new IH("lite-editing-anchor-popup", (String)null, LC.b("Mod Snapping")).s(new lH(this, var1)).f(new lG(this, var1)),
                        new IH("lite-editing-anchor-popup", (String)null, LC.b("Manual Alignment")).s(new lJ(this, var1)).f(new lI(this, var1)),
                        new IH("lite-editing-anchor-popup", (String)null, LC.b("Reset Mods")).f(new lK(this)),
                        new IH("lite-editing-anchor-popup", (String)null, LC.b("Help")).f(new lM(this))
                     }
                  )
            }
         );
      this.zy().be(true).bf(true);
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4) {
         this.close();
      }

      return var4;
   }
}
