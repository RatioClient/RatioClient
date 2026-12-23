package net.badlion.a;
import mc.*;

public class tO extends tN {
   public tO() {
      this.p(this.wH());
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   protected zu<?> wH() {
      return new zt()
         .bT("replay-effects-menu-container")
         .d(
            new zu[]{
               new Aa(LC.b("Effects Panel")).d(new tP(this)),
               ((Ab)new Ab().bT("replay-effects-menu-center-container"))
                  .d(
                     new zu[]{
                        new tK(LC.b("Camera"), gP.vU).bT("replay-effects-menu-entry").f(new tQ(this)),
                        new tK(tx.ENVIRONMENT.toString(), gP.xq).bT("replay-effects-menu-entry").f(new tR(this)),
                        new tK(tx.VISUAL.toString(), gP.vH).bT("replay-effects-menu-entry").f(new tS(this)),
                        new tK(tx.PLAYER.toString(), gP.yF).bT("replay-effects-menu-entry").f(new tT(this))
                     }
                  )
            }
         );
   }

   private void a(tx var1) {
      tE var2 = new tE(var1);
      db.getInstance().fI().c(var2, false);
      this.close();
   }
}
