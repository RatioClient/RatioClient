package net.badlion.a;
import mc.*;

import java.util.List;

public abstract class aFH {
   public abstract aFK cZ();

   public abstract List<Xk> a(Xk var1, Xk var2);

   public boolean a(aFK var1, aFJ var2, int var3) {
      if (var1.bwp() == null) {
         Xk var4 = db.minecraft.Vr().T(var1.bwu(), var1.bwv(), var1.bww());
         var1.L(var4);
      }

      return this.a(var1.bwq(), var1.bwr(), var1.bws(), var1.bwt(), var1.bwp(), var2, var3, false);
   }

   public boolean a(double var1, double var3, double var5, Xe var7, Xk var8, aFJ var9, int var10, boolean var11) {
      float var12 = (float)var9.bwk();
      float var13 = (float)var9.bwl();
      double var14 = var1;
      double var16 = var3;
      double var18 = var5;
      double var20 = var1;
      double var22 = var3;
      double var24 = var5;
      Xk var26 = null;
      Xk var27 = null;
      int var28 = (int)Math.ceil(Math.max(var12, var13) / 2.0F);
      byte var29 = 0;
      if (var29 == 1 || var29 == 3) {
         float var30 = var13;
         var13 = var12;
         var12 = var30;
      }

      switch (var7) {
         case DOWN:
         case UP:
            var14 = var1 - var12 / 2.0F;
            var18 = var5 - var13 / 2.0F;
            var20 = var14 + var12;
            var24 = var18 + var13;
            var26 = var8.M(-var28, 0, -var28);
            var27 = var8.M(var28, 0, var28);
            break;
         case WEST:
         case EAST:
            var18 = var5 - var12 / 2.0F;
            var16 = var3 - var13 / 2.0F;
            var22 = var16 + var13;
            var24 = var18 + var12;
            var26 = var8.M(0, -var28, -var28);
            var27 = var8.M(0, var28, var28);
            break;
         case NORTH:
         case SOUTH:
            var14 = var1 - var12 / 2.0F;
            var16 = var3 - var13 / 2.0F;
            var20 = var14 + var12;
            var22 = var16 + var13;
            var26 = var8.M(-var28, -var28, 0);
            var27 = var8.M(var28, var28, 0);
      }

      Wf var37 = db.ja;
      List var31 = this.a(var26, var27);
      if (var31.isEmpty()) {
         return false;
      } else {
         db.iW.aem();
         db.iW.adT();
         float var32 = 1.0F;
         if (var11) {
            var32 = 0.25F;
         }

         boolean var33 = false;
         if (db.getInstance().eY().Q(new aCU(var9.bru(), aNH.SPRAY, null))) {
            db.iW.color(1.0F, 1.0F, 1.0F, var32);
            db.iW.adZ();
            var37.a(7, Wf.a.POSITION_TEX);

            for (Xk var35 : var31) {
               boolean var36 = this.a(var37, var35, var14, var16, var18, var20, var22, var24, var12, var13, var7, var10 % 100, var29);
               if (var36) {
                  var33 = true;
               }
            }

            var37.RH();
            db.iW.adZ();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         return var33;
      }
   }

   private boolean a(
      Wf var1,
      Xk var2,
      double var3,
      double var5,
      double var7,
      double var9,
      double var11,
      double var13,
      double var15,
      double var17,
      Xe var19,
      int var20,
      int var21
   ) {
      double var22 = var2.getX();
      double var24 = var2.getY();
      double var26 = var2.getZ();
      double var28 = var2.getX() + 1.0;
      double var30 = var2.getY() + 1.0;
      double var32 = var2.getZ() + 1.0;
      if (var22 > var9 || var28 < var3) {
         return false;
      } else if (var24 > var11 || var30 < var5) {
         return false;
      } else if (!(var26 > var13) && !(var32 < var7)) {
         double var34 = Math.max(var22, var3);
         double var36 = Math.min(var28, var9);
         double var38 = Math.max(var24, var5);
         double var40 = Math.min(var30, var11);
         double var42 = Math.max(var26, var7);
         double var44 = Math.min(var32, var13);
         double var46 = Math.abs(var34 - var3);
         double var48 = Math.abs(var42 - var7);
         double var50 = Math.abs(var38 - var5);
         double var52 = Math.abs(var36 - var3);
         double var54 = Math.abs(var44 - var7);
         double var56 = Math.abs(var40 - var5);
         float var58 = 0.0F;
         float var59 = 0.0F;
         float var60 = 0.0F;
         float var61 = 0.0F;
         boolean var62 = var19.equals(Xe.NORTH) || var19.equals(Xe.UP) || var19.equals(Xe.EAST);
         if (var19.equals(Xe.WEST) || var19.equals(Xe.EAST)) {
            var58 = (float)(var48 / var15);
            var59 = (float)(var50 / var17);
            var60 = (float)(var54 / var15);
            var61 = (float)(var56 / var17);
         } else if (var19.equals(Xe.UP) || var19.equals(Xe.DOWN)) {
            var58 = (float)(var46 / var15);
            var59 = (float)(var48 / var17);
            var60 = (float)(var52 / var15);
            var61 = (float)(var54 / var17);
         } else if (var19.equals(Xe.NORTH) || var19.equals(Xe.SOUTH)) {
            if (var21 == 0 || var21 == 2) {
               var58 = (float)(var46 / var15);
               var59 = (float)(var50 / var17);
               var60 = (float)(var52 / var15);
               var61 = (float)(var56 / var17);
            } else if (var21 == 1) {
               var58 = (float)(var50 / var17);
               var59 = 1.0F - (float)(var52 / var15);
               var60 = (float)(var56 / var17);
               var61 = 1.0F - (float)(var46 / var15);
            } else if (var21 == 3) {
               var58 = (float)(var50 / var17);
               var59 = 1.0F - (float)(var46 / var15);
               var60 = (float)(var56 / var17);
               var61 = 1.0F - (float)(var46 / var15);
            }
         }

         if (var21 == 2) {
            var58 = 1.0F - var58;
            var60 = 1.0F - var60;
            var59 = 1.0F - var59;
            var61 = 1.0F - var61;
         }

         var59 = 1.0F - var59;
         var61 = 1.0F - var61;
         if (var62) {
            var58 = 1.0F - var58;
            var60 = 1.0F - var60;
         }

         var34 -= db.minecraft.getRenderManager().acs();
         var38 -= db.minecraft.getRenderManager().act();
         var42 -= db.minecraft.getRenderManager().acu();
         var36 -= db.minecraft.getRenderManager().acs();
         var40 -= db.minecraft.getRenderManager().act();
         var44 -= db.minecraft.getRenderManager().acu();
         aFM var63 = new aFM(var34, var36, var38, var40, var42, var44, var19, var58, var59, var60, var61, var21, var20);
         var63.a(var1);
         return true;
      } else {
         return false;
      }
   }
}
