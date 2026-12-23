package net.badlion.a;
import mc.*;

public class u extends beb {
   public static final jy cT = new jy("blc/textures/slideout/emotes/mc-particles.png");
   private int cU = 8;

   public u(adm var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      super(var1, var2, var4, var6, var8, var10, var12);
      this.v = var8;
      this.w = var10;
      this.x = var12;
      this.h *= 0.75F;
      this.g = 60 + this.V.nextInt(12);
      this.b = 0;
      this.c = 11;
   }

   @Override
   public void a(bfd var1, pk var2, float var3, float var4, float var5, float var6, float var7, float var8) {
      ave.A().P().a(cT);
      if (var1 != null) {
         super.a(var1, var2, var3, var4, var5, var6, var7, var8);
      }
   }

   @Override
   public void t_() {
      super.t_();
      this.b = this.cU - 1 - this.f * this.cU / this.g;
   }

   @Override
   public int a() {
      return 2;
   }
}
