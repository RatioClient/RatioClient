package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class amM extends yM {
   private final Map<String, AO<?>> byS = new HashMap<>();
   private final zt byT;

   public amM() {
      this.bQ("skyblock-sign-autofill");
      this.byT = new zt().bT("sba-sign-autofill-container");
      this.p(this.byT);
      this.init();
      this.aG(false);
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public void K(String var1, String var2) {
      if (ais.bia.C(amM.class)) {
         if (!this.byS.containsKey(var1)) {
            AO var3 = (AO)((AO)new AO(var1).f(() -> {
               if (db.minecraft.US() != null) {
                  Wq var1x = db.minecraft.US().afQ();
                  if (var1x != null) {
                     Xl[] var2x = var1x.afH();
                     var2x[0] = net.badlion.clientcommon.util.ab.mp(var2);
                     var1x.a(var2x);
                     var1x.close();
                  }
               }
            })).bT("sba-sign-autofill-button");
            this.byS.put(var1, var3);
            this.aOs();
         }
      }
   }

   private void aOs() {
      for (zu var2 : this.byT.getChildren()) {
         var2.rE();
      }

      this.byT.getChildren().clear();

      for (AO var4 : this.byS.values()) {
         this.byT.y(var4);
         var4.k(this);
      }

      this.byT.bm(true);
   }
}
