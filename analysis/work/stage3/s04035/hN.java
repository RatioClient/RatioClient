package net.badlion.a;
import mc.*;

public class hN extends yM {
   public hN() {
      this.c(
         new zu[]{
            new zt()
               .bT("escape-premium-upgrade-footer-main")
               .d(
                  new zu[]{
                     new zt()
                        .bT("escape-premium-upgrade-footer")
                        .d(
                           new zu[]{
                              ((AI)new AI("escape-premium-upgrade-footer", gP.zI, LC.b("UPGRADE")).f(new hO(this)))
                                 .d(new zu[]{new II(LC.b("20% OFF"), "escape-premium").a(IJ.a.DOWN).cG(true).bu(6)})
                           }
                        )
                  }
               )
         }
      );
      this.aX(true);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
