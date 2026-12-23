package net.badlion.a;
import mc.*;

import org.joml.Vector4dc;

public class akZ extends akX {
   private long buj = -1L;
   private akY buk = null;

   public akZ(akV var1) {
      super("Boss", var1);
   }

   @Override
   public void h(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      akY var11 = this.d(var1, var2);
      if (var11 != null) {
         alB var12 = var2.aKV();
         if (var12 != null) {
            double var13 = Math.min(var11.widthInWorld, var11.heightInWorld);
            if (var11.renderSize != null) {
               var13 = Math.min(var13, var11.renderSize);
            }

            double var15 = var11.renderSize == null ? var11.widthInWorld : var11.renderSize;
            double var17 = (double)var11.getTextureWidth() / var11.widthInWorld * var15;
            double var19 = (double)var11.getTextureHeight() / var11.heightInWorld * var15;
            double var21 = Math.min(var17, var19);
            double var23 = (100.0 - 2.0 * var1.aKz()) / var21;
            double var25 = (var12.aLm().aMa() - var11.topLeft.x()) / var13 * (100.0 - 2.0 * var1.aKz()) - (100.0 - 2.0 * var1.aKz()) / 2.0;
            double var27 = (var12.aLm().aMb() - var11.topLeft.y()) / var13 * (100.0 - 2.0 * var1.aKz()) - (100.0 - 2.0 * var1.aKz()) / 2.0;
            var25 = XG.E(var25, 0.0, Math.max(0.0, var11.getTextureWidth() * var23 - (100.0 - 2.0 * var1.aKz())));
            var27 = XG.E(var27, 0.0, Math.max(0.0, var11.getTextureHeight() * var23 - (100.0 - 2.0 * var1.aKz())));
            db.iW.aes();
            double var29 = (var12.aLm().aMa() - var11.topLeft.x()) / var13 * (100.0 - 2.0 * var1.aKz()) - var25;
            double var31 = (var12.aLm().aMb() - var11.topLeft.y()) / var13 * (100.0 - 2.0 * var1.aKz()) - var27;
            Vector4dc var33 = this.a(var1, var2, var3, var5, var7, var9, var29, var31);
            var3 = var33.x();
            var5 = var33.y();
            var7 = var33.z();
            var9 = var33.w();
            db.minecraft.UM().q(var11.getImage());
            this.bsC
               .a(
                  var3 + var1.aKz() - var25,
                  var5 + var1.aKz() - var27,
                  (float)(var11.getTextureWidth() * var23),
                  (float)(var11.getTextureHeight() * var23),
                  0.0F,
                  0.0F,
                  (float)var11.getTextureWidth(),
                  (float)var11.getTextureHeight(),
                  (float)var11.getTextureWidth(),
                  (float)var11.getTextureHeight()
               );
            double var34 = Double.POSITIVE_INFINITY;
            this.bsC.a(null);
            if (var1.aKE()) {
               for (alB var37 : var2.aKO()) {
                  if (!var37.lb()) {
                     double var38 = (var37.aLm().aMa() - var11.topLeft.x()) / var13 * (100.0 - 2.0 * var1.aKz()) - var25;
                     double var40 = (var37.aLm().aMb() - var11.topLeft.y()) / var13 * (100.0 - 2.0 * var1.aKz()) - var27;
                     double var42 = Math.pow(var38 + var3 - var7, 2.0) + Math.pow(var40 + var5 - var9, 2.0);
                     if (var42 < var34) {
                        var34 = var42;
                        this.bsC.a(var37);
                     }
                  }
               }
            }

            for (alB var52 : var2.aKO()) {
               double var54 = (var52.aLm().aMa() - var11.topLeft.x()) / var13 * (100.0 - 2.0 * var1.aKz()) - var25;
               double var55 = (var52.aLm().aMb() - var11.topLeft.y()) / var13 * (100.0 - 2.0 * var1.aKz()) - var27;
               var52.a(var1, var54 + var3, var55 + var5, this.bsC, true);
               double var56 = Math.pow(var29 - var7 + var3, 2.0) + Math.pow(var31 - var9 + var5, 2.0);
               if (var56 < var12.aLr()) {
                  this.bsC.ad(var12.aKl());
               }
            }

            alB var51 = this.bsC.aKo();
            if (var51 != null) {
               double var53 = (var51.aLm().aMa() - var11.topLeft.x()) / var13 * (100.0 - 2.0 * var1.aKz()) - var25;
               double var39 = (var51.aLm().aMb() - var11.topLeft.y()) / var13 * (100.0 - 2.0 * var1.aKz()) - var27;
               var51.a(var1, var53 + var3, var39 + var5, this.bsC, true, true);
            }

            db.iW.aet();
         }
      }
   }

   @Override
   public void c(alj var1, alw var2, double var3, double var5, double var7, double var9) {
   }

   @Override
   public boolean b(alj var1, alw var2) {
      return this.d(var1, var2) != null;
   }

   public akY d(alj var1, alw var2) {
      long var3 = System.currentTimeMillis();
      if (var3 - this.buj < 100L) {
         return this.buk;
      } else {
         this.buj = var3;
         alB var5 = var2.aKV();
         if (var5 == null) {
            this.buk = null;
            return null;
         } else {
            for (akY var9 : akY.values()) {
               if (var9.dungeonFloor == var2.aKZ()
                  && var9.topLeftBound.x() <= var5.aLm().aMa()
                  && var9.topLeftBound.y() <= var5.aLo()
                  && var9.topLeftBound.z() <= var5.aLm().aMb()
                  && var9.bottomRightBound.x() >= var5.aLm().aMa()
                  && var9.bottomRightBound.y() >= var5.aLo()
                  && var9.bottomRightBound.z() >= var5.aLm().aMb()) {
                  this.buk = var9;
                  return var9;
               }
            }

            this.buk = null;
            return null;
         }
      }
   }
}
