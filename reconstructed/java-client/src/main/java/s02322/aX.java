package net.badlion.a;

import mc.bfd;
import mc.pk;
import mc.*;
import mc.adm;
import mc.afh;
import mc.afi;
import mc.ave;
import mc.jy;


import javax.annotation.Nonnull;

public class aX extends beb {
   private static final jy fp = new jy("blc/textures/particles/blood.png");
   private final aCN modColor;

   public aX(adm var1, double var2, double var4, double var6, double var8, double var10, double var12, aCN var14) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.modColor = var14;
      this.i = afi.cn.I;
      this.h /= 2.0F;
      this.d /= 6.0F;
      this.e /= 6.0F;
   }

   @Override
   public void a(@Nonnull bfd var1, @Nonnull pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      ave.A().P().a(fp);
      this.ar = this.modColor.bqZ();
      this.as = this.modColor.bra();
      this.at = this.modColor.brb();
      this.au = this.modColor.getAlpha();
      float var9 = this.d;
      float var10 = var9 + 0.5F;
      float var11 = this.e;
      float var12 = var11 + 0.5F;
      float var13 = 0.1F * this.h;
      float var14 = (float)(this.p + (this.s - this.p) * var3 - beb.aw);
      float var15 = (float)(this.q + (this.t - this.q) * var3 - beb.ax);
      float var16 = (float)(this.r + (this.u - this.r) * var3 - beb.ay);
      int var17 = this.b(var3);
      int var18 = var17 >> 16 & 65535;
      int var19 = var17 & 65535;
      var1.b((double)(var14 - var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 - var6 * var13 - var8 * var13))
         .a((double)var9, (double)var12)
         .a(this.ar, this.as, this.at, this.au)
         .a(var18, var19)
         .d();
      var1.b((double)(var14 - var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 - var6 * var13 + var8 * var13))
         .a((double)var9, (double)var11)
         .a(this.ar, this.as, this.at, this.au)
         .a(var18, var19)
         .d();
      var1.b((double)(var14 + var4 * var13 + var7 * var13), (double)(var15 + var5 * var13), (double)(var16 + var6 * var13 + var8 * var13))
         .a((double)var10, (double)var11)
         .a(this.ar, this.as, this.at, this.au)
         .a(var18, var19)
         .d();
      var1.b((double)(var14 + var4 * var13 - var7 * var13), (double)(var15 - var5 * var13), (double)(var16 + var6 * var13 - var8 * var13))
         .a((double)var10, (double)var12)
         .a(this.ar, this.as, this.at, this.au)
         .a(var18, var19)
         .d();
      bfx.a().b();
      var1.a(7, bms.d);
   }

   @Override
   public int a() {
      return 2;
   }
}
