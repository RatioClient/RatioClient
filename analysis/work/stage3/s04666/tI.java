package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.Map.Entry;

public class tI extends tN {
   private final Yq GR;

   public tI(Yq var1) {
      this.GR = var1;
      this.p(this.wH());
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   protected zu<?> wH() {
      Ab var1 = (Ab)new Ab().bT("replay-effects-menu-center-mod-settings");
      zt var2 = new zt()
         .bT("replay-effects-mod-options")
         .d(new zu[]{new zt().bT("smm-mod-options-header").d(new zu[]{new Ah(this.GR.getDisplayName()).bT("smm-mod-options-header-title")})});
      this.j(var2);
      var1.d(new zu[]{var2});
      return new zt().bT("replay-effects-menu-container").d(new zu[]{new Aa(this.GR.getDisplayName()).d(new tJ(this)), var1});
   }

   private void j(zu<?> var1) {
      Map var2 = this.GR.getSettings(this.TW, 600.0F);

      for (Entry var4 : var2.entrySet()) {
         for (Entry var6 : ((Map)var4.getValue()).entrySet()) {
            if (!(var6.getKey() instanceof FF) && (!(var6.getKey() instanceof FH) || !((FH)var6.getKey()).EG())) {
               var1.d((zu)var6.getKey());
            }
         }
      }
   }
}
