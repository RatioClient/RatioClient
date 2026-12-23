package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class hP extends yM {
   public hP() {
      this.c(
         new zu[]{
            new zt()
               .bT("escape-premium-upgrade-header-main")
               .d(new zu[]{new zt().bT("escape-premium-upgrade-header").d(new zu[]{((Ae)new Ae(gP.zR).bT("escape-premium-upgrade-header-body")).l(this.pb())})})
         }
      );
      this.aX(true);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private List<zu<?>> pb() {
      ArrayList var1 = new ArrayList();
      byte var2 = 0;
      var1.add(((Ae)new Ae(gP.zM).bT("escape-premium-upgrade-header-body-icon")).bx(true));
      var1.add(new AO("escape-premium-upgrade-header-body" + (var2 > 0 ? "-discount" : ""), LC.b("UPGRADE")).f(new hQ(this)));
      if (var2 > 0) {
         var1.add(
            ((Ay)((Ay)new Ay().Ba()).bT("escape-premium-upgrade-header-body-discount-side-btn"))
               .f(new hR(this))
               .y(
                  new zt()
                     .bT("escape-premium-upgrade-header-body-discount-side")
                     .d(
                        new zu[]{
                           new Ah(var2 + "%").bT("escape-premium-upgrade-header-body-discount-side-btn-text"),
                           (zu)((Ah)new Ah("OFF").bT("escape-premium-upgrade-header-body-discount-side-btn-text-bottom")).oA()
                        }
                     )
               )
         );
      }

      return var1;
   }
}
