package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map.Entry;
import net.badlion.clientcommon.util.Pair;
import org.lwjgl.opengl.GL11;

public class gv {
   private static final gD.a[] sy = gD.a.values();
   private boolean sz = false;
   private go sA = new go();
   private final gA sB = new gA(this);
   private final gt sC = new gt(this);
   private final gx sD = new gx(this);

   public void open() {
      this.sz = true;
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Edit Gui").Qr());
   }

   public void close() {
      db.getInstance().fD().mV().t(db.minecraft.kY(), db.minecraft.kZ());
      boolean var1 = this.sz;
      this.sz = false;
      if (var1) {
         db.getInstance().getModProfileManager().aoe();
         gG var2 = db.getInstance().fE();
         if (var2 != null) {
            var2.cL();
         }
      }

      this.sC.mM();
   }

   public void a(net.badlion.a.fp var1) {
      this.sD.a(var1);
   }

   public void render() {
      int var1 = yQ.aD(db.minecraft.kY());
      int var2 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
      double var3 = 2.0 / net.badlion.clientcommon.util.cb.bCT() * 0.5;
      db.iW.aes();
      db.iW.y(var3, var3, 1.0);
      db.iW.s(0.0F, 0.0F, -30.0F);
      this.mV().r(var1, var2);
      db.iW.adZ();
      yM var5 = db.getInstance().fI().r(lD.class);
      if (var5 == null) {
         db.iY.f(0, 0, db.minecraft.UH(), db.minecraft.UI(), -1728053248);
      }

      this.sB.D(var1, var2);
      if (db.getInstance().getActiveModProfile().getBetterframesConfig().getGuiDebug().booleanValue()) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.badlionFontRenderer.a(0.0F, 0.0F, "mX: " + yQ.aD(db.minecraft.kY()), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         db.badlionFontRenderer.a(0.0F, 12.0F, "mY: " + yQ.aE(db.minecraft.UG() - db.minecraft.kZ()), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         db.badlionFontRenderer.a(0.0F, 24.0F, "width: " + db.minecraft.UH(), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         db.badlionFontRenderer.a(0.0F, 36.0F, "height: " + db.minecraft.UI(), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         db.badlionFontRenderer.a(0.0F, 48.0F, "scale: " + net.badlion.clientcommon.util.cb.bCT(), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         db.badlionFontRenderer
            .a(0.0F, 72.0F, "resize corner: " + (this.mV().sp != null ? this.mV().sp.name() : "null"), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         db.badlionFontRenderer.a(0.0F, 84.0F, "Mouse Down: " + db.minecraft.cG(0), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         int var6 = 0;

         for (gq var8 : this.mV().mN()) {
            db.badlionFontRenderer.a(0.0F, 84 + 12 * ++var6, "--DraggedMod: " + var8.mz().getClass().getName(), 12.0F, net.badlion.clientcommon.util.h.a.TITLE);
         }
      }

      db.iW.aet();
   }

   private void mU() {
      GL11.glLineWidth(1.0F);
      db.iW.color(1.0F, 0.0F, 0.0F, 1.0F);
      byte var1 = 4;
      double var2 = (double)db.minecraft.UH() / var1;
      double var4 = (double)db.minecraft.UI() / var1;
      db.ja.a(1, Wf.a.POSITION);

      for (int var6 = 1; var6 <= var1; var6++) {
         db.ja.A(var6 * var2, 0.0, 0.0).endVertex();
         db.ja.A(var6 * var2, db.minecraft.UI(), 0.0).endVertex();
      }

      for (int var7 = 1; var7 <= var1; var7++) {
         db.ja.A(0.0, var7 * var4, 0.0).endVertex();
         db.ja.A(db.minecraft.UH(), var7 * var4, 0.0).endVertex();
      }

      db.ja.RH();
   }

   public void y(int var1, int var2) {
      for (gq var4 : this.mV().mN()) {
         double var5 = var1;
         double var7 = var2;
         var5 += var4.mA();
         var7 += var4.mB();
         var5 = Math.min(Math.max(var5, 0.0), (double)db.minecraft.UH());
         var7 = Math.min(Math.max(var7, 0.0), (double)db.minecraft.UI());
         if (this.mV().mN().size() == 1 && db.getInstance().getActiveModProfile().getBetterframesConfig().getSnapFitting().isTrue()) {
            Pair var9 = this.a(var4, var5, var7);
            var5 = (Double)var9.getA();
            var7 = (Double)var9.getB();
         }

         f var16 = var4.mz();
         if (var16 != null) {
            this.mV().a(var16, var5, var7);
         }

         for (f var11 : var4.mD()) {
            this.sC.d(var11);
         }
      }
   }

   public Pair<Double, Double> a(gq var1, double var2, double var4) {
      return this.a(var1, var2, var4, sy);
   }

   public Pair<Double, Double> a(gq var1, double var2, double var4, gD.a[] var6) {
      double var7 = var1.mz().getWidth();
      double var9 = var1.mz().getHeight();
      HashMap var11 = new HashMap();
      byte var12 = 4;
      gs var13 = new gs(var2, var4, var7, var9);
      int var14 = db.minecraft.UH();
      int var15 = db.minecraft.UI();
      int var16 = (int)(var15 / 2.0F);
      int var17 = (int)(var14 / 2.0F);

      for (gD.a var21 : gD.a.values()) {
         if (var21 != gD.a.NONE) {
            double var22 = var21.x ? var7 : var9;
            double var24 = (var21.x ? var13.mG() : var13.mH()) + var22 * var21.sizeMult;
            double var26 = Math.abs(var24 - (var21.x ? var17 : var16));
            if (var26 <= var12) {
               net.badlion.clientcommon.util.cv var28 = (net.badlion.clientcommon.util.cv)var11.get(var21);
               if (var28 == null || var26 < (Double)var28.getRight()) {
                  var11.put(var21, net.badlion.clientcommon.util.cv.b(new gC(var17, var16, var14, var15, true), var21.x ? gD.a.LEFT : gD.a.TOP, var26));
               }
            }
         }
      }

      for (f var34 : db.getInstance().getModProfileManager().aon().cr()) {
         gs var36 = new gs(var34);
         if (!var36.a(var13) && !var34.equals(var1.mz())) {
            for (gD.a var43 : var6) {
               if (var43 != gD.a.NONE) {
                  double var25 = var43.x ? var7 : var9;
                  double var27 = (var43.x ? var13.mG() : var13.mH()) + var25 * var43.sizeMult;
                  if (var43 != gD.a.CENTER_HORIZONTAL && var43 != gD.a.CENTER_VERTICAL) {
                     double var29 = Math.abs(var27 - (var43.x ? var36.mG() : var36.mH()));
                     if (var29 <= var12) {
                        net.badlion.clientcommon.util.cv var31 = (net.badlion.clientcommon.util.cv)var11.get(var43);
                        if (this.c(
                           var43.x ? var13.mH() : var13.mG(),
                           var43.x ? var13.mF() : var13.mI(),
                           var43.x ? var36.mH() : var36.mG(),
                           var43.x ? var36.mF() : var36.mI()
                        )) {
                           var29 = -1.0;
                        }

                        if (var31 == null || var29 < (Double)var31.getRight()) {
                           var11.put(var43, net.badlion.clientcommon.util.cv.b(new gC(var34), var43.x ? gD.a.LEFT : gD.a.TOP, var29));
                        }
                     }
                  }

                  if (var43 != gD.a.TOP && var43 != gD.a.BOTTOM && var43 != gD.a.LEFT && var43 != gD.a.RIGHT) {
                     double var45 = Math.abs(var27 - (var43.x ? var36.getCenterX() : var36.getCenterY()));
                     if (var45 <= var12) {
                        net.badlion.clientcommon.util.cv var47 = (net.badlion.clientcommon.util.cv)var11.get(var43);
                        if (var47 == null || var45 < (Double)var47.getRight()) {
                           var11.put(var43, net.badlion.clientcommon.util.cv.b(new gC(var34), var43.x ? gD.a.CENTER_VERTICAL : gD.a.CENTER_HORIZONTAL, var45));
                        }
                     }
                  }

                  if (var43 != gD.a.CENTER_HORIZONTAL && var43 != gD.a.CENTER_VERTICAL) {
                     double var46 = Math.abs(var27 - (var43.x ? var36.mI() : var36.mF()));
                     if (var46 <= var12) {
                        net.badlion.clientcommon.util.cv var48 = (net.badlion.clientcommon.util.cv)var11.get(var43);
                        if (this.c(
                           var43.x ? var13.mH() : var13.mG(),
                           var43.x ? var13.mF() : var13.mI(),
                           var43.x ? var36.mH() : var36.mG(),
                           var43.x ? var36.mF() : var36.mI()
                        )) {
                           var46 = -1.0;
                        }

                        if (var48 == null || var46 < (Double)var48.getRight()) {
                           var11.put(var43, net.badlion.clientcommon.util.cv.b(new gC(var34), var43.x ? gD.a.RIGHT : gD.a.BOTTOM, var46));
                        }
                     }
                  }
               }
            }
         }
      }

      for (Entry var35 : var11.entrySet()) {
         gD.a var37 = (gD.a)var35.getKey();
         gD.a var39 = (gD.a)((net.badlion.clientcommon.util.cv)var35.getValue()).getMiddle();
         gC var41 = (gC)((net.badlion.clientcommon.util.cv)var35.getValue()).getLeft();
         double var42 = var39.x ? var41.getWidth() : var41.getHeight();
         double var44 = (var39.x ? var41.getX() : var41.getY()) + var42 * var39.sizeMult;
         if (var37.sizeMult == 0.0) {
            if (var37.x) {
               var2 = var44;
            } else {
               var4 = var44;
            }
         } else if (var37.sizeMult == 0.5) {
            if (var37.x) {
               var2 = var44 - var7 * 0.5;
            } else {
               var4 = var44 - var9 * 0.5;
            }
         } else if (var37.sizeMult == 1.0) {
            if (var37.x) {
               var2 = var44 - var7;
            } else {
               var4 = var44 - var9;
            }
         }
      }

      var1.e(var11);
      return new Pair<>(var2, var4);
   }

   public gt mV() {
      return this.sC;
   }

   public gA mW() {
      return this.sB;
   }

   public boolean shouldRender() {
      return this.sz;
   }

   public boolean isOpen() {
      yM var1 = db.getInstance().fI().Ac();
      boolean var2 = db.eX() && var1 != null && var1.zN();
      return this.sz || var2;
   }

   public go mX() {
      return this.sA;
   }

   public void a(go var1) {
      this.sA = var1;
   }

   private boolean c(double var1, double var3, double var5, double var7) {
      double var9 = var3 - var1;
      double var11 = 1.0;
      if (Math.abs(var1 - var5) <= var11) {
         return true;
      } else if (Math.abs(var3 - var7) <= var11) {
         return true;
      } else if (var5 - var1 > var11 && var5 - var1 < var9 + var11) {
         return true;
      } else {
         return var7 - var3 < var11 && Math.abs(var7 - var3) < var9 + var11 ? true : var5 - var1 < var11 && var7 - var3 > var11;
      }
   }

   public float j(float var1, float var2) {
      int var3 = this.mZ();
      int var4 = this.mY();
      return var1 + var2 - var4 - var3;
   }

   public int mY() {
      return 16;
   }

   public int mZ() {
      return 4;
   }
}
