package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

public class oU extends nc {
   private static oV Jy = oV.ALL;
   protected final Es<?> FJ;
   protected oV Jz = null;
   private List<net.badlion.a.nt> Gg;
   private Set<ayS> Gh;

   public oU() {
      this.FJ = this.rJ();
      this.BI = this.FJ.sk();
      this.BI.B(this::aK);
      this.FJ.a(aHj.MODS);
      this.p(this.FJ);
      this.ah(false);
      this.zy().bg(false);
      this.zy().bf(true);
      this.ak(false);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(new yX(zc.CENTER, 100L));
   }

   @Override
   public void ah(boolean var1) {
      if (var1) {
         this.sl();
      }

      if (this.Gx == null) {
         this.Gx = new zt()
            .bT("lite-cmm-mods-container-anchor")
            .d(new zu[]{this.Gy = new zt().bT("cmm-mods-container-main").y(this.Gy = new zt().bT("cmm-mods-container-main").y(this.rN()))});
      }

      this.rL();

      for (oV var5 : oV.getFilters()) {
         this.a(var5);
      }

      zt var6;
      this.FJ.st().y(var6 = new zt().bT("skyblock-center-igm-filter-tab-btn-editgui-anchor"));
      zu var7 = mx.ai(false);
      if (var7 != null) {
         this.aO(false);
         var6.y(var7);
      }

      var6.d(new zu[]{((AO)new AO(LC.b("Edit GUI")).f(() -> db.getInstance().fI().l(lB.qS()))).bT("skyblock-center-igm-filter-tab-btn-editgui")});
      if (this.FJ.st().isRegistered()) {
         this.FJ.st().Bl();
      }

      this.se();
      this.Gw.y(this.Gx);
      if (var1) {
         this.GA = null;
         this.Gx.k(this);
         this.Gw.Bl();
         nc.Gl = null;
      }

      this.BI.Eg().cf(this.Gp);
      this.Gr = null;
      this.Gs = "";
   }

   @Override
   protected void open() {
      if (db.getInstance().fu().hz().isTrue()) {
         db.getInstance().fI().a(oK.class, false);
      }

      super.open();
      if (nc.Gl != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == nc.Gm) {
         this.d(nc.Gl);
      }
   }

   @Override
   public void d(Yq var1) {
      super.se();
      boolean var2 = !(var1 instanceof ais) || !((ais)var1).getCurrentCategoryShown().isEmpty();
      String var3 = var1.isEnabled() ? LC.b("Enabled") : LC.b("Disabled");
      String var4 = var1.isEnabled() ? "cmm-mod-options-footer-enable-btn" : "cmm-mod-options-footer-disable-btn";
      Ys var5 = (Ys)var1;
      String var6 = var5.isShouldUseSettingsCategorySquares() && var5.getCurrentCategoryShown().isEmpty()
         ? "cmm-mod-category-squares-options-search"
         : "cmm-mod-options-search";
      Ay var7 = null;
      if (!(var5 instanceof ais)) {
         var7 = ((AO)new AO(var3).bT(var4)).f(() -> {
            if (!var1.isForceDisabled() && !var1.isForceEnabled()) {
               var1.setEnabled(!var1.isEnabled());
               this.d(var1);
               this.Gx = null;
            }
         });
      }

      this.a(var1, var7);
      YC var8 = db.getInstance().getModProfileManager();
      boolean var9 = false;
      boolean var10 = false;
      if (!db.getInstance().fu().a(var1)) {
         if (var1 instanceof net.badlion.clientcommon.mods.render.aB || var8.aok().containsKey(var1.getClass())) {
            var9 = true;
         } else if (var8.v((Class<? extends Yq>)var1.getClass()) && !db.getInstance().fu().c(var1)) {
            var10 = true;
         }
      }

      zu var11 = null;
      if (var9 || var10) {
         var11 = ((Ab)new Ab().bT("cmm-new-mod-tag-container")).d(new zu[]{new Ah(var9 ? LC.b("New") : LC.b("Updated")).bT("cmm-new-mod-tag-container-text")});
      }

      this.GB = new zt().bT("cmm-mod-options");
      if (var2) {
         this.GB.y(this.a(var5, var11));
      }

      this.GB.y(this.GC = new zV().bT(var6));
      if (var2) {
         this.GB.y(this.b(var5, var7));
      }

      this.a(var1, Jy::shouldInclude);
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
      return (Es<?>)new oR(true).d(new zu[]{this.Gw = new zt().bT("cmm-mods-container")});
   }

   private List<zV.a> uL() {
      ArrayList var1 = new ArrayList();
      this.Gg = new ArrayList<>();
      this.Gh = new HashSet<>();

      for (Yq var3 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (!(var3 instanceof ais)) {
            this.p(var3);
         }
      }

      Collections.sort(this.Gg);

      for (net.badlion.a.nt var5 : this.Gg) {
         var1.add(new zV.a(var5.getDisplayName(), var5.b(this)));
      }

      return var1;
   }

   protected CY rN() {
      this.Gz = new CY().bT("cmm-mods-container-dragdrop").a((var0, var1, var2x) -> false).b((var0, var1, var2x) -> false).c((var0, var1, var2x) -> false);
      this.Gg = new ArrayList<>();
      this.Gh = new HashSet<>();

      for (Yq var2 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (!(var2 instanceof ais)) {
            this.p(var2);
         }
      }

      Collections.sort(this.Gg);

      for (net.badlion.a.nt var4 : this.Gg) {
         this.Gz.d(new Da(var4.b(this)).g(var4.getDisplayName()));
      }

      return this.Gz;
   }

