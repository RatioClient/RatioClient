package net.badlion.a;
import mc.*;

import java.util.ArrayList;

public class Qw extends ST {
   public Qw(Wr var1) {
      azX var2 = db.getInstance().fK();
      Uh var3 = PP.aGA;
      String var4 = var3.translate("options.on");
      String var5 = var3.translate("options.off");
      String var6 = var3.translate("options.graphics.fast");
      String var7 = var3.translate("options.graphics.fancy");
      String var8 = var3.translate("options.gamma.default");
      String[] var9 = new String[]{var4, var5};
      String[] var10 = new String[]{var8, var6, var7, var5};
      PP var11;
      this.a(var11 = db.jd.abS().Tn().dw(var3.translate("of.options.detailsTitle")));
      Qx var12 = new Qx(this, var10, var2);
      String var13 = var10[db.getInstance().fK().C("ofClouds", 0)];
      var12.onChange(var13);
      this.a(var3.translate("of.options.CLOUDS"), PP.h("of.options.CLOUDS", 7), false, var12, var10, var13);
      String var14 = var3.translate("of.options.CLOUD_HEIGHT");
      this.a(
         var14,
         PP.h("of.options.CLOUD_HEIGHT", 3),
         true,
         new QI(this, var5, var14),
         new QQ(this, var2),
         new Float[]{0.0F, 100.0F},
         100.0F * var2.f("ofCloudsHeight", 0.0F)
      );
      String var15 = var3.translate("of.options.TREES");
      String[] var16 = new String[]{var8, var6, var3.translate("of.general.smart"), var7};
      this.a(var15, false, new QR(this, var3, var15, var16), new QS(this), new Integer[]{0, 1, 2, 3}, var2.C("ofTrees", 0));
      String var17 = var3.translate("of.options.RAIN");
      String[] var18 = new String[]{var8, var6, var7, var5};
      this.a(var17, false, new QT(this, var3, var17, var18), new QU(this), new Integer[]{0, 1, 2, 3}, var2.C("ofRain", 0));
      this.a(var3.translate("of.options.SKY"), false, new QV(this, var2, var4), var9, var2.q("ofSky", true) ? var4 : var5);
      this.a(var3.translate("of.options.STARS"), false, new QW(this, var2, var4), var9, var2.q("ofStars", true) ? var4 : var5);
      this.a(var3.translate("of.options.SUN_MOON"), false, new Qy(this, var2, var4), var9, var2.q("ofSunMoon", true) ? var4 : var5);
      this.a(var3.translate("of.options.SHOW_CAPES"), false, new Qz(this, var4, var2), var9, var2.q("ofShowCapes", true) ? var4 : var5);
      String var19 = var3.translate("of.options.FOG_FANCY");
      String[] var20 = new String[]{var7, var5};
      this.a(
         var19,
         PP.h("of.options.FOG_FANCY", 6),
         false,
         new QA(this, var3, var19, var20),
         new QB(this, var7, var20, var2),
         new Integer[]{0, 1},
         db.getInstance().getActiveModProfile().getBetterframesConfig().getNoFog().booleanValue() ? 1 : 0
      );
      String var21 = var3.translate("of.options.FOG_START");
      Double[] var22 = new Double[]{0.2, 0.4, 0.6, 0.8};
      this.a(var21, PP.h("of.options.FOG_START", 4), false, new QC(this, var3, var21), new QD(this), var22, var2.c("ofFogStart", 0.8));
      this.a(var3.translate("options.viewBobbing"), false, new QE(this, var4), var9, db.minecraft.getGameSettings().ahK() ? var4 : var5);
      this.a(var3.translate("of.options.HELD_ITEM_TOOLTIPS"), false, new QF(this, var4), var9, db.minecraft.getGameSettings().agB() ? var4 : var5);
      this.a(var3.translate("options.autosaveIndicator"), false, new QG(this, var4), var9, db.minecraft.getGameSettings().ahR() ? var4 : var5);
      this.a(var3.translate("of.options.SWAMP_COLORS"), false, new QH(this, var2, var4), var9, var2.q("ofSwampColors", true) ? var4 : var5);
      String var23 = var3.translate("of.options.VIGNETTE");
      String[] var24 = new String[]{var8, var6, var7};
      this.a(var23, false, new QJ(this, var3, var23, var24), new QK(this), new Integer[]{0, 1, 2}, var2.C("ofVignette", 0));
      this.a(var3.translate("of.options.ALTERNATE_BLOCKS"), false, var9, var9[1]);
      PY var25 = this.aJB.Tp();
      var25.setDisabled(true);
      var25.b(false, new String[]{LC.b("This feature is no longer supported and is obsolete.")});
      ArrayList var26 = new ArrayList();

      for (int var27 = 2; var27 <= 20; var27++) {
         var26.add(var27 * 25.0F);
      }

      Float[] var31 = var26.toArray(new Float[0]);
      String var28 = var3.translate("options.entityDistanceScaling");
      this.a(var28, true, new QL(this, var28), new QM(this), var31, (float)db.minecraft.getGameSettings().ahM() * 100.0F);
      String[] var29 = new String[]{
         var3.translate("options.biomeBlendRadius.1"),
         var3.translate("options.biomeBlendRadius.3"),
         var3.translate("options.biomeBlendRadius.5"),
         var3.translate("options.biomeBlendRadius.7"),
         var3.translate("options.biomeBlendRadius.9"),
         var3.translate("options.biomeBlendRadius.11"),
         var3.translate("options.biomeBlendRadius.13"),
         var3.translate("options.biomeBlendRadius.15")
      };
      this.a(var3.translate("options.biomeBlendRadius"), true, new QN(this, var29), var29, var29[db.minecraft.getGameSettings().ahF()]);
      var11.a(var3.translate("gui.done"), new Qa(new SY(-100, 179)), PP.a.aGI, new QP(this, var11, var1)).b(new QO(this));
      PO var30 = var11.Tq();
      db.minecraft.k(var30.dd());
   }
}
