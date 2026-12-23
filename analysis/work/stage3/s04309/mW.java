package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class mW extends mx {
   public static ayS Ge = null;
   public static Yv Gf = Yv.ALL;
   private final net.badlion.a.gz DP = new net.badlion.a.gz();
   private List<net.badlion.a.nt> Gg;
   private Set<ayS> Gh;
   private boolean Gi = false;

   public mW() {
      this.zy().bg(false);
      this.zy().bf(true);
      this.ak(false);
      this.aT(true);
   }

   @Override
   protected void open() {
      super.open();
      if (Ge != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == nc.Gm) {
         this.a(Ge);
      }
   }

   @Override
   public void ah(boolean var1) {
      if (this.Gx == null) {
         this.Gx = new zt()
            .bT("lite-cmm-mods-container-anchor")
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("lite-cmm-mods-header-main"))
                     .d(
                        new zu[]{
                           new Ah(LC.b("Available Mods")).bT("lite-cmm-mod-options-header-title"),
                           new Dg<>(Gf, Yv.values(), var1x -> {
                              Gf = var1x;

                              for (zu var3 : this.Gy.getChildren()) {
                                 var3.rE();
                              }

                              this.Gy.Bi();
                              this.Gy.y(this.rN());
                              this.Gy.Bl();
                           }, Yv::getName, true).bT("lite-cmm-mods-header-dropdown"),
                           new AO("lite-cmm-mods-header", LC.b("Add Mods")).f(() -> db.getInstance().fI().l(mR.class))
                        }
                     ),
                  this.Gy = new zt().bT("cmm-mods-container-main").y(this.rN())
               }
            );
      }

      this.rW();
      this.se();
      this.GA = null;
      this.Gw.y(this.Gx);
      if (var1) {
         this.Gx.k(this);
         this.Gw.Bl();
      }

      this.BI.Eg().cf(this.Gp);
      this.Gr = null;
      this.Gs = "";
      if (var1) {
         nc.Gl = null;
         Ge = null;
      }
   }

   @Override
   protected boolean a(Da var1, Da var2) {
      return true;
   }

   @Override
   protected Es<?> rJ() {
      return (Es<?>)new EA().d(new zu[]{this.Gw = new zt().bT("cmm-mods-container")});
   }

   protected CY rN() {
      this.Gz = new CY().bT("cmm-mods-container-dragdrop").a((var0, var1, var2x) -> false).b((var0, var1, var2x) -> false).c((var0, var1, var2x) -> false);
      this.Gg = new ArrayList<>();
      this.Gh = new HashSet<>();

      for (net.badlion.clientcommon.util.bo var2 : db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCi()) {
         this.a(var2);
      }

      Collections.sort(this.Gg);

      for (net.badlion.a.nt var4 : this.Gg) {
         this.Gz.d(new Da(var4.b(this)).g(var4.getDisplayName()));
      }

      return this.Gz;
   }

   @Override
   protected void a(net.badlion.clientcommon.util.bo var1) {
      for (Yq var3 : var1.bCp()) {
         if (this.Go.contains(var3) && (Gf == Yv.ALL || var3.getModFilters().contains(Gf))) {
            ayS var4 = var3.getSection();
            if (var4 != null && var4.bne()) {
               if (this.sg().isEmpty()) {
                  if (this.Gh.add(var4)) {
                     this.Gg.add(new nv(var4));
                  }
               } else {
                  this.Gg.add(new nu(var3, var1, true));
               }
            } else if (var3.isModAdded()) {
               this.Gg.add(new nu(var3, var1));
            }
         }
      }
   }

   @Override
   protected FW a(Yq var1, net.badlion.clientcommon.util.bo var2) {
      return new Fu(this, var1, var2, "lite");
   }

   @Override
   protected void qr() {
      super.qr();
      this.DP.render();
   }

   @Override
   public boolean e(int var1, int var2, boolean var3) {
      boolean var4 = super.e(var1, var2, var3);
      this.DP.c(var1, var2, var4 || this.H(var1, var2));
      return var4;
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4 && !this.H(var1, var2)) {
         this.DP.z(var1, var2);
      }

      return var4;
   }

   @Override
   public gG.a B(int var1, int var2) {
      gG.a var3 = super.B(var1, var2);
      if (var3 == null) {
         var3 = this.DP.B(var1, var2);
      }

      return var3;
   }

   @Override
   protected void a(Ys var1) {
      if (var1.isShouldUseSettingsCategorySquares()) {
         this.rW();
      } else {
         super.a(var1);
         ((EA)this.FJ).ss();
      }
   }

   @Override
   public void aQ(String var1) {
      this.FJ.st().y(new AO("lite-center-igm-filter-button-to", var1).f(new mX(this, var1)));
   }

   @Override
   public void d(Yq var1) {
      if (var1.hasModOptions()) {
         super.d(var1);
         Ge = null;
      }
   }

   public void a(ayS var1) {
      super.se();
      this.GB = new zt()
         .bT("cmm-mod-options")
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main"))
                  .d(
                     new zu[]{
                        new zt()
                           .bT("lite-cmm-mod-options-header")
                           .d(
                              new zu[]{
                                 new AC("lite-cmm-mod-options-header-back", gP.wN).f(() -> this.ah(true)),
                                 new Ah(var1.getName()).bT("cmm-mod-options-header-title")
                              }
                           ),
                        new Ah(LC.translate(var1.getDescription())).bT("cmm-mod-options-desc"),
                        new CX().bT("cmm-mod-options-div")
                     }
                  ),
               this.GC = new zV().bT("cmm-mod-category-squares-options-search")
            }
         );
      ArrayList var2 = new ArrayList();
      net.badlion.clientcommon.util.bo var3 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();

      for (Yq var5 : var1.bnc()) {
         var2.add(new nu(var5, var3));
      }

      Collections.sort(var2);

      for (nu var8 : var2) {
         Fu var6 = new Fu(true, this, var8.sy(), var8.getCategory(), "lite", false);
         this.GC.a(new zV.a(var8.getDisplayName(), var6));
      }

      if (this.Gx != null) {
         this.Gx.rE();
         this.Gw.getChildren().remove(this.Gx);
      }

      this.Gw.y(this.GB);
      this.GB.k(this);
      this.Gw.Bl();
      this.rW();
      this.BI.Eg().cf("");
      Ge = var1;
      nc.Gm = db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
   }

   @Override
   protected zu<?> g(Yq var1) {
      return null;
   }

   @Override
   protected zu<?> h(Yq var1) {
      return new AC("lite-mod-options-info-mod-help", gP.vD).f(new mY(this, var1));
   }

   @Override
   protected zu<?> a(Ys var1, zu<?> var2) {
      return ((Ab)((Ab)new Ab().bT("cmm-mod-options-header-main")).bT("lite-cmm-mod-options-header-main"))
         .d(
            new zu[]{
               new zt()
                  .bT("lite-cmm-mod-options-header")
                  .d(
                     new zu[]{
                        new AC("lite-cmm-mod-options-header-back", gP.wN).f(new mZ(this, var1)),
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

   @Override
   protected zu<?> b(Ys var1, zu<?> var2) {
      return ((Ab)new Ab().bT("lite-cmm-mod-options-footer-container"))
         .d(new zu[]{((AO)new AO(LC.b("Reset Mod")).bT("cmm-mod-options-footer-reset-btn")).f(new na(this, var1)), var2});
   }

   private void rW() {
      if (!this.Gi) {
         this.rL();
         ((EA)this.FJ).DJ();
         ((EA)this.FJ).ss();
         if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
         }
      }

      this.Gi = true;
   }

   @Override
   public void rL() {
      super.rL();
      this.Gi = false;
   }
}
