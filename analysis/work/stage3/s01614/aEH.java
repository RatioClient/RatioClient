package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;

public class aEH {
   public static boolean w(UP var0) {
      afa var1 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      return var1.awL() && db.getInstance().eY().v(var0) && !var0.lL() && !var0.YO() ? var0.WI().equals(db.minecraft.UP().WI()) && !var1.awE() : true;
   }

   public void a(UP var1, float var2, aCU var3, int var4) {
      afa var5 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      double var6 = var1.Xu() + (var1.lO() - var1.Xu()) * var2 - db.minecraft.getRenderManager().acs();
      double var8 = var1.Xv() + (var1.lP() - var1.Xv()) * var2 - db.minecraft.getRenderManager().act();
      double var10 = var1.Xw() + (var1.lQ() - var1.Xw()) * var2 - db.minecraft.getRenderManager().acu();
      aBS var12 = db.getInstance().fr();
      float var13 = 1.0F;
      if (ais.s(var1)) {
         var13 = ais.t(var1);
      }

      double var14 = var8 + var1.getHeight() * var13 + 0.5;
      if (var12 == aBS.v1_7 && var1 == db.minecraft.UP()) {
         var14 -= aEI.cxU;
      }

      Wx var16 = var1.YV().dr(2);
      if (var16 != null) {
         double var17;
         if (var12.is1_14AndUp()) {
            var17 = db.minecraft.getRenderManager().g(var1);
         } else {
            var17 = var1.f(db.minecraft.Vj());
         }

         if (var17 < 100.0) {
            var14 += 0.27;
         }
      }

      Xl var27 = var1.YU();
      var27 = afn.nickManager.apply(var27);
      boolean var18 = var5.isBadlionFont();
      db.iW.aes();
      if (var12.is1_15AndUp() && !var12.is1_17AndUp() && ahU.aBK()) {
         db.iW.A(ahU.aBC(), 0.0F, 0.0F, 1.0F);
      }

      aEI.a(var6, var14, var10, var12);
      int var19;
      if (!var18) {
         var19 = db.minecraft.UO().g(var27) / 2;
      } else {
         float var20 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 80.0F, var27) / 2.0F / 10.0F;
         db.iW.s((int)var20 - var20, 0.0F, 0.0F);
         var19 = (int)var20 + 1;
      }

      var19 -= 8;
      aCN var30 = var3.getModColor();
      boolean var21 = var3.bru() == 1;
      boolean var22 = var21 && var30.brj();
      int var23 = var21 && !var30.brj() ? var30.brc() : -1;
      int var24 = 503316480 | var23 & 16777215;
      db.iW.adT();
      db.iW.n(770, 771, 1, 0);
      db.iW.adZ();
      db.iW.adX();
      db.iW.dM(false);
      boolean var25 = db.minecraft.Va().adM();
      if (!var25) {
         db.minecraft.Va().dK(true);
      }

      if (var22) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.dg(7425);
         int var26 = var30.brc();
         var30.setColor(520093695 & var26);
         db.iY.a(-var19 - 13 - 0.25, -0.8, 0.0F, 0.0F, 8.7F, 8.7F, 8.7F, 8.7F, var30, var4);
         var30.setColor(var26);
      } else {
         db.iY.a(-var19 - 13 - 0.25, -0.8, 0.0F, 0.0F, 8.7F, 8.7F, 8.7F, 8.7F, var4, var24);
      }

      db.iW.adY();
      db.iW.dM(true);
      if (var22) {
         db.iY.a(-var19 - 13 - 0.25, -0.8, 0.0F, 0.0F, 8.7F, 8.7F, 8.7F, 8.7F, var30, var4);
         db.iW.dg(7424);
      } else {
         db.iY.a(-var19 - 13 - 0.25, -0.8, 0.0F, 0.0F, 8.7F, 8.7F, 8.7F, 8.7F, var4, var1.lL() ? var24 : var23);
      }

      if (!var25 && db.minecraft.Va().adM()) {
         db.minecraft.Va().dK(false);
      }

      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aea();
      db.iW.aet();
   }

   @aBP
   public static int getExtraTagWidth(UI var0, boolean var1, boolean var2) {
      afa var3 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (!var3.awL() || !var2) {
         return 0;
      } else if (!(var0 instanceof UP)) {
         return 0;
      } else {
         UP var4 = (UP)var0;
         return var4.lL() ? 0 : a(var4.WI(), var1, var2);
      }
   }

   public static aCU b(UUID var0, boolean var1) {
      afa var2 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (var2.awL() && var1) {
         Yc var3 = db.minecraft.kA();
         if (var3 == null) {
            return null;
         } else {
            UP var4 = var3.q(var0);
            if (var4 != null && !var4.lL()) {
               UP var5 = db.minecraft.UP();
               if (var5 != null && !var5.YO()) {
                  for (Xy var7 : var5.YJ()) {
                     if (var7.ajY() == 15) {
                        return null;
                     }
                  }

                  List var11 = var0.equals(var5.WI()) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(var0);
                  if (var11 != null && !var11.isEmpty()) {
                     aCU var12 = null;

                     for (aCU var9 : var11) {
                        aNH var10 = var9.brv();
                        if ((var10 == aNH.INSIDER_NAMETAG_ICON || var10 == aNH.BLC_NAMETAG_ICON || var10 == aNH.SUPPORTER_PASS_ICON)
                           && (var12 == null || var12.brv() == aNH.BLC_NAMETAG_ICON)) {
                           var12 = var9;
                        }
                     }

                     return var12;
                  } else {
                     return null;
                  }
               } else {
                  return null;
               }
            } else {
               return null;
            }
         }
      } else {
         return null;
      }
   }

   public static aNM c(UUID var0, boolean var1) {
      aCU var2 = b(var0, var1);
      return var2 == null ? null : db.getInstance().eY().a(var2.bru(), var2.brv());
   }

   public static int a(UUID var0, boolean var1, boolean var2) {
      aNM var3 = c(var0, var2);
      if (var3 == null) {
         return 0;
      } else {
         aNN var4 = var3.bHC();
         return var1 ? 10 : var4.getIconWidth();
      }
   }
}
