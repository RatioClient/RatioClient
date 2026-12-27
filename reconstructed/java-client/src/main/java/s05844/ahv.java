package mc;
import java.util.Random;
import net.badlion.a.XG;
import net.badlion.a.aQG;
import net.badlion.client.Wrapper;

public abstract class ahv extends afh {
   public static final amn b = amn.a("level", 0, 15);

   protected ahv(arm var1) {
      super(var1);
      this.j(this.M.b().a(b, 0));
      this.a(0.0F, 0.0F, 0.0F, 1.0F, 1.0F, 1.0F);
      this.a(true);
   }

   @Override
   public boolean b(adq var1, cj var2) {
      return this.J != arm.i;
   }

   @Override
   public int a(adq var1, cj var2, int var3) {
      return this.J == arm.h ? aea.c(var1, var2) : 16777215;
   }

   public static float b(int var0) {
      if (var0 >= 8) {
         var0 = 0;
      }

      return (var0 + 1) / 9.0F;
   }

   protected int getLevel(adm var1, int var2, int var3, int var4) {
      alz var5 = var1.getBlockState(var2, var3, var4);
      return var5.c().t() == this.J ? (Integer)var5.b(b) : -1;
   }

   protected int e(adq var1, cj var2) {
      return var1.p(var2).c().t() == this.J ? (Integer)var1.p(var2).b(b) : -1;
   }

   protected int getEffectiveFlowDecay(adm var1, int var2, int var3, int var4) {
      int var5 = this.getLevel(var1, var2, var3, var4);
      return var5 >= 8 ? 0 : var5;
   }

   protected int f(adq var1, cj var2) {
      int var3 = this.e(var1, var2);
      return var3 >= 8 ? 0 : var3;
   }

   @Override
   public boolean d() {
      return false;
   }

   @Override
   public boolean c() {
      return false;
   }

   @Override
   public boolean a(alz var1, boolean var2) {
      return var2 && (Integer)var1.b(b) == 0;
   }

   @Override
   public boolean b(adq var1, cj var2, cq var3) {
      arm var4 = var1.p(var2).c().t();
      return var4 == this.J ? false : (var3 == cq.b ? true : (var4 == arm.w ? false : super.b(var1, var2, var3)));
   }

   @Override
   public boolean a(adq var1, cj var2, cq var3) {
      return var1.p(var2).c().t() == this.J ? false : (var3 == cq.b ? true : super.a(var1, var2, var3));
   }

   public boolean g(adq var1, cj var2) {
      cj.a var3 = aQG.av(0, 0, 0);
      int var4 = var2.n();
      int var5 = var2.o();
      int var6 = var2.p();

      for (int var7 = -1; var7 <= 1; var7++) {
         for (int var8 = -1; var8 <= 1; var8++) {
            alz var9 = var1.p(var3.c(var4 + var7, var5, var6 + var8));
            afh var10 = var9.c();
            arm var11 = var10.t();
            if (var11 != this.J && !var10.o()) {
               return true;
            }
         }
      }

      return false;
   }

   @Override
   public aug a(adm var1, cj var2, alz var3) {
      return null;
   }

   @Override
   public int b() {
      return 1;
   }

   @Override
   public zw a(alz var1, Random var2, int var3) {
      return null;
   }

   @Override
   public int a(Random var1) {
      return 0;
   }

   protected aui h(adq var1, cj var2) {
      aui var3 = new aui(0.0, 0.0, 0.0);
      int var4 = this.f(var1, var2);

      for (cq var6 : cqPlaneHelper.a()) {
         cj var7 = var2.a(var6);
         int var8 = this.f(var1, var7);
         if (var8 < 0) {
            if (!var1.p(var7).c().t().c()) {
               var8 = this.f(var1, var7.b());
               if (var8 >= 0) {
                  int var9 = var8 - (var4 - 8);
                  var3 = var3.addThis((var7.n() - var2.n()) * var9, (var7.o() - var2.o()) * var9, (var7.p() - var2.p()) * var9);
               }
            }
         } else if (var8 >= 0) {
            int var14 = var8 - var4;
            var3 = var3.addThis((var7.n() - var2.n()) * var14, (var7.o() - var2.o()) * var14, (var7.p() - var2.p()) * var14);
         }
      }

      if ((Integer)var1.p(var2).b(b) >= 8) {
         for (cq var11 : cqPlaneHelper.a()) {
            cj var12 = var2.a(var11);
            if (this.b(var1, var12, var11) || this.b(var1, var12.a(), var11)) {
               var3 = var3.normalizeThis().addThis(0.0, -6.0, 0.0);
               break;
            }
         }
      }

      return var3.normalizeThis();
   }

