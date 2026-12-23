package net.badlion.a;
import mc.*;

import java.util.List;

public class ap {
   @aBP
   public static void initCapes(bbr var0) {
      aPE var1 = new aPE(var0);
      aCX var2 = db.getInstance().eY();
      var2.bss().a(var1);
      var2.bst().b(var1);
      var2.bsz().c(var1);
   }

   @aBP
   public static void renderCosmetic(bln var0, bet var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      renderCosmetic(var0, var1, var2, var3, var4, var5, var6, var7, var8, new aPE(var0.g()));
   }

   @aBP
   public static void renderCosmetic(bln var0, bet var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, Wa var9) {
      boolean var10 = var1.a() && !var1.ax() && var1.a(wo.a) && var1.k() != null;
      if (!var1.ax()) {
         if (!var1.controller.cB() || !db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideCosmeticsInEmotes().isTrue()) {
            boolean var11 = false;
            List var12 = var1.equals(ave.A().h) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(var1.aK());
            if (var12 != null && !var12.isEmpty()) {
               aCZ var13 = a(var1, var10);
               a(var13, var1, var4);
               var13.a(var9, var1.p, var1.q, var1.r, var4);
               var11 = db.getInstance().eY().a(var12, var13, var9);
            }

            if (!var11 && var10) {
               MC var16 = null;
               if (Mx.Ok().Og()) {
                  var16 = Mx.Ok().Oh().Ph();
               }

               if (var16 == null || !var16.OC() || var16.OL() == -1) {
                  jy var14 = var1.k();
                  ((aPk)db.minecraft.UM()).bJm().a(var14);
                  aCZ var15 = a(var1, var10);
                  a(var15, var1, var4);
                  db.getInstance().eY().bss().a(var15, var9, null);
               }
            }
         }
      }
   }

   public static aCZ a(bet var0, boolean var1) {
      aCZ var2 = var0.cosmeticRenderData;
      if (var2 == null) {
         var0.cosmeticRenderData = var2 = new aCZ(var0.getBadlionEntity());
      }

      jy var3 = var0.i();
      boolean var4 = var0.av();
      boolean var5 = var0.q(0) != null;
      boolean var6 = var0.q(1) != null;
      boolean var7 = var0.q(2) != null;
      boolean var8 = var0.q(3) != null;
      boolean var9 = var0.l().equals("slim");
      boolean var10 = var0.controller.cB() && !var0.equals(o.cl);
      var2.a(var3.a(), var4, var5, var6, var7, var8, var9, var1, false, var10);
      return var2.g(var0.s, var0.t, var0.u, var0.p, var0.q, var0.r);
   }

   public static void a(aCZ var0, bet var1, float var2) {
      if (!var0.hQ(var1.W)) {
         double var3 = var1.bq + (var1.bt - var1.bq) * var2 - (var1.p + (var1.s - var1.p) * var2);
         double var5 = var1.br + (var1.bu - var1.br) * var2 - (var1.q + (var1.t - var1.q) * var2);
         double var7 = var1.bs + (var1.bv - var1.bs) * var2 - (var1.r + (var1.u - var1.r) * var2);
         float var9 = var1.aJ + (var1.aI - var1.aJ) * var2;
         float var10 = var1.bn + (var1.bo - var1.bn) * var2;
         double var11 = var1.L + (var1.M - var1.L) * var2;
         float var13 = var1.aL + (var1.aK - var1.aL) * var2;
         float var14 = var1.B + (var1.z - var1.B) * var2;
         var0.a(var3, var5, var7, var9, var10, var11, var1.v, var1.w, var1.x, var1.aJ, var1.aI, var13, var14);
      }
   }

   public static void b(wn var0, float var1) {
      if (!var0.I) {
         if (aEH.a(var0.aK(), false, true) != 0) {
            if (db.getInstance().eY().v(var0.getBadlionEntity())) {
               if (var0 != ave.A().h || db.minecraft.getGameSettings().ahf() != 0) {
                  c(var0, var1);
               }
            }
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void c(wn var0, float var1) {
      List var2 = var0.equals(ave.A().h) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(var0.aK());
      Object var3 = ave.A().af().c;
      if (var3 == null) {
         if (ave.A().h == null) {
            return;
         }

         var3 = ave.A().h;
      }

      if (!(var0.h((pk)var3) > 4096.0)) {
         if (!aEH.w(var0.getBadlionEntity())) {
            if (var2 != null && !var2.isEmpty()) {
               aCU var4 = null;
               boolean var5 = db.getInstance().eY().a(aNH.INSIDER_NAMETAG_ICON, var0.aK());

               for (aCU var7 : var2) {
                  if (!var7.Tw()) {
                     switch (var7.brv()) {
                        case INSIDER_NAMETAG_ICON:
                           var4 = var7;
                           break;
                        case BLC_NAMETAG_ICON:
                           if (var4 == null) {
                              var4 = var7;
                           }
                           break;
                        case SUPPORTER_PASS_ICON:
                           if (!var5 && db.getInstance().eY().Q(var7)) {
                              int var8 = var0.b(1.0F);
                              if (var0.at()) {
                                 var8 = 15728880;
                              }

                              db.getInstance().eY().bsJ().a(var0.getBadlionEntity(), var1, var7, var8);
                           }
                     }
                  }
               }

               if (var4 != null) {
                  if (var5 && var4.brv() == aNH.INSIDER_NAMETAG_ICON) {
                     var4 = aCX.csD;
                  }

                  if (!db.kG.a(null)) {
                     if (db.getInstance().eY().Q(var4)) {
                        int var9 = var0.b(1.0F);
                        if (var0.at()) {
                           var9 = 15728880;
                        }

                        db.getInstance().eY().bsJ().a(var0.getBadlionEntity(), var1, var4, var9);
                     }

                     db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  }
               }
            }
         }
      }
   }

   public static void d(wn var0, float var1) {
      List var2 = var0.equals(ave.A().h) ? db.getInstance().eY().bsd() : db.getInstance().eY().H(var0.aK());
      Object var3 = ave.A().af().c;
      if (var3 == null) {
         if (ave.A().h == null) {
            return;
         }

         var3 = ave.A().h;
      }

      if (!var0.ax() && !(var0.h((pk)var3) > 4096.0)) {
         if (var2 != null && !var2.isEmpty()) {
            for (aCU var5 : var2) {
               if (!var5.Tw() && var5.brv() == aNH.INSIDER_NAMETAG_MESSAGE) {
                  db.getInstance()
                     .eY()
                     .bsI()
                     .a(var0.getBadlionEntity(), var1, var5, net.badlion.clientcommon.util.aF.cGd.y << 16 | net.badlion.clientcommon.util.aF.cGd.x);
                  break;
               }
            }
         }
      }
   }
}