   @Override
   protected boolean a(Da var1, Da var2) {
      return true;
   }

   protected void p(Yq var1) {
      if (this.Go.contains(var1)) {
         ayS var2 = var1.getSection();
         net.badlion.clientcommon.util.bo var3 = var1.getCategory();
         if (var3 == null) {
            var3 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
         }

         if (var2 != null) {
            if (this.sg().isEmpty()) {
               if (this.Gh.add(var2)) {
                  this.Gg.add(new nv(var2, true));
               }
            } else {
               this.Gg.add(new nu(var1, var3, true, true));
            }
         } else {
            this.Gg.add(new nu(var1, var3, false, true));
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
                                 new AC("lite-cmm-mod-options-header-back", gP.wN).f(() -> this.Jz = oV.NONE),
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
      this.BI.Eg().cf("");
   }

   @Override
   protected zu<?> g(Yq var1) {
      return (zu<?>)((AB)new AB("mod-options").f(() -> {
         nc.Gl = null;
         this.Jz = oV.NONE;
      })).R(8.0F);
   }

   protected zu<?> b(Ys var1, zu<?> var2) {
      zu var3 = ((Ab)new Ab().bT("cmm-mod-options-footer-container")).y(((AO)new AO(LC.b("Reset Mod")).bT("cmm-mod-options-footer-reset-btn")).f(() -> {
         qS var1x = new qS(var1);
         db.getInstance().fI().a(var1x, true);
      }));
      if (var2 != null) {
         var3.y(var2);
      }

      return var3;
   }

   public void rL() {
      if (this.FJ.st().isRegistered()) {
         Iterator var1 = this.FJ.st().getChildren().iterator();

         while (var1.hasNext()) {
            zu var2 = (zu)var1.next();
            if (!(var2 instanceof Ah)) {
               var2.rE();
               var1.remove();
            }
         }
      }
   }

   public void a(oV var1) {
      IH var2;
      this.FJ.st().y(var2 = new IH("center-igm-filter-tab", (String)null, var1.getName()).s(() -> var1 == Jy).f(() -> {
         Jy = var1;
         if (this.GB == null) {
            this.Gy.Bj().Bz().nF();
         }
      }));
      var2.bT("skyblock-center-igm-filter-tab-btn");
   }

   @Override
   protected void a(FZ<?> var1) {
      var1.bT("skyblock-center-igm-container-settingscategory");

      for (zu var3 : var1.getChildren()) {
         if (var3 instanceof Ah) {
            var3.bT("lite-mods-container-mod-text");
         } else if (var3 instanceof Ae) {
            var3.bT("lite-mods-container-mod-icon");
         }
      }
   }

   @Override
   public void sa() {
      this.Jz = null;
   }

   @Override
   public boolean sc() {
      if (this.Jz == Jy) {
         return false;
      } else {
         if (this.Jz == null && nc.Gl != null) {
            boolean var1 = true;
            if (nc.Gl instanceof ais) {
               ais var2 = (ais)nc.Gl;
               if (!var2.isShouldUseSettingsCategorySquares() || var2.getCurrentCategoryShown().isEmpty()) {
                  var1 = false;
               }
            }

            if (var1) {
               this.Jz = Jy;
               this.d(nc.Gl);
               return false;
            }
         }

         this.Jz = Jy;
         Yq var4 = this.GA;
         if (var4 instanceof ais) {
            ais var5 = (ais)var4;
            if (var5.isShouldUseSettingsCategorySquares() && !var5.getCurrentCategoryShown().isEmpty()) {
               var5.setCurrentCategoryShown("");
            }
         }

         if (Jy == oV.ALL) {
            for (zu var9 : this.Gy.getChildren()) {
               var9.rE();
            }

            this.Gy.getChildren().clear();
            this.uM();
            this.sd();
            this.GC.d(new zu[]{new CX().bT("skyblock-all-mods-divider")});

            for (zV.a var10 : this.uL()) {
               this.GC.a(var10);
               var10.BP().bT("skyblock-all-mods-container-mod");
            }

            this.GC.Bl();
            return false;
         } else if (Jy == oV.DEFAULT) {
            this.ah(true);
            this.sd();
            return true;
         } else {
            for (zu var3 : this.Gy.getChildren()) {
               var3.rE();
            }

            this.Gy.getChildren().clear();
            this.uM();
            return false;
         }
      }
   }

   private void uM() {
      this.Go.clear();
      this.d((Yq)db.getInstance().getActiveModProfile().getSkyblockAddons());
   }

   @Override
   protected boolean d(Yq var1, String var2) {
      if (!var1.isShowInModslist()) {
         return false;
      } else {
         if (!var2.isEmpty()) {
            boolean var3 = false;
            ArrayList var4 = new ArrayList<>(var1.getNames());
            if (db.eX()) {
               ayS var5 = var1.getSection();
               if (var5 != null) {
                  var4.add(var5.getName());
               }
            }

            for (String var6 : var4) {
               var6 = var6.toLowerCase(Locale.ROOT).replaceAll(" ", "");
               if (var6.contains(var2)) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               return false;
            }
         }

         return Jy == oV.DEFAULT || Jy == oV.ALL;
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fh().bxR();
      db.getInstance().fI().o(oK.class);
   }
}