   protected void modifyFlowVector(adm var1, cj var2, aui var3) {
      int var4 = var2.n();
      int var5 = var2.o();
      int var6 = var2.p();
      double var7 = 0.0;
      double var9 = 0.0;
      double var11 = 0.0;
      int var13 = this.getEffectiveFlowDecay(var1, var4, var5, var6);

      for (cq var17 : cqPlaneHelper.b()) {
         int var18 = var4 + var17.g();
         int var19 = var5 + var17.h();
         int var20 = var6 + var17.i();
         int var21 = this.getEffectiveFlowDecay(var1, var18, var19, var20);
         if (var21 < 0) {
            if (!var1.getBlockState(var18, var19, var20).c().t().c()) {
               var21 = this.getEffectiveFlowDecay(var1, var18, var19 - 1, var20);
               if (var21 >= 0) {
                  int var22 = var21 - (var13 - 8);
                  var7 += (var18 - var2.n()) * var22;
                  var9 += (var19 - var2.o()) * var22;
                  var11 += (var20 - var2.p()) * var22;
               }
            }
         } else if (var21 >= 0) {
            int var38 = var21 - var13;
            var7 += (var18 - var2.n()) * var38;
            var9 += (var19 - var2.o()) * var38;
            var11 += (var20 - var2.p()) * var38;
         }
      }

      if ((Integer)var1.p(var2).b(b) >= 8) {
         cj.a var28 = aQG.av(0, 0, 0);

         for (cq var33 : cqPlaneHelper.b()) {
            int var34 = var4 + var33.g();
            int var35 = var5 + var33.h();
            int var37 = var6 + var33.i();
            var28.c(var34, var35, var37);
            if (this.b(var1, var28, var33) || this.b(var1, var28.c(var34, var35 + 1, var37), var33)) {
               double var39 = XG.length(var7, var9, var11);
               if (var39 < 1.0E-4) {
                  var7 = 0.0;
                  var9 = 0.0;
                  var11 = 0.0;
               } else {
                  var7 /= var39;
                  var9 /= var39;
                  var11 /= var39;
               }

               var9 -= 6.0;
               break;
            }
         }
      }

      double var29 = XG.length(var7, var9, var11);
      if (var29 < 1.0E-4) {
         var7 = 0.0;
         var9 = 0.0;
         var11 = 0.0;
      } else {
         var7 /= var29;
         var9 /= var29;
         var11 /= var29;
      }

      var3.a += var7;
      var3.b += var9;
      var3.c += var11;
   }

   @Override
   public aui a(adm var1, cj var2, pk var3, aui var4) {
      this.modifyFlowVector(var1, var2, var4);
      return var4;
   }

   @Override
   public int a(adm var1) {
      return this.J == arm.h ? 5 : (this.J == arm.i ? (var1.t.o() ? 10 : 30) : 0);
   }

   @Override
   public int c(adq var1, cj var2) {
      int var3 = var1.b(var2, 0);
      int var4 = var1.b(var2.a(), 0);
      int var5 = var3 & 0xFF;
      int var6 = var4 & 0xFF;
      int var7 = var3 >> 16 & 0xFF;
      int var8 = var4 >> 16 & 0xFF;
      return (var5 > var6 ? var5 : var6) | (var7 > var8 ? var7 : var8) << 16;
   }

   @Override
   public adf m() {
      return this.J == arm.h ? adf.d : adf.a;
   }

