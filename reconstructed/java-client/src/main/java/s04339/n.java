package net.badlion.a;
import mc.*;
import mc.adm;
import mc.afh;
import mc.alz;
import mc.aug;
import mc.cj;
import mc.pk;
import mc.pp;
import mc.uz;
import mc.vj;


import java.util.ArrayList;
import java.util.List;

public class n implements Ux {
   private final pk cf;

   public n(pk var1) {
      this.cf = var1;
   }

   @Override
   public Uw cz() {
      aug var1 = this.cf.aR();
      return new Uw(var1.a, var1.b, var1.c, var1.d, var1.e, var1.f);
   }

   @Override
   public void a(List<Uw> var1, Uw var2, Xk var3) {
      aug var4 = new aug(var2.minX, var2.minY, var2.minZ, var2.maxX, var2.maxY, var2.maxZ);
      cj var5 = new cj(var3.getX(), var3.getY(), var3.getZ());
      alz var6 = this.cf.o.p(var5);
      ArrayList<aug> var7 = new ArrayList();
      var6.c().a(this.cf.o, var5, var6, var4, var7, this.cf);

      for (aug var9 : var7) {
         var1.add(new Uw(var9.a, var9.b, var9.c, var9.d, var9.e, var9.f, true));
      }
   }

   @Override
   public void a(Uw var1, Xk var2, Uy var3) {
      aug var4 = new aug(var1.minX, var1.minY, var1.minZ, var1.maxX, var1.maxY, var1.maxZ);
      cj var5 = new cj(var2.getX(), var2.getY(), var2.getZ());
      alz var6 = this.cf.o.p(var5);
      ArrayList var7 = new ArrayList();
      var6.c().a(this.cf.o, var5, var6, var4, var7, this.cf);
      int var8 = 0;

      for (int var9 = var7.size(); var8 < var9; var8++) {
         aug var10 = (aug)var7.get(var8);
         var3.c(new Uw(var10.a, var10.b, var10.c, var10.d, var10.e, var10.f, true));
      }
   }

   @Override
   public void m(double var1, double var3, double var5) {
      this.cf.a(this.cf.aR().c(var1, var3, var5));
      this.cf.badlionResetPositionToBB();
   }

   @Override
   public void b(boolean var1, boolean var2, boolean var3) {
      this.cf.v = var1 ? 0.0 : this.cf.v;
      this.cf.w = var2 ? 0.0 : this.cf.w;
      this.cf.x = var3 ? 0.0 : this.cf.x;
   }

   public static boolean v(pk var0) {
      return var0 instanceof pp || var0 instanceof vj || var0 instanceof uz || var0 instanceof beb;
   }
}
