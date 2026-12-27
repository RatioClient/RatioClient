package net.badlion.clientcommon.mods.render;
import mc.*;


import net.badlion.a.MT;
import net.badlion.a.aCN;
import net.badlion.a.gc;
import org.apache.commons.lang3.mutable.MutableInt;

class bN implements gc.a {
   private final bF cdg;
   private final boolean cdd;
   private final int cdh;
   private final boolean cdi;
   private final boolean cdj;
   private final MutableInt[] cdk;
   private final int[] cdl;
   bN(bF var1, boolean var2, int var3, boolean var4, boolean var5, MutableInt[] var6, int[] var7) {
      this.cdg = var1;
      this.cdd = var2;
      this.cdh = var3;
      this.cdi = var4;
      this.cdj = var5;
      this.cdk = var6;
      this.cdl = var7;
   }

   @Override
   public int a(String var1, int var2, aCN var3) {
      if (var1 != null) {
         if (this.cdd) {
            boolean var10 = this.cdg.bfF();
            float var5 = 2.0F * (float)this.cdg.getScaleY();
            float var6 = 11.0F * var5;
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScalef(1.0F / var5, 1.0F / var5, 1.0F);
            if (var10) {
               float var7 = var6;
               var6 = 240.0F;
               float var8 = var5 * 11.0F / var6;
               var5 = var5 / var7 * var6;
               net.badlion.clientcommon.util.aF.glPushMatrix();
               net.badlion.clientcommon.util.aF.glScalef(var8, var8, 1.0F);
            }

            float var11 = (int)(net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, (this.cdh + var2) * var5, 0.0F, var6, var1, var3, this.cdi) / var5);
            var11 -= this.cdh + var2;
            if (var10) {
               net.badlion.clientcommon.util.aF.glPopMatrix();
            }

            net.badlion.clientcommon.util.aF.glPopMatrix();
            return (int)var11;
         } else if (!this.cdj) {
            int var9 = net.badlion.a.db.minecraft.UO().cq(var1);
            net.badlion.a.db.jn.a(this.cdk[this.cdl[0]++], var1, this.cdh + var2, 2, var3, this.cdi);
            return var9;
         } else {
            int var4 = net.badlion.a.db.minecraft.UO().cq(var1);
            net.badlion.a.db.minecraft.UO().a(var1, this.cdh + var2, 2, var3, this.cdi, false);
            return var4;
         }
      } else {
         return 0;
      }
   }
}
