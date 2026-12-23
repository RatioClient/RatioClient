package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class np extends mx {
   public static ayS Ge = null;
   public static Yv Gf = Yv.ALL;
   private final net.badlion.a.gz DP = new net.badlion.a.gz();
   private List<net.badlion.a.nt> Gg;
   private Set<ayS> Gh;
   private boolean Gi = false;
   private zt GX = null;

   public np() {
      this.zy().bg(false);
      this.zy().bf(true);
      this.ak(false);
      this.aT(true);
   }

   @Override
   protected void open() {
      if (db.getInstance().fu().hz().isTrue() && asw.isOnSkyblock()) {
         db.getInstance().fI().a(oK.class, false);
      }

      super.open();
      if (Ge != null && db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo() == nc.Gm) {
         this.a(Ge);
      }
   }

   @Override
   public void ah(boolean var1) {
      if (this.Gx == null) {
         this.Gx = new zt().bT("lite-cmm-mods-container-anchor").d(new zu[]{this.Gy = new zt().bT("blc4-cmm-mods-container-main").y(this.rK())});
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

      this.BI.Eg().cb(true);
   }

   @Override
   protected Es<?> rJ() {
      return (Es<?>)new nh(false, true).d(new zu[]{this.Gw = new zt().bT("cmm-mods-container")});
   }

   @Override
   public void sa() {
      zu var1 = this.Gy.getChildren().get(0);

      for (zu var4 : var1.getChildren()) {
         var4.an(true);
      }

      var1.Bi();
      this.b(var1);
      var1.Bl();
   }

   @Override
   protected zu<?> rK() {
      zu var1 = new Ab().bT("cmm-mods-container-dragdrop");
      if (db.getInstance().getActiveModProfile().getBetterframesConfig().getCompactModSquares().booleanValue()) {
         var1.bT("cmm-compact-mods-container-dragdrop");
      }

      this.b(var1);
      return var1;
   }

   private void b(zu<?> var1) {
      this.Gg = new ArrayList<>();
      this.Gh = new HashSet<>();

      for (net.badlion.clientcommon.util.bo var3 : db.getInstance().getActiveModProfile().getModCategories().bCi()) {
         this.a(var3);
      }

      Collections.sort(this.Gg);

      for (net.badlion.a.nt var5 : this.Gg) {
         var1.y(var5.b(this));
      }
   }

   @Override
   protected void a(net.badlion.clientcommon.util.bo var1) {
      for (Yq var3 : var1.bCp()) {
         if (this.Go.contains(var3) && (Gf == Yv.ALL || var3.getModFilters().contains(Gf))) {
            ayS var4 = var3.getSection();
            net.badlion.clientcommon.util.bo var5 = var3.getCategory();
            if (var5 == null) {
               var5 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();
            }

            if (var4 != null) {
               if (this.sg().isEmpty()) {
                  if (this.Gh.add(var4)) {
                     this.Gg.add(new nk(var4));
                  }
               } else {
                  this.Gg.add(new nj(var3, var5, true));
               }
            } else {
               this.Gg.add(new nj(var3, var5, false));
            }
         }
      }
   }

   @Override
   protected FW a(Yq var1, net.badlion.clientcommon.util.bo var2) {
      return new nl(this, var1, var2);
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
         ((nh)this.FJ).ss();
      }
   }

   @Override
   public void aQ(String var1) {
      if (this.GX == null) {
         this.GX = new zt()
            .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
            .K(1.0F)
            .Z(12.0F)
            .L(false)
            .K(false)
            .b(new Kg());
         this.FJ.st().y(this.GX);
      }

      this.GX.y(new AO("lite-center-igm-filter-button-to", var1).f(() -> {
         Yq var2 = this.GA;
         boolean var3 = var2 != null;
         if (var3) {
            Ys var4 = (Ys)var2;
            if (var4.isShouldUseSettingsCategorySquares()) {
               var4.setCurrentCategoryShown(var1);
               this.d(var2);
               return;
            }
         }

         this.aT(var1);
      }));
      this.GX.Bb();
   }

   @Override
   public void d(Yq var1) {
      if (var1 != null && var1.hasModOptions()) {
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
                                 new Ah(var1.getName()).bT("cmm-mod-options-header-title"),
                                 new Ah(" | " + LC.translate(var1.getDescription())).bT("cmm-mod-options-desc")
                              }
                           )
                     }
                  ),
               this.GC = new zV().bT("cmm-mod-category-squares-options-search")
            }
         );
      ArrayList var2 = new ArrayList();
      net.badlion.clientcommon.util.bo var3 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();

      for (Yq var5 : var1.bnc()) {
         var2.add(new nj(var5, var3));
      }

      Collections.sort(var2);

      for (nj var8 : var2) {
         nl var6 = new nl(true, this, var8.sy(), var8.getCategory());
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
      return new AC("lite-mod-options-info-mod-help", gP.vD).f(() -> db.minecraft.dI(var1.getWikiUrl()));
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
                        new AC("lite-cmm-mod-options-header-back", gP.wN).f(() -> {
                           At.a var2x = var1.getCustomBackButtonCallback();
                           if (var2x != null) {
                              var2x.onClick();
                           } else if (var1.isShouldUseSettingsCategorySquares() && !var1.getCurrentCategoryShown().isEmpty()) {
                              var1.setCurrentCategoryShown("");
                              this.d(var1);
                           } else {
                              ayS var3 = var1.getSection();
                              if (var1.getSection() != null) {
                                 nc.Gl = null;
                                 this.a(var3);
                              } else {
                                 this.ah(true);
                              }
                           }
                        }),
                        new Ah(var1.getDisplayName() + (!var1.getCurrentCategoryShown().isEmpty() ? " - " + var1.getCurrentCategoryShown() : ""))
                           .bT("cmm-mod-options-header-title"),
                        var2,
                        (zu)((Ah)new Ah("| " + LC.translate(var1.getDescription())).bT("cmm-mod-options-desc")).oc(),
                        this.k(var1)
                     }
                  )
            }
         );
   }

   @Override
   protected zu<?> b(Ys var1, zu<?> var2) {
      return ((Ab)new Ab().bT("lite-cmm-mod-options-footer-container"))
         .d(new zu[]{((AO)new AO(LC.b("Reset Mod")).bT("cmm-mod-options-footer-reset-btn")).f(() -> {
            if (var1.isShouldUseSettingsCategorySquares() && !var1.getCurrentCategoryShown().isEmpty()) {
            }

            qS var1x = new qS(var1);
            db.getInstance().fI().a(var1x, true);
         }), var2});
   }

   private void rW() {
      if (!this.Gi) {
         this.rL();
         ((nh)this.FJ).sr();
         ((nh)this.FJ).ss();
         if (this.FJ.st().isRegistered()) {
            this.FJ.st().Bl();
         }
      }

      this.Gi = true;
   }

   @Override
   public void rL() {
      super.aj(true);
      this.Gi = false;
      if (this.GX != null) {
         this.GX.getChildren().forEach(zu::rE);
         this.GX.Bi();
         this.GX = null;
      }
   }

   @Override
   public void sd() {
      List var1 = db.getInstance().getWrapper().getActiveModProfile().getAllMods();
      this.Go.clear();
      String var2 = this.sg();

      for (Yq var4 : var1) {
         if (this.d(var4, var2)) {
            this.Go.add(var4);
         }
      }
   }
}
