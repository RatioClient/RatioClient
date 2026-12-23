package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class BH extends AM<BH> {
   private final aDt ZL;

   public BH(aDt var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<Boolean> var3) {
      this.ZL = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK});
      this.bT("lite-cosmetics-outfit-menu-outfit-container")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("lite-cosmetics-outfit-menu-outfit-header-container"))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("lite-cosmetics-outfit-menu-outfit-header-title-input-container"))
                           .d(
                              new zu[]{
                                 new EC.a()
                                    .w(var2)
                                    .b(EO.aff)
                                    .cj(LC.b("Enter a name..."))
                                    .DX()
                                    .bT("lite-cosmetics-outfit-menu-outfit-header-title-input")
                                    .cf(var1.getName())
                              }
                           ),
                        ((AC)((AC)new AC(gP.vk).bT("lite-cosmetics-outfit-menu-outfit-header-delete-icon")).f(new BI(this, var3))).b(Ae.a.BOTH)
                     }
                  ),
               ((Ab)new Ab().bT("lite-cosmetics-outfit-menu-outfit-listing-container")).l(this.CF())
            }
         );
   }

   private Collection<zu<?>> CF() {
      ArrayList var1 = new ArrayList();

      for (aCU var3 : this.ZL.buK()) {
         var1.add(new zt().bT("lite-cosmetics-outfit-menu-outfit-listing-row").y(new Ah(var3.getName()).bT("lite-cosmetics-outfit-menu-outfit-listing")));
      }

      return var1;
   }
}
