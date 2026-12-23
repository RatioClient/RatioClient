package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public class wD extends wz {
   protected final net.badlion.a.gz DP = new net.badlion.a.gz();
   private Ab<?> Rr;
   private Ah<?> Rs;
   private AC<?> Rt;
   private boolean Ru;

   public wD() {
      this.zy().bg(false);
      this.zy().bf(true);
      this.Ru = db.minecraft.kA() != null;
      if (this.Ru) {
         this.aT(true);
      }
   }

   @Override
   protected wF sO() {
      return wF.NONE;
   }

   @Override
   public List<zV.a> c(wF var1) {
      return var1.equals(wF.NONE) ? this.xF() : super.c(var1);
   }

   protected Es<?> sM() {
      boolean var1 = db.minecraft.kA() != null;
      return new EA(!var1);
   }

   @Override
   protected Es<?> sN() {
      boolean var1 = db.minecraft.kA() != null;
      String var2 = "center-blcs-menu-container";
      Es var3 = this.sM();
      if (!var1 && var3.st() != null) {
         var3.x(var3.st());
      }

      if (!var1 || var3.st() == null) {
         var2 = "center-blcs-menu-container-out-game";
      }

      this.Rt = new AC<AC<?>>("lite-cmm-mod-options-header-back", gP.wN).f(() -> {
         this.BI.Eg().cf("");
         this.b(wF.NONE, null);
      });
      return (Es<?>)var3.d(
         new zu[]{
            new zt()
               .bT(var2)
               .d(
                  new zu[]{
                     this.Rr = new Ab<Ab<Ab<?>>>()
                        .bT("lite-settings-center-blcs-menu-container-header")
                        .y(this.Rs = new Ah<Ah<?>>(LC.b(this.Rk.getName())).bT("lite-cmm-mod-options-header-title")),
                     this.Ew = new zV().bT("lite-settings-center-blcs-menu-container-search").n(this.c(this.Rk))
                  }
               )
         }
      );
   }

   private void xE() {
      this.g(this.Rk.getName(), this.Rk != wF.NONE);
   }

   private void g(String var1, boolean var2) {
      if (this.Rr != null) {
         this.Rr.rE();
         this.Rr.Bi();
         if (var2) {
            this.Rr.y(this.Rt);
         }

         this.Rr.y(this.Rs);
         this.Rs.ca(var1);
         this.Rr.k(this);
         this.Rr.bm(true);
      }
   }

   @Override
   protected void b(wF var1, List<zV.a> var2) {
      super.b(var1, var2);
      this.g(this.Rk.getName(), this.Rk != wF.NONE);
   }

   @Override
   protected void sP() {
      if (db.minecraft.kA() != null) {
         if (this.FJ instanceof EA) {
            ((EA)this.FJ).DJ();
            ((EA)this.FJ).ss();
         }
      }
   }

   @Override
   protected zV.a a(String var1, String var2, String var3, MutableBoolean var4, net.badlion.clientcommon.util.cx<MutableBoolean> var5) {
      zu var6 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Aw(var4, var5).bT("lite-blcs-menu-mod-option-toggle"), new Ah(LC.b(var2)).bT("lite-blcs-menu-mod-option-label")});
      if (var4 instanceof net.badlion.clientcommon.util.az
         && ((net.badlion.clientcommon.util.az)var4).bBu()
         && ((net.badlion.clientcommon.util.az)var4).getForceReason() != null) {
         this.a(var6, ((net.badlion.clientcommon.util.az)var4).getForceReason());
      } else if (var3 != null) {
         this.a(var6, var3);
      }

      return new zV.a(var2, var6, var1).bY("");
   }

   @Override
   protected zV.a a(
      String var1,
      String var2,
      String var3,
      MutableBoolean var4,
      net.badlion.clientcommon.util.cx<MutableBoolean> var5,
      net.badlion.clientcommon.util.co<List<String>> var6
   ) {
      zu var7 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Aw(var4, var5).bT("lite-blcs-menu-mod-option-toggle"), new Ah(LC.b(var2)).bT("lite-blcs-menu-mod-option-label")});
      boolean var8 = false;
      if (var4 instanceof net.badlion.clientcommon.util.az
         && ((net.badlion.clientcommon.util.az)var4).bBu()
         && ((net.badlion.clientcommon.util.az)var4).getForceReason() != null) {
         this.a(var7, ((net.badlion.clientcommon.util.az)var4).getForceReason());
         var8 = true;
      } else if (var3 != null) {
         this.a(var7, var3);
      }

      if (!var8) {
         List var9 = (List)var6.get();
         if (var9 != null && !var9.isEmpty()) {
            StringBuilder var10 = new StringBuilder();
            var10.append(LC.b("Conflicts"));
            var10.append(":\n");

            for (String var12 : var9) {
               var10.append(var12);
               var10.append("\n");
            }

            var7.y(
               new Er(this.ED, gP.uT.nz(), var10.toString(), new aCN(net.badlion.clientcommon.util.W.E(1.0F, 0.8627F, 0.3765F, 0.1412F)))
                  .bT("mod-option-error-icon")
            );
         }
      }

      return new zV.a(var2, var7, var1).bY("");
   }

   @Override
   protected zV.a a(String var1, String var2, DecimalFormat var3, float var4, float var5, float var6, MutableDouble var7, Iq.a var8) {
      return this.a(var1, var2, null, var3, var4, var5, var6, var7, var8);
   }

   @Override
   protected zV.a a(String var1, String var2, String var3, DecimalFormat var4, float var5, float var6, float var7, MutableDouble var8, Iq.a var9) {
      zu var10 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Ah(var2).bT("lite-blcs-menu-mod-option-label"), new Ir((Iq.a)((var2x, var3x) -> {
            var8.setValue(var3x);
            if (var9 != null) {
               var9.slide(var2x, var3x);
            }
         })).D(var5, var6).aQ(var8.floatValue()).aR(var7).bT("lite-blcs-menu-mod-option-slider")});
      if (var3 != null) {
         this.a(var10, var3);
      }

      return new zV.a(var2, var10, var1).bY("");
   }

   @Override
   protected <T> zV.a a(String var1, String var2, String var3, T var4, T[] var5, net.badlion.clientcommon.util.cx<T> var6, Function<T, String> var7) {
      if (var5.length <= 5) {
         return this.b(var1, var2, var3, var4, var5, var6, var7);
      } else {
         zu var8 = new zt()
            .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
            .d(new zu[]{new Ah(var2).bT("lite-blcs-menu-mod-option-label"), new Dg<>(var4, var5, var6, var7).bT("lite-blcs-menu-mod-option-dropdown")});
         if (var3 != null) {
            this.a(var8, var3);
         }

         return new zV.a(var2, var8, var1);
      }
   }

   @Override
   protected zV.a a(String var1, String var2, String var3, gm var4) {
      zu var5 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(
            new zu[]{
               new Ah(var3).bT("lite-blcs-menu-mod-option-label"),
               new AC(this.ED + "-mod-option-reset", gP.vL)
                  .f(
                     () -> {
                        qk var3x = new qk(
                           LC.b("Reset keybind"),
                           LC.b("Are you sure you want to reset the keybind for \"{0}.\"", var3),
                           LC.b("Confirm"),
                           LC.b("Cancel"),
                           qk.a.CONFIRM,
                           new wE(this, var4)
                        );
                        db.getInstance().fI().a(var3x, true);
                     }
                  ),
               new Fe(var4, var2).c(new String[]{"mod-option-keybind", this.ED + "-mod-option-keybind"})
            }
         );
      return new zV.a(var3, var5, var1);
   }

   @Override
   protected zV.a a(String var1, String var2, String var3, At.a var4) {
      zu var5 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Ah(LC.b(var2)).bT("lite-blcs-menu-mod-option-label"), new AO(this.ED + "-mod-option", var3).f(var4)});
      return new zV.a(var2, var5, var1).bY("");
   }

   @Override
   protected void a(zu<?> var1, String var2) {
      for (zu var4 : var1.getChildren()) {
         if (var4 instanceof Ah) {
            var4.y(new II(var2, "mod-options").a(IJ.a.MOUSE_BOTTOM));
         }
      }
   }

   @Override
   protected void bw(String var1) {
      super.bw(var1);
      this.g(LC.b("Searching..."), true);
   }

   @Override
   protected void xv() {
      super.xv();
      this.xE();
   }

   @Override
   protected void qr() {
      super.qr();
      if (this.Ru) {
         this.DP.render();
      }
   }

   @Override
   public boolean e(int var1, int var2, boolean var3) {
      boolean var4 = super.e(var1, var2, var3);
      if (this.Ru) {
         this.DP.c(var1, var2, var4 || this.H(var1, var2));
      }

      return var4;
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (this.Ru && !var4 && !this.H(var1, var2)) {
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

   protected <T> zV.a b(String var1, String var2, String var3, T var4, T[] var5, net.badlion.clientcommon.util.cx<T> var6, Function<T, String> var7) {
      zu var8 = new zt()
         .c(new String[]{"mod-option-parent", this.ED + "-mod-option-parent"})
         .d(new zu[]{new Ah(var2).bT("lite-blcs-menu-mod-option-label"), new IB(var4, var5, var6, var7).bT("lite-blcs-menu-mod-option-swipe")});
      if (var3 != null) {
         this.a(var8, var3);
      }

      return new zV.a(var2, var8, var1);
   }

   private List<zV.a> xF() {
      ArrayList var1 = new ArrayList();

      for (wF var5 : wF.settings()) {
         if (!var5.equals(wF.NONE)) {
            var1.add(this.e(var5));
         }
      }

      return var1;
   }

   private zV.a e(wF var1) {
      Ay var2 = (Ay)((Ay)new Ay().f(() -> this.b(var1, null)).bT("lite-mods-container-setting"))
         .d(
            new zu[]{
               new zt().bT("lite-mods-container-setting-spacer").d(new zu[]{new Ah(var1.getName()).bT("lite-mods-container-setting-text")}),
               new Ae(var1.getLiteTexture()).bx(true).a(Ae.a.HORIZONTAL).bT("lite-mods-container-setting-icon"),
               new zt().bT("lite-mods-container-setting-spacer")
            }
         );
      return new zV.a(var1.getName(), var2, wF.NONE.getName());
   }
}