   @Override
   public void c(adm var1, cj var2, alz var3, Random var4) {
      double var5 = var2.n();
      double var7 = var2.o();
      double var9 = var2.p();
      if (this.J == arm.h) {
         int var11 = (Integer)var3.b(b);
         if (var11 > 0 && var11 < 8) {
            if (var4.nextInt(64) == 0) {
               var1.a(var5 + 0.5, var7 + 0.5, var9 + 0.5, "liquid.water", var4.nextFloat() * 0.25F + 0.75F, var4.nextFloat() * 1.0F + 0.5F, false);
            }
         } else if (var4.nextInt(10) == 0) {
            var1.a(cy.h, var5 + var4.nextFloat(), var7 + var4.nextFloat(), var9 + var4.nextFloat(), 0.0, 0.0, 0.0);
         }
      }

      if (this.J == arm.i && var1.p(var2.a()).c().t() == arm.a && !var1.p(var2.a()).c().c()) {
         if (!Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getDisableLavaParticles().booleanValue() && var4.nextInt(100) == 0) {
            double var18 = var5 + var4.nextFloat();
            double var13 = var7 + this.F;
            double var15 = var9 + var4.nextFloat();
            var1.a(cy.B, var18, var13, var15, 0.0, 0.0, 0.0);
            var1.a(var18, var13, var15, "liquid.lavapop", 0.2F + var4.nextFloat() * 0.2F, 0.9F + var4.nextFloat() * 0.15F, false);
         }

         if (var4.nextInt(200) == 0) {
            var1.a(var5, var7, var9, "liquid.lava", 0.2F + var4.nextFloat() * 0.2F, 0.9F + var4.nextFloat() * 0.15F, false);
         }
      }

      if (var4.nextInt(10) == 0 && adm.a(var1, var2.b())) {
         arm var19 = var1.p(var2.c(2)).c().t();
         if (!var19.c() && !var19.d()) {
            double var12 = var5 + var4.nextFloat();
            double var14 = var7 - 1.05;
            double var16 = var9 + var4.nextFloat();
            if (this.J == arm.h) {
               var1.a(cy.s, var12, var14, var16, 0.0, 0.0, 0.0);
            } else {
               var1.a(cy.t, var12, var14, var16, 0.0, 0.0, 0.0);
            }
         }
      }
   }

   public static double a(adq var0, cj var1, arm var2) {
      aui var3 = a(var2).h(var0, var1);
      return var3.a == 0.0 && var3.c == 0.0 ? -1000.0 : ns.b(var3.c, var3.a) - (Math.PI / 2);
   }

   @Override
   public void c(adm var1, cj var2, alz var3) {
      this.e(var1, var2, var3);
   }

   @Override
   public void a(adm var1, cj var2, alz var3, afh var4) {
      this.e(var1, var2, var3);
   }

   public boolean e(adm var1, cj var2, alz var3) {
      if (this.J == arm.i) {
         boolean var4 = false;

         for (cq var8 : cq.values()) {
            if (var8 != cq.a && var1.p(var2.a(var8)).c().t() == arm.h) {
               var4 = true;
               break;
            }
         }

         if (var4) {
            Integer var9 = (Integer)var3.b(b);
            if (var9 == 0) {
               var1.a(var2, afi.Z.Q());
               this.e(var1, var2);
               return true;
            }

            if (var9 <= 4) {
               var1.a(var2, afi.e.Q());
               this.e(var1, var2);
               return true;
            }
         }
      }

      return false;
   }

   protected void e(adm var1, cj var2) {
      double var3 = var2.n();
      double var5 = var2.o();
      double var7 = var2.p();
      var1.a(var3 + 0.5, var5 + 0.5, var7 + 0.5, "random.fizz", 0.5F, 2.6F + (var1.s.nextFloat() - var1.s.nextFloat()) * 0.8F);

      for (int var9 = 0; var9 < 8; var9++) {
         var1.a(cy.m, var3 + Math.random(), var5 + 1.2, var7 + Math.random(), 0.0, 0.0, 0.0);
      }
   }

   @Override
   public alz a(int var1) {
      return this.Q().a(b, var1);
   }

   @Override
   public int c(alz var1) {
      return (Integer)var1.b(b);
   }

   @Override
   protected ama e() {
      return new ama(this, b);
   }

   public static agl a(arm var0) {
      if (var0 == arm.h) {
         return afi.i;
      } else if (var0 == arm.i) {
         return afi.k;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }

   public static ajw b(arm var0) {
      if (var0 == arm.h) {
         return afi.j;
      } else if (var0 == arm.i) {
         return afi.l;
      } else {
         throw new IllegalArgumentException("Invalid material");
      }
   }
}
