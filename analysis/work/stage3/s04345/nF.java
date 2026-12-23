package net.badlion.a;
import mc.*;

import java.util.ArrayList;

class nF implements Runnable {
   nF(nE var1, ArrayList var2) {
      this.Hl = var1;
      this.Hk = var2;
   }

   @Override
   public void run() {
      for (zu var2 : nB.b(this.Hl.Hi).getChildren()) {
         var2.rE();
      }

      nB.b(this.Hl.Hi).getChildren().clear();

      for (aeW var6 : this.Hk) {
         Object var3 = var6.awB() != null ? nB.sS().format(var6.awB()) : "";
         zt var4 = new zt()
            .bT("popup-menu-anchor-no-space")
            .d(new zu[]{new Ah(" - " + var6.awA()).bT("popup-menu-label"), new Ah(WY.BOLD + var3).bT("popup-menu-label-right")});
         nB.b(this.Hl.Hi).y(var4);
         var4.k(this.Hl.Hi);
      }

      this.Hl.Hi.getElements().get(0).Bl();
   }
}
