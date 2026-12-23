package net.badlion.a;
import mc.*;

public class jL extends je {
   public jL() {
      yM var1;
      if (db.minecraft.kA() != null) {
         var1 = yQ.a(yQ.Am(), jn.a.YOUR_COSMETICS);
      } else {
         var1 = yQ.a(yQ.Aj(), jn.a.YOUR_COSMETICS);
      }

      this.b(var1);
      this.aM(true);
      this.aN(db.minecraft.kA() == null);
   }

   public jL(jS var1) {
      this.b(var1);
      this.aM(true);
      this.aN(db.minecraft.kA() == null);
   }

   @Override
   protected void pO() {
      Ab var1 = (Ab)((Ab)new Ab().bT("lite-cosmetics-outfit-menu-container"))
         .d(
            new zu[]{
               new Aa(LC.b("Cosmetic Outfits")).BU(),
               new zt().bT("lite-cosmetics-outfit-menu-outfits-anchor").l(this.pP()).y(this.pR()),
               ((Ab)new Ab().bT("lite-cosmetics-outfit-menu-footer-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).bT("lite-cosmetics-outfit-menu-footer-cancel-btn")).f(new jM(this)),
                        ((AO)new AO(LC.b("Apply")).bT("lite-cosmetics-outfit-menu-footer-apply-btn")).f(new jN(this))
                     }
                  )
            }
         );
      this.p(var1);
   }

   @Override
   protected Ay<?> pR() {
      net.badlion.clientcommon.util.cx var1 = this.pQ();
      return new AO("lite-cosmetics-add-outfit", LC.b("Create New Outfit")).f(new jP(this, var1));
   }

   @Override
   protected zu<?> a(aDt var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<Boolean> var3) {
      return new BH(var1, var2, var3).f(new jR(this, var1)).j(new jQ(this, var1));
   }

   @Override
   public void qr() {
   }
}
