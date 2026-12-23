package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class nb extends mE {
   private static ayS Ge = null;
   private List<net.badlion.a.nt> Gg;
   private Set<ayS> Gh;

   public nb() {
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
      super.ah(var1);
      if (var1) {
         nc.Gl = null;
         Ge = null;
      }

      this.BI.Eg().cb(true);
   }

   @Override
   protected CY rN() {
      this.Gz = new CY().bT("smm-mods-container-dragdrop-row").a((var0, var1, var2x) -> false).b((var0, var1, var2x) -> false).c((var0, var1, var2x) -> false);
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
         if (this.Go.contains(var3) && (mW.Gf == Yv.ALL || var3.getModFilters().contains(mW.Gf))) {
            ayS var4 = var3.getSection();
            if (var4 != null) {
               if (this.sg().isEmpty()) {
                  if (this.Gh.add(var4)) {
                     this.Gg.add(new nx(var4));
                  }
               } else {
                  this.Gg.add(new nw(var3, var1, true));
               }
            } else {
               this.Gg.add(new nw(var3, var1));
            }
         }
      }
   }

   public void a(ayS var1) {
      super.se();
      this.GB = new zt()
         .bT("smm-mod-options")
         .d(
            new zu[]{
               new zt()
                  .bT("smm-mod-options-header")
                  .d(
                     new zu[]{
                        new Ah(var1.getName()).bT("smm-mod-options-header-title"),
                        new zt().bT("sidebar-mod-options-info-container").d(new zu[]{new AB("mod-options").f(() -> this.ah(true))})
                     }
                  ),
               new Ah(LC.translate(var1.getDescription())).bT("smm-mod-options-desc"),
               new CX().bT("smm-mod-options-div"),
               this.GC = new zV().bT("smm-mods-container-main")
            }
         );
      ArrayList var2 = new ArrayList();
      net.badlion.clientcommon.util.bo var3 = db.getInstance().getWrapper().getActiveModProfile().getModCategories().bCj();

      for (Yq var5 : var1.bnc()) {
         var2.add(new nw(var5, var3));
      }

      Collections.sort(var2);

      for (nw var8 : var2) {
         Fu var6 = new Fu(true, this, var8.sy(), var8.getCategory(), "side-lite", false);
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
      Ge = var1;
      nc.Gm = db.getInstance().getWrapper().getActiveModProfile().getModProfileInfo();
   }

   @Override
   public void d(Yq var1) {
      super.d(var1);
      Ge = null;
   }

   @Override
   protected zu<?> g(Yq var1) {
      return (zu<?>)((AB)new AB("mod-options").f(() -> {
         Ys var2 = (Ys)var1;
         if (var2.isShouldUseSettingsCategorySquares()) {
            if (var2.getCurrentCategoryShown().isEmpty()) {
               this.ah(true);
            } else {
               var2.setCurrentCategoryShown("");
               this.d(var1);
            }
         } else if (var1.getSection() != null) {
            nc.Gl = null;
            this.a(var1.getSection());
         } else {
            this.ah(true);
         }
      })).R(8.0F);
   }

   @Override
   protected Ew<?> rO() {
      Yv[] var1 = new Yv[Yv.values().length];
      int var2 = 0;

      for (Yv var6 : Yv.values()) {
         var1[var2] = var6;
         var2++;
      }

      return (Ew<?>)new EB(LC.b("Filter"), Yv.ALL, var1, var1x -> {
         this.Gu = var1x;
         if (this.GB == null) {
            this.Gy.Bj().Bz().nF();
         }
      }, Yv::getName).d(new zu[]{this.Gw = new zt().bT("smm-mods-container")});
   }
}
