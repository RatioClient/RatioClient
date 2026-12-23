package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import java.util.Iterator;
import java.util.Random;

public class mx extends nc {
   protected final Es<?> FJ = this.rJ();

   public mx() {
      this.BI = this.FJ.sk();
      this.BI.B(this::aK);
      this.FJ.a(aHj.MODS);
      this.p(this.FJ);
      this.ah(false);
      this.zy().v(this.FJ);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(new yX(zc.CENTER, 100L));
   }

   @Override
   public void ah(boolean var1) {
      if (this.Gx == null) {
         this.Gx = new zt().bT("cmm-mods-container-anchor").d(new zu[]{this.Gy = new zt().bT("cmm-mods-container-main").y(this.rK())});
      }

      this.rL();
      this.FJ.aW(LC.b("Filters"));

      for (Yv var5 : Yv.values()) {
         if (var5 != Yv.HYPIXEL || db.getInstance().fr().is1_8AndUp()) {
            this.a(var5);
         }
      }

      zu var6 = ai(false);
      if (var6 != null) {
         this.aO(false);
         this.FJ.st().y(var6);
      }

      if (this.FJ.st().isRegistered()) {
         this.FJ.st().Bl();
      }

      super.ah(var1);
   }

   public static zu<?> ai(boolean var0) {
      if (db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
         return null;
      } else {
         boolean var1 = db.getInstance().getWrapper().getPermissions().contains("insider");
         int var2 = new Random(db.getInstance().getWrapper().getBadlionUUID().hashCode()).nextInt(3) + 1;
         String var3 = var0 ? "mod-menu-ad" : "mod-menu-ad" + var2;
         String var4 = var0 ? "premium-sales" : "premium-test";
         gN var5;
         if (!var0 && var2 != 1) {
            var5 = var2 == 2 ? gP.zT : gP.zU;
         } else {
            var5 = var1 ? gP.zL : gP.zJ;
         }

         Object var6 = !var0 && var2 != 1 ? new AC("center-igm-premium-upsell", var5) : new Ay();
         if (db.getInstance().fh().bxS()) {
            zu var7 = ((Ab)new Ab().bT("lite-center-igm-premium-upsell-sale"))
               .d(
                  new zu[]{
                     new Ae(gP.zS).a(Ae.a.VERTICAL).bT("lite-center-igm-premium-upsell-sale-icon"),
                     new Ah(LC.b("20% Sale")).bT("lite-center-igm-premium-upsell-sale-text")
                  }
               );
            if (!var0 && var2 != 1) {
               ((Ay)var6).a(0, var7);
            } else {
               ((Ay)var6).y(var7);
            }
         }

         ((Ay)((Ay)((Ay)((Ay)var6).bE(true).a(new Jc().a(Jd.NEW_USER))).bT(var0 ? "left-center-igm-premium-upsell" : "center-igm-premium-upsell"))
               .bV("premium+UpsellAd"))
            .f(() -> {
               try {
                  db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", var4, "minecraft-client", var3));
               } catch (URISyntaxException var3x) {
                  db.minecraft.dI("https://store.badlion.net/category/premium");
               }
            });
         if (var0 || var2 == 1) {
            String var8 = var1 ? LC.b("Premium+") : LC.b("Premium");
            ((Ay)var6).y(
               ((Ab)new Ab().bT("lite-center-igm-premium-upsell-icon-container"))
                  .d(
                     new zu[]{
                        new Ae(var5).bT("lite-center-igm-premium-upsell-icon"),
                        ((Ah)new Ah(var8 + LC.b(" Features")).N(true)).bT("lite-center-igm-premium-upsell-title"),
                        var0 ? ((Ah)new Ah(LC.b(db.getInstance().fh().bxQ())).N(true)).bT("left-lite-center-igm-premium-upsell-text") : null
                     }
                  )
            );
         }

         if (!var0 && var2 == 1) {
            ((Ay)var6).y(
               ((Ab)new Ab().bT("lite-center-igm-premium-upsell-text-container"))
                  .d(new zu[]{((Ah)new Ah(LC.b(db.getInstance().fh().bxQ())).N(true)).bT("lite-center-igm-premium-upsell-text")})
            );
         }

         return (zu<?>)var6;
      }
   }

