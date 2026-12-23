package net.badlion.a;
import mc.*;

import java.util.ArrayList;

public class mE extends nc {
   private final Ew<?> FO;
   private final boolean FP = db.getInstance().fu().hl() == nd.SLIDEOUT_SQUARE;

   public mE() {
      this.FO = this.rO();
      this.BI = this.FO.sk();
      this.BI.B(this::aK);
      this.FO.a(aHj.MODS);
      this.zy().v(this.FO);
      this.p(this.FO);
      this.ah(false);
      this.a(new yX(zc.RIGHT, 100L));
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void ah(boolean var1) {
      if (this.Gx == null) {
         this.Gx = new zt().bT("smm-mods-container-anchor").d(new zu[]{this.Gy = new zt().bT("smm-mods-container-main").y(this.rN())});
      }

      super.ah(var1);
      if (var1) {
         this.FO.a(LC.b("Filter"), Yv.ALL, Yv.values(), var1x -> {
            this.Gu = var1x;
            if (this.GB == null) {
               this.Gy.Bj().Bz().nF();
            } else {
               this.ah(true);
            }
         }, Yv::getName);
      }
   }

   @Override
   public void d(Yq var1) {
      super.se();
      String var2 = var1.isEnabled() ? LC.b("Enabled") : LC.b("Disabled");
      String var3 = var1.isEnabled() ? "smm-mod-options-footer-enable-btn" : "smm-mod-options-footer-disable-btn";
      Ys var4 = (Ys)var1;
      String var5 = var4.isShouldUseSettingsCategorySquares() && var4.getCurrentCategoryShown().isEmpty()
         ? "smm-mods-container-main"
         : "smm-mod-options-search";
      Ay var6 = ((AO)new AO(var2).bT(var3)).f(() -> {
         if (!var1.isForceDisabled() && !var1.isForceEnabled()) {
            var1.setEnabled(!var1.isEnabled());
            this.d(var1);
            this.Gx = null;
         }
      });
      this.a(var1, var6);
      YC var7 = db.getInstance().getWrapper().getModProfileManager();
      boolean var8 = false;
      boolean var9 = false;
      if (!db.getInstance().fu().a(var1)) {
         if (var1 instanceof net.badlion.clientcommon.mods.render.aB || var7.aok().containsKey(var1.getClass())) {
            var8 = true;
         } else if (var7.v((Class<? extends Yq>)var1.getClass()) && !db.getInstance().fu().c(var1)) {
            var9 = true;
         }
      }

      this.GB = new zt()
         .bT("smm-mod-options")
         .d(
            new zu[]{
               new zt()
                  .bT("smm-mod-options-header")
                  .d(
                     new zu[]{
                        new Ah(var1.getDisplayName()).bT("smm-mod-options-header-title"),
                        !var8 && !var9
                           ? null
                           : ((Ab)new Ab().bT("smm-new-mod-tag-container"))
                              .d(new zu[]{new Ah(var8 ? LC.b("New") : LC.b("Updated")).bT("smm-new-mod-tag-container-text")}),
                        this.f(var1, "sidebar")
                     }
                  ),
               new Ah(LC.translate(var1.getDescription())).bT("smm-mod-options-desc"),
               new CX().bT("smm-mod-options-div"),
               this.GC = new zV().bT(var5),
               ((Ab)new Ab().bT("smm-mod-options-footer-container"))
                  .d(new zu[]{((AO)new AO(LC.b("Reset Mod")).bT("smm-mod-options-footer-reset-btn")).f(() -> {
                     qS var1x = new qS(var1);
                     db.getInstance().fI().a(var1x, true);
                  }), var6})
            }
         );
      this.l(var1);
      ArrayList var10 = new ArrayList<>(this.GF.keySet());
      if (var10.size() == 0) {
         var10.add(LC.cW("All"));
      }

      String[] var11 = new String[var10.size()];
      var10.toArray(var11);
      String var12 = var4.getCurrentCategoryShown().isEmpty() ? LC.b("Overview") : var4.getCurrentCategoryShown();
      this.FO.a(LC.b("Category"), var12, var11, var1x -> {
         Yq var2x = this.GA;
         boolean var3x = var2x != null;
         if (var3x) {
            Ys var4x = (Ys)var2x;
            if (var4x.isShouldUseSettingsCategorySquares()) {
               var4x.setCurrentCategoryShown(var1x);
               this.d(var2x);
               return;
            }
         }

         this.aT(var1x);
      }, var0 -> var0);
      if (this.Gx != null) {
         this.Gx.rE();
         this.Gw.getChildren().remove(this.Gx);
      }

      this.Gw.y(this.GB);
      this.GB.k(this);
      this.Gw.Bl();
      super.d(var1);
   }

   protected CY rN() {
      this.Gz = new CY().bT("smm-mods-container-dragdrop-row").b((var1, var2x, var3) -> this.a(var1, var2x)).c((var1, var2x, var3) -> {
         boolean var4 = this.b(var1, var2x);
         if (var4) {
            this.sa();
         }

         return var4;
      });

      for (net.badlion.clientcommon.util.bo var2 : db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCi()) {
         this.a(var2);
      }

      return this.Gz;
   }

   protected void a(net.badlion.clientcommon.util.bo var1) {
      this.Gz.d(new Da(new FA(this, var1)));
      if (var1.isOpen()) {
         for (Yq var3 : var1.bCp()) {
            if (this.Go.contains(var3)) {
               if (this.FP) {
                  this.Gz.d(new Da(new FW(this, var3, var1, "smm")).g(var3.getClass()));
               } else {
                  this.Gz.d(new Da(new FU(this, var3, var1, "smm-row")).g(var3.getClass()));
               }
            }
         }
      }
   }

   protected Ew<?> rO() {
      boolean var1 = !db.getInstance().fr().is1_8AndUp();
      Yv[] var2 = new Yv[Yv.values().length - (var1 ? 1 : 0)];
      int var3 = 0;

      for (Yv var7 : Yv.values()) {
         if (var7 != Yv.HYPIXEL || !var1) {
            var2[var3] = var7;
            var3++;
         }
      }

      return new Ew<Ew<?>>(LC.b("Filter"), Yv.ALL, var2, var1x -> {
         this.Gu = var1x;
         if (this.GB == null) {
            this.Gy.Bj().Bz().nF();
         }
      }, Yv::getName).d(new zu[]{this.Gw = new zt().bT("smm-mods-container")});
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fh().bxR();
   }
}
