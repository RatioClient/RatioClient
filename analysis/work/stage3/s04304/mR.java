package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class mR extends yM {
   private final net.badlion.a.gz DP = new net.badlion.a.gz();
   private final EA<?> Ga;
   private final zV Gb;
   private Yv Gc = Yv.ALL;

   public mR() {
      LinkedHashSet var1 = new LinkedHashSet();
      var1.add(Yv.ALL);

      for (Yq var4 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (!var4.isModAdded() && var4.isShowInModslist()) {
            var1.addAll(var4.getModFilters());
         }
      }

      Yv[] var2 = var1.toArray(new Yv[0]);
      this.Ga = new EA<EA<?>>()
         .y(
            new zt()
               .bT("lite-addmod-anchor")
               .d(
                  new zu[]{
                     ((Ab)new Ab().bT("lite-addmod-sub"))
                        .d(
                           new zu[]{
                              ((AC)new AC(gP.wN).bT("lite-addmod-back")).f(new mS(this)),
                              new Ah(LC.b("Add Extra Mods")).bT("lite-addmod-subtitle"),
                              new AE(gP.vA, var2, new mT(this), new mU(this)).bG(true).bT("lite-addmod-filter")
                           }
                        ),
                     this.Gb = new zV().bT("lite-addmod-content")
                  }
               )
         );
      this.rU();
      this.rV();
      this.aT(true);
      this.aM(true);
      this.zy().bf(true);
      this.p(this.Ga);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void rU() {
      this.Ga.a(aHj.MODS);
      this.Ga.DJ();
      this.Ga.ss();
      this.Ga.sk().B(new mV(this));
   }

   private void rV() {
      HashSet var1 = new HashSet();
      ArrayList var2 = new ArrayList();

      for (Yq var4 : db.getInstance().getWrapper().getActiveModProfile().getAllMods()) {
         if (var4.isShowInModslist()) {
            ayS var5 = var4.getSection();
            if (var5 != null) {
               if (!var5.bne() && var1.add(var5)) {
                  var2.add(new nv(var5));
               }
            } else if (!var4.isModAdded()) {
               var2.add(new nu(var4, null));
            }
         }
      }

      Collections.sort(var2);

      for (net.badlion.a.nt var9 : var2) {
         if (this.Gc == Yv.ALL || var9.sx().contains(this.Gc)) {
            StringBuilder var10 = new StringBuilder(var9.getDisplayName() + zV.Xn + var9.getDescription());

            for (Yv var7 : var9.sx()) {
               var10.append(zV.Xn).append(var7.getName());
            }

            this.Gb.a(new zV.a(var10.toString(), var9.b(this)));
         }
      }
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

   public void refresh() {
      for (zu var2 : this.Gb.getChildren()) {
         var2.rE();
      }

      this.Gb.vp();
      this.rV();

      for (zu var4 : this.Gb.getChildren()) {
         var4.k(this);
      }

      this.Gb.aK(this.Ga.sk().Eg().DU());
   }
}
