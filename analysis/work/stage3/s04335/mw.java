package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.Map.Entry;

public class mw extends yM {
   private final Ab<?> FI;

   public mw() {
      axJ var1 = db.getInstance().getActiveModProfile().getWaypoints();
      String var2 = var1.isEnabled() ? LC.b("Enabled") : LC.b("Disabled");
      String var3 = var1.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
      AO var4 = new AO(var2);
      At.a var5 = () -> {
         qk var1x = new qk(
            LC.b("Reset Mod"), LC.b("Are you sure you want to reset {0}", var1.getDisplayName()), LC.b("Reset"), LC.b("Cancel"), qk.a.DELETE, var1xx -> {
               if (var1xx) {
                  var1.reset();
                  db.getInstance().fI().m(mw.class);
               }
            }
         );
         db.getInstance().fI().a(var1x, true);
      };
      At.a var6 = () -> {
         if (!var1.isForceDisabled() && !var1.isForceEnabled()) {
            var1.setEnabled(!var1.isEnabled());
            String var2x = var1.isEnabled() ? LC.b("Enabled") : LC.b("Disabled");
            String var3x = var1.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
            String var4x = !var1.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
            var4.setLabel(var2x);
            var4.bU(var4x);
            var4.bT(var3x);
            var4.Bl();
         }
      };
      Ab var7 = (Ab)((Ab)new Ab().bT("waypoints-menu-root"))
         .d(
            new zu[]{
               new Aa(LC.b("Waypoints")),
               this.FI = new Ab<Ab<?>>().bT("waypoints-menu-container"),
               ((Ab)new Ab().bT("waypoints-menu-footer"))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("waypoints-menu-footer-content"))
                           .d(new zu[]{((AO)new AO(LC.b("Reset Mod")).bT("cmm-mod-options-footer-reset-btn")).f(var5), ((AO)var4.bT(var3)).f(var6)})
                     }
                  )
            }
         );
      this.p(var7);
      this.init();
      this.rI();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void rI() {
      for (zu var2 : this.FI.getChildren()) {
         var2.rE();
      }

      this.FI.Bi();
      axJ var8 = db.getInstance().getActiveModProfile().getWaypoints();
      Map var9 = var8.a(this.TW, 984.0F, this::rI);

      for (Entry var4 : var9.entrySet()) {
         FN var5 = new FN(var8, null, (String)var4.getKey(), 1000.0F);

         for (Entry var7 : ((Map)var4.getValue()).entrySet()) {
            var5.a((String)var7.getValue(), (zu<?>)var7.getKey());
         }

         this.FI.y(var5);
         var5.k(this);
      }

      this.FI.Bl();
   }
}
