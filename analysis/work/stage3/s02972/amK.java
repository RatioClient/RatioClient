package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class amK extends yM {
   private final Map<String, AO<?>> byS = new HashMap<>();
   private final zt byT;

   public amK() {
      this.bQ("skyblock-container-buttons");
      this.byT = new zt().bT("sba-sign-autofill-container");
      this.p(this.byT);
      this.init();
      this.aG(false);
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   public void d(String var1, At.a var2) {
      if (ais.bia.C(amK.class)) {
         if (!this.byS.containsKey(var1)) {
            AO var3 = (AO)((AO)new AO(var1).f(var2)).bT("sba-sign-autofill-button");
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
