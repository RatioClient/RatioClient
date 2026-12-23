package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Set;
import java.util.Map.Entry;

public class gA {
   public static final int sH = 20;
   public static final int sI = 26;
   private static final WJ sJ = db.jd.dY("blc/textures/gui/mod_editor/unlocked.png");
   private static final WJ sK = db.jd.dY("blc/textures/gui/mod_editor/locked.png");
   private static final WJ sL = db.jd.dY("blc/textures/gui/mod_editor/none_lockable.png");
   private final gv kE;
   private gG.a sM;

   public gA(gv var1) {
      this.kE = var1;
   }

   public void D(int var1, int var2) {
      dF var3 = db.getInstance().getActiveModProfile().getBetterframesConfig();
      boolean var4 = var3.getGuiDebug().isTrue();
      db.iW.aes();
      if (this.kE.mV().mP()) {
         net.badlion.clientcommon.util.aP.c(this.kE.mV().mQ(), this.kE.mV().mR(), var1, var2, 870427184);
      }

      HashSet var5 = new HashSet();
      Set var6 = this.kE.mV().mO();
      HashSet var7 = new HashSet();

      for (gq var9 : var6) {
         var7.add(var9.mz());
      }

      short var42 = 200;
      gG.a var43 = gG.a.NORMAL;

      for (f var11 : db.getInstance().getModProfileManager().aon().cr()) {
         double var12 = var11.getX();
         double var14 = var11.getY();
         double var16 = var11.getWidth();
         double var18 = var11.getHeight();
         if (var4 && (Double.isNaN(var12) || Double.isNaN(var14) || Double.isNaN(var16) || Double.isNaN(var18))) {
            db.badlionFontRenderer.a(0.0F, var42, WY.RED + "A value is NaN!", 14.0F, net.badlion.clientcommon.util.h.a.TITLE);
            var42 += 14;
         } else {
            if (var11 instanceof h) {
               var5.add((h)var11);
            }

            boolean var20 = this.kE.mV().e(var11);
            boolean var21 = this.kE.mV().mT() && this.kE.mV().e(var11) && this.kE.mV().mN().size() == 1;
            if (var21) {
               gq var22 = this.kE.mV().mN().iterator().next();
               if (var22.mC().size() > 0) {
                  db.iW.aen();
                  db.iW.s(0.0F, 0.0F, 0.0F);

                  for (Entry var24 : var22.mC().entrySet()) {
                     gD.a var25 = (gD.a)var24.getKey();
                     gD.a var26 = (gD.a)((net.badlion.clientcommon.util.cv)var24.getValue()).getMiddle();
                     gC var27 = (gC)((net.badlion.clientcommon.util.cv)var24.getValue()).getLeft();
                     double var28 = var25.x ? var11.getWidth() : var11.getHeight();
                     double var30 = (var25.x ? var11.getX() : var11.getY()) + var28 * var25.sizeMult;
                     double var32 = var26.x ? var27.getWidth() : var27.getHeight();
                     double var34 = (var26.x ? var27.getX() : var27.getY()) + var32 * var26.sizeMult;
                     if (!(Math.abs(var30 - var34) > 1.0)) {
                        double var36;
                        double var38;
                        if (var25.x) {
                           double var40 = var27.getY() - var11.getY();
                           if (var27.nb()) {
                              var36 = 0.0;
                              var38 = db.minecraft.UI();
                           } else if (var40 < 0.0) {
                              var36 = var11.getY();
                              var38 = var27.getY() + var27.getHeight();
                           } else {
                              var36 = var11.getY() + var11.getHeight();
                              var38 = var27.getY();
                           }
                        } else {
                           double var102 = var27.getX() - var11.getX();
                           if (var27.nb()) {
                              var36 = 0.0;
                              var38 = db.minecraft.UH();
                           } else if (var102 < 0.0) {
                              var36 = var11.getX();
                              var38 = var27.getX() + var27.getWidth();
                           } else {
                              var36 = var11.getX() + var11.getWidth();
                              var38 = var27.getX();
                           }
                        }

                        if (var36 != var38) {
                           if (var25.x) {
                              db.iY.a((int)var30, (int)var36, (int)var30 + 1, (int)var38, new aCN(new net.badlion.clientcommon.util.U(255, 0, 0, 255)));
                           } else {
                              db.iY.a((int)var36, (int)var30, (int)var38, (int)var30 + 1, new aCN(new net.badlion.clientcommon.util.U(255, 0, 0, 255)));
                           }
                        }
                     }
                  }

                  db.iW.aem();
               }
            }

            int var67 = -1;
            if (var20) {
               l var73 = l.fromDisplay(var12 + var16 / 2.0, var14 + var18 / 2.0);
               float var77 = var73.getWidth();
               float var81 = var73.getHeight();
               float var85 = var73.getQuadrantX();
               float var97 = var73.getQuadrantY();
               db.iY.f((int)var85, (int)var97, (int)(var85 + var77), (int)(var97 + var81), 811622496);
            }

            db.iW.z(var12, var14, 0.0);
            db.iW.aes();
            db.iY.f(-1, -1, (int)var16 + 1, (int)var18 + 1, 872415231);
            if (var20) {
               if (var6.size() != 0 && !var7.contains(var11)) {
                  var67 = -65536;
                  int var74 = (int)Math.round(var16 / 2.0 - 13.0);
                  int var78 = (int)Math.round(var18 / 2.0 - 13.0);
                  byte var82 = 26;
                  byte var86 = 26;
                  db.iW.color(1.0F, 0.0F, 0.0F, 1.0F);
                  db.iW.adZ();
                  db.iW.adT();
                  db.iW.aem();
                  db.minecraft.UM().q(sL);
                  db.iY.c(var74, var78, 0.0F, 0.0F, var82, var86, var82, var86);
               } else {
                  var67 = -1988048;
               }
            }

            db.iY.a(0.0, -1.0, var16, 0.0, var67);
            db.iY.a(-1.0, 0.0, 0.0, var18, var67);
            db.iY.a(var16, 0.0, var16 + 1.0, var18, var67);
            db.iY.a(0.0, var18, var16, var18 + 1.0, var67);
            db.iW.aet();
            if (this.a(var1, var2, var12, var14, var12 + var16, var14 + var18)) {
               var43 = gG.a.MOVE;
            }

            byte var75 = 8;
            byte var79 = 2;
            if (this.a(var1, var2, var12 - var75, var14 - var75, var12 + var75, var14 + var75)) {
               var67 = -1988048;
               var43 = gG.a.NWSE_RESIZE;
            } else {
               var67 = -1;
            }

            db.iY.f(-var79, -var79, var79, var79, var67);
            if (this.a(var1, var2, var12 + var16 - var75, var14 - var75, var12 + var16 + var75, var14 + var75)) {
               var67 = -1988048;
               var43 = gG.a.NESW_RESIZE;
            } else {
               var67 = -1;
            }

            db.iY.f((int)var16 - var79 + 1, -var79, (int)var16 + var79 + 1, var79, var67);
            if (this.a(var1, var2, var12 - var75, var14 + var18 - var75, var12 + var75, var14 + var18 + var75)) {
               var67 = -1988048;
               var43 = gG.a.NESW_RESIZE;
            } else {
               var67 = -1;
            }

            db.iY.f(-var79, (int)var18 - var79, var79, (int)var18 + var79, var67);
            if (this.a(var1, var2, var12 + var16 - var75, var14 + var18 - var75, var12 + var16 + var75, var14 + var18 + var75)) {
               var67 = -1988048;
               var43 = gG.a.NWSE_RESIZE;
            } else {
               var67 = -1;
            }

            db.iY.f((int)var16 - var79 + 1, (int)var18 - var79, (int)var16 + var79 + 1, (int)var18 + var79, var67);
            db.iW.z(-var12, -var14, 0.0);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (var4) {
               int var83 = (int)var12 - 200;
               int var87 = (int)var14;
               if (!var11.getQuadrant().name().contains("RIGHT")) {
                  var83 = (int)var12 + (int)var16 + 10;
               }

               if (var11.getQuadrant().name().contains("BOTTOM")) {
                  var87 -= 150;
               }

               db.badlionFontRenderer.a(var83, var87, "identifier: " + var11.getIdentifier(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               float var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "quadrant: " + var11.getQuadrant().name(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "x-box: " + var11.getX(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "y-box: " + var11.getY(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "x-perc: " + var11.getXPercentage(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "y-perc: " + var11.getYPercentage(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "box width " + var11.getWidth(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "box height: " + var11.getHeight(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
               var10001 = var83;
               var87 += 20;
               db.badlionFontRenderer.a(var10001, var87, "cursor: " + var43.name(), 20.0F, net.badlion.clientcommon.util.h.a.TITLE);
            }
         }
      }

      db.iW.s(0.0F, 0.0F, 100.0F);

      for (h var48 : var5) {
         if (var48.isEditable()) {
            int var51 = (int)var48.getX();
            int var13 = (int)var48.getY();
            int var54 = (int)var48.getWidth();
            int var15 = (int)var48.getHeight();
            int var59 = var51 + var54 - 13;
            int var17 = var13 - 13;
            byte var63 = 26;
            byte var19 = 26;
            int var65 = db.minecraft.UH();
            if (var59 + var63 > var65) {
               var59 = var65 - var63;
            }

            if (var17 < 0) {
               var17 = 0;
            }

            boolean var66 = var48.getBoxes().size() > 2;
            if (net.badlion.clientcommon.util.ap.l(var1, var2, var59, var17, var63, var19)) {
               db.iY.b(var51 - 1, var13 - 1, var51 + var54 + 1, var13 + var15 + 1, new aCN(-1988048));
            }

            for (i var76 : var48.getBoxes()) {
               int var80 = (int)var76.getX();
               int var84 = (int)var76.getY();
               int var96 = (int)var76.getWidth();
               int var98 = (int)var76.getHeight();
               int var99 = var80 + var96 / 2 - 10;
               int var29 = var84 + var98 / 2 - 10;
               byte var100 = 20;
               byte var31 = 20;
               int var101;
               if (var66 && net.badlion.clientcommon.util.ap.l(var1, var2, var99, var29, var100, var31)) {
                  var101 = -1988048;
               } else {
                  var101 = -1;
               }

               db.iY.b(var80, var84, var80 + var96, var84 + var98, new aCN(var101));
               if (var66) {
                  db.iW.color(1.0F, 1.0F, 0.5F, 1.0F);
                  db.iW.adZ();
                  db.iW.adT();
                  db.iW.aem();
                  db.minecraft.UM().q(sJ);
                  db.iY.c(var99, var29, 0.0F, 0.0F, var100, var31, var100, var31);
               }
            }

            db.iW.color(1.0F, 1.0F, 0.5F, 1.0F);
            db.iW.adZ();
            db.iW.adT();
            db.iW.aem();
            db.minecraft.UM().q(sJ);
            db.iY.c(var59, var17, 0.0F, 0.0F, var63, var19, var63, var19);
         }
      }

      if (var6.size() >= 2) {
         int var45 = Integer.MAX_VALUE;
         int var49 = Integer.MIN_VALUE;
         int var52 = Integer.MAX_VALUE;
         int var53 = Integer.MIN_VALUE;

         for (gq var57 : var6) {
            f var60 = var57.mz();
            var45 = (int)Math.min((float)var45, var60.getX());
            var49 = (int)Math.max((float)var49, var60.getX() + var60.getWidth());
            var52 = (int)Math.min((float)var52, var60.getY());
            var53 = (int)Math.max((float)var53, var60.getY() + var60.getHeight());
         }

         byte var56 = 26;
         byte var58 = 26;
         int var61 = var45 + (var49 - var45) / 2 - 10;
         int var62 = var52 + (var53 - var52) / 2 - 10;
         if (net.badlion.clientcommon.util.ap.l(var1, var2, var61, var62, var56, var58)) {
            int var64 = -5383962;
            db.iY.b(var45 - 1, var52 - 1, var49 + 1, var53 + 1, new aCN(var64));
         }

         db.iW.color(0.6F, 0.9F, 1.0F, 1.0F);
         db.iW.adZ();
         db.iW.adT();
         db.iW.aem();
         db.minecraft.UM().q(sK);
         db.iY.c(var61, var62, 0.0F, 0.0F, var56, var58, var56, var58);
      }

      db.iW.s(0.0F, 0.0F, -100.0F);
      if (this.kE.mV().mK().size() > 0) {
         switch (this.kE.mV().sp) {
            case TOP_LEFT:
            case BOTTOM_RIGHT:
               var43 = gG.a.NWSE_RESIZE;
               break;
            case TOP_RIGHT:
            case BOTTOM_LEFT:
               var43 = gG.a.NESW_RESIZE;
         }
      }

      if (var43 == gG.a.NORMAL) {
         yM var46 = db.getInstance().fI().r(lB.qS());
         if (var46 != null) {
            this.sM = null;
            gG.a var50 = var46.B(var1, var2);
            if (var50 != null) {
               var43 = var50;
            }
         }
      }

      gG var47 = db.getInstance().fE();
      if (var47 != null) {
         var47.b(var43);
      }

      this.sM = var43;
      db.iW.aet();
   }

   public void a(f var1, int var2, int var3) {
      if (db.eX()) {
         db.iW.adZ();
         db.iW.adT();
         db.iW.aem();
         int var4 = this.kE.mY();
         int var5 = this.kE.mZ();
         float var6 = var1.getX() + var5;
         float var7 = this.kE.j(var1.getY(), var1.getHeight());
         if (this.a(var2, var3, var6, var7, var6 + var4, var7 + var4)) {
            db.iW.color(0.7F, 0.7F, 0.7F, 0.5F);
         } else {
            db.iW.color(0.7F, 0.7F, 0.7F, 1.0F);
         }

         db.jl.c(gP.zf);
         db.iY.a((double)var6, (double)var7, 0.0F, 0.0F, (float)var4, (float)var4, (float)var4, (float)var4);
         var6 = var1.getX() + var1.getWidth() - var4 - var5;
         if (this.a(var2, var3, var6, var7, var6 + var4, var7 + var4)) {
            db.iW.color(1.0F, 0.0F, 0.0F, 0.5F);
         } else {
            db.iW.color(1.0F, 0.0F, 0.0F, 1.0F);
         }

         db.jl.c(gP.zg);
         db.iY.a((double)var6, (double)var7, 0.0F, 0.0F, (float)var4, (float)var4, (float)var4, (float)var4);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private boolean a(int var1, int var2, double var3, double var5, double var7, double var9) {
      if (var3 < var7) {
         double var11 = var3;
         var3 = var7;
         var7 = var11;
      }

      if (var5 < var9) {
         double var13 = var5;
         var5 = var9;
         var9 = var13;
      }

      return var1 > var7 && var1 < var3 && var2 > var9 && var2 < var5;
   }

   public gG.a na() {
      return this.sM;
   }
}
