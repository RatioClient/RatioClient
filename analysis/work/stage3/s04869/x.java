package net.badlion.a;
import mc.*;

public class x extends beb {
   public static final jy cZ = new jy("blc/textures/slideout/emotes/particles.png");
   public static bct da;

   public x(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6);
      this.i = 0.5F;
      this.g = 20 + this.V.nextInt(10);
      this.v = var8;
      this.x = var10;
      this.w = var12;
      if (da == null) {
         y var14 = new y(this);
         var14.t = 64;
         var14.u = 64;
         da = new bct(var14, 0, 0);
         da.a(-0.5F, -0.5F, 0.5F, 1, 1, 1);
      }
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      float var9 = (float)(this.p + (this.s - this.p) * var3 - beb.aw);
      float var10 = (float)(this.q + (this.t - this.q) * var3 - beb.ax);
      float var11 = (float)(this.r + (this.u - this.r) * var3 - beb.ay);
      int var12 = this.g - this.f;
      float var13 = 0.5F * (var12 < 5 ? var12 / 5.0F : 1.0F);
      ave.A().P().a(cZ);
      int var14 = var2.b(var3);
      if (var2.at()) {
         var14 = 15728880;
      }

      int var15 = var14 % 65536;
      int var16 = var14 / 65536;
      bfl.g(bqs.r);
      bqs.a(bqs.r, var15, var16);
      bfl.g(bqs.q);
      bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
      bfl.E();
      bfl.b(var9, var10, var11);
      bfl.a(var13, var13, var13);
      avc.b();
      da.a(0.0625F);
      avc.a();
      bfl.F();
   }

   @Override
   public int a() {
      return 3;
   }
}
