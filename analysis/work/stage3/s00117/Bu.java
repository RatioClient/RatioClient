package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class Bu extends Ab<Bu> {
   private final aDt ZL;
   private net.badlion.clientcommon.util.cx<Boolean> ZM;

   public Bu(aDt var1, net.badlion.clientcommon.util.cx<String> var2, net.badlion.clientcommon.util.cx<Boolean> var3) {
      this.ZL = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK});
      this.bT("cosmetics-outfit-menu-outfit-container")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("cosmetics-outfit-menu-outfit-header-container"))
                  .d(
                     new zu[]{
                        new EC.a().w(var2).b(EO.aff).cj(LC.b("Enter a name...")).DX().bT("cosmetics-outfit-menu-outfit-header-title-input").cf(var1.getName()),
                        ((AC)((AC)new AC(gP.vk).bT("cosmetics-outfit-menu-outfit-header-delete-icon")).f(new Bv(this, var3))).b(Ae.a.BOTH)
                     }
                  ),
               ((Ab)new Ab().bT("cosmetics-outfit-menu-outfit-listing-container")).l(this.CF())
            }
         );
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2)) {
         if (this.ZM != null) {
            this.ZM.update(true);
         }

         this.setSelected(true);
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   private Collection<zu<?>> CF() {
      ArrayList var1 = new ArrayList();

      for (aCU var3 : this.ZL.buK()) {
         var1.add(new zt().bT("cosmetics-outfit-menu-outfit-listing-row").y(new Ah(var3.getName()).bT("cosmetics-outfit-menu-outfit-listing")));
      }

      return var1;
   }

   public void k(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.ZM = var1;
   }

   public void setSelected(boolean var1) {
      if (var1) {
         this.bT("cosmetics-outfit-menu-outfit-container-active");
      } else {
         this.bU("cosmetics-outfit-menu-outfit-container-active");
      }

      this.nx();
   }
}
