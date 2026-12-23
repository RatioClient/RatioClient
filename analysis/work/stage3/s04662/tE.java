package net.badlion.a;
import mc.*;

public class tE extends tN {
   private final tx Ol;

   public tE(tx var1) {
      this.Ol = var1;
      this.p(this.wH());
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   protected zu<?> wH() {
      Ab var1 = (Ab)new Ab().bT("replay-effects-menu-center-container");

      for (net.badlion.clientcommon.util.co var4 : agf.bdC.get(this.Ol)) {
         Yq var5 = (Yq)var4.get();
         if (var5 != null) {
            Ay var6 = (Ay)((Ay)new Ay().f(new tF(this, var5)).bT("button default-outline default-rounding")).bT("replay-effects-row-mods-container-mod");
            net.badlion.clientcommon.util.az var7 = new net.badlion.clientcommon.util.az(var5.isEnabled());
            var6.d(
               new zu[]{
                  ((Ae)new Ae(var5.getIconTextureKey()).bT("smm-row-mods-container-mod-icon")).bx(true),
                  new Ah(var5.getDisplayName()).bT("replay-effects-mods-container-mod-text"),
                  new Aw(var7, new tG(this, var5)).bT("smm-row-mods-container-mod-toggle")
               }
            );
            var1.d(new zu[]{var6});
         }
      }

      return new zt().bT("replay-effects-menu-container").d(new zu[]{new Aa(this.Ol.toString()).d(new tH(this)), var1});
   }

   private void q(Yq var1) {
      tI var2 = new tI(var1);
      db.getInstance().fI().c(var2, false);
      this.close();
   }
}
