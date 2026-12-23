package net.badlion.a;
import mc.*;

public class v extends beb {
   public static bct cV;
   public static bct cW;
   public static bct cX;
   protected int color;

   public v(adm var1, double var2, double var4, double var6, double var8) {
      super(var1, var2, var4, var6);
      this.i = 0.5F;
      this.g = 20 + this.V.nextInt(10);
      this.v = this.V.nextFloat() * 0.05F;
      this.x = this.V.nextFloat() * 0.05F;
      this.w = var8 == 0.0 ? var8 : this.V.nextDouble() * 0.1F + var8;
      if (cV == null) {
         w var10 = new w(this);
         var10.t = 64;
         var10.u = 64;
         cV = new bct(var10, 0, 2);
         cV.a(-0.5F, -0.5F, 0.5F, 1, 1, 1);
         cW = new bct(var10, 0, 4);
         cW.a(-0.5F, -0.5F, 0.5F, 1, 1, 1);
         cX = new bct(var10, 0, 6);
         cX.a(-0.5F, -0.5F, 0.5F, 1, 1, 1);
      }

      this.color = this.V.nextInt(2);
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (float)(this.p + (this.s - this.p) * var3 - beb.aw);
      float var10 = (float)(this.q + (this.t - this.q) * var3 - beb.ax);
      float var11 = (float)(this.r + (this.u - this.r) * var3 - beb.ay);
      int var12 = this.g - this.f;
      float var13 = 0.75F * (var12 < 5 ? var12 / 5.0F : 1.0F);
      bct var14 = cV;
      if (this.color == 1) {
         var14 = cW;
      } else if (this.color == 2) {
         var14 = cX;
      }

      ave.A().P().a(net.badlion.a.x.cZ);
      int var15 = var2.b(var3);
      if (var2.at()) {
         var15 = 15728880;
      }

      int var16 = var15 % 65536;
      int var17 = var15 / 65536;
      bfl.g(bqs.r);
      bqs.a(bqs.r, var16, var17);
      bfl.g(bqs.q);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.E();
      bfl.b(var9, var10, var11);
      bfl.a(var13, var13, var13);
      avc.b();
      var14.a(0.0625F);
      avc.a();
      bfl.F();
   }

   @Override
   public int a() {
      return 3;
   }
}