   @Override
   public void d(Yq var1) {
      super.se();
      String var2 = var1.isEnabled() ? LC.b("Enabled") : LC.b("Disabled");
      String var3 = var1.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
      Ys var4 = (Ys)var1;
      String var5 = var4.isShouldUseSettingsCategorySquares() && var4.getCurrentCategoryShown().isEmpty()
         ? "cmm-mod-category-squares-options-search"
         : "cmm-mod-options-search";
      Ay var6 = ((AO)new AO(var2).bT(var3)).f(() -> {
         if (!var1.isForceDisabled() && !var1.isForceEnabled()) {
            var1.setEnabled(!var1.isEnabled());
            this.d(var1);
            this.Gx = null;
         }
      });
      this.a(var1, var6);
      YC var7 = db.getInstance().getModProfileManager();
      boolean var8 = false;
      boolean var9 = false;
      if (!db.getInstance().fu().a(var1)) {
         if (var1 instanceof net.badlion.clientcommon.mods.render.aB || var7.aok().containsKey(var1.getClass())) {
            var8 = true;
         } else if (var7.v((Class<? extends Yq>)var1.getClass()) && !db.getInstance().fu().c(var1)) {
            var9 = true;
         }
      }

      zu var10 = null;
      if (var8 || var9) {
         var10 = ((Ab)new Ab().bT("cmm-new-mod-tag-container")).d(new zu[]{new Ah(var8 ? LC.b("New") : LC.b("Updated")).bT("cmm-new-mod-tag-container-text")});
      }

      this.GB = new zt().bT("cmm-mod-options").d(new zu[]{this.a(var4, var10), this.GC = new zV().bT(var5), this.b(var4, var6)});
      this.l(var1);
      this.rL();
      this.FJ.aW(LC.b("Go To"));
      this.a((Ys)var1);
      if (this.Gx != null) {
         this.Gx.rE();
         this.Gw.getChildren().remove(this.Gx);
      }

      this.Gw.y(this.GB);
      this.GB.k(this);
      this.Gw.Bl();
      this.FJ.st().Bl();
      super.d(var1);
   }

   protected Es<?> rJ() {
      return (Es<?>)new Et(LC.b("Filters")).d(new zu[]{this.Gw = new zt().bT("cmm-mods-container")});
   }

   protected FW a(Yq var1, net.badlion.clientcommon.util.bo var2) {
      return new FW(this, var1, var2, "cmm");
   }

   @Override
   protected zu<?> rK() {
      this.Gz = new CY().bT("cmm-mods-container-dragdrop").b(new mz(this)).c(new my(this));

      for (net.badlion.clientcommon.util.bo var2 : db.getInstance().getActiveModProfile().getModCategories().bCi()) {
         this.a(var2);
      }

      return this.Gz;
   }

   protected void a(net.badlion.clientcommon.util.bo var1) {
      this.Gz.d(new Da(new FA(this, var1)));
      if (var1.isOpen()) {
         for (Yq var3 : var1.bCp()) {
            if (this.Go.contains(var3)) {
               this.Gz.d(new Da(this.a(var3, var1)).g(var3.getClass()));
            }
         }
      }
   }

   protected zu<?> a(Ys var1, zu<?> var2) {
      return ((Ab)new Ab().bT("cmm-mod-options-header-main"))
         .d(
            new zu[]{
               new zt()
                  .bT("cmm-mod-options-header")
                  .d(
                     new zu[]{
                        new Ah(var1.getDisplayName() + (!var1.getCurrentCategoryShown().isEmpty() ? " - " + var1.getCurrentCategoryShown() : ""))
                           .bT("cmm-mod-options-header-title"),
                        var2,
                        this.k(var1)
                     }
                  ),
               new Ah(LC.translate(var1.getDescription())).bT("cmm-mod-options-desc"),
               new CX().bT("cmm-mod-options-div")
            }
         );
   }

   protected zu<?> b(Ys var1, zu<?> var2) {
      return ((Ab)new Ab().bT("cmm-mod-options-footer-container"))
         .d(new zu[]{((AO)new AO(LC.b("Reset Mod")).bT("cmm-mod-options-footer-reset-btn")).f(new mA(this, var1)), var2});
   }

   public void rL() {
      this.aj(false);
   }

   public void aj(boolean var1) {
      if (this.FJ.st().isRegistered()) {
         Iterator var2 = this.FJ.st().getChildren().iterator();

         while (var2.hasNext()) {
            zu var3 = (zu)var2.next();
            if (!(var3 instanceof Ah) || var1) {
               var3.rE();
               var2.remove();
            }
         }
      }
   }

   public void a(Yv var1) {
      this.FJ.st().y(new IH("center-igm-filter-tab", var1.getTexture(), var1.getName()).s(new mC(this, var1)).f(new mB(this, var1)));
   }

   protected void a(Ys var1) {
      this.rL();
      this.FJ.aW(LC.b("Go To"));

      for (String var3 : this.GF.keySet()) {
         this.aQ(var3);
      }
   }

   public void aQ(String var1) {
      this.FJ.st().y(new IH("center-igm-filter-tab-to", (String)null, var1).f(new mD(this, var1)));
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fh().bxR();
   }

   public Es<?> rM() {
      return this.FJ;
   }
}
