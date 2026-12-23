package net.badlion.client.mods.render;
import mc.*;

import java.util.Random;
import net.badlion.a.XG;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.c;
import org.lwjgl.opengl.GL11;

@aBP
public class ItemPhysic extends c {
   private static final ave mc = ave.A();
   private static final Random random = new Random();

   public boolean doRender(bjf var1, pk var2, double var3, double var5, double var7) {
      uz var9 = (uz)var2;
      zx var10 = var9.l();
      if (var9.o() == 0) {
         return false;
      } else {
         random.setSeed(var10.b() == null ? 187L : zw.b(var10.b()) + var10.i());
         jy var11 = bmh.g;
         var1.a(var11);
         var1.d().a.b(var11).b(false, false);
         db.iW.aeo();
         db.iW.i(516, 0.1F);
         db.iW.adZ();
         avc.b();
         db.iW.n(770, 771, 1, 0);
         db.iW.aes();
         boq var12 = mc.ag().a().a(var10);
         int var13 = this.getModelCount(var10);
         boolean var14 = var12.c();
         boolean var15 = !mc.V() && var9.o() > 0 && (var14 || mc.af().g != null);
         double var16 = (System.nanoTime() - this.tick) / 2500000.0 * this.rotateSpeed.doubleValue();
         db.iW.s((float)var3, (float)var5, (float)var7);
         GL11.glRotatef(90.0F, 1.0F, 0.0F, 0.0F);
         GL11.glRotatef(var9.y, 0.0F, 0.0F, 1.0F);
         if (var14) {
            db.iW.z(0.0, -0.2, -0.08);
         } else if (var2.o.p(var2.c()).c() == afi.aH) {
            db.iW.z(0.0, 0.0, -0.14);
         } else {
            db.iW.z(0.0, 0.0, -0.04);
         }

         if (var15) {
            if (var14) {
               if (!var9.C) {
                  double var18 = var16 * 2.0;
                  Double var20 = this.getFluidDensity(var9, true);
                  if (var20 != null) {
                     var18 /= var20 / 1000.0 * 10.0;
                  }

                  var9.z = (float)(var9.z + var18);
               }
            } else if (!Double.isNaN(var9.s) && !Double.isNaN(var9.t) && !Double.isNaN(var9.u) && var9.o != null) {
               if (var9.C) {
                  var9.z = 0.0F;
               } else {
                  double var22 = var16 * 2.0;
                  Double var28 = this.getFluidDensity(var9, false);
                  if (var28 != null) {
                     var22 /= var28 / 1000.0 * 10.0;
                  }

                  var9.z = (float)(var9.z + var22);
               }
            }

            if (var14) {
               db.iW.z(0.0, 0.2, 0.0);
            }

            db.iW.A(var9.z, 1.0F, 0.0F, 0.0F);
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (!var14) {
            float var23 = -0.0F * (var13 - 1) * 0.5F;
            float var19 = -0.0F * (var13 - 1) * 0.5F;
            float var29 = -0.09375F * (var13 - 1) * 0.5F;
            db.iW.s(var23, var19, var29);
         }

         for (int var24 = 0; var24 < var13; var24++) {
            if (var14) {
               db.iW.aes();
               if (var24 > 0) {
                  float var25 = (random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var30 = (random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  float var21 = (random.nextFloat() * 2.0F - 1.0F) * 0.15F;
                  db.iW.s(var25, var30, var21);
               }

               float var26 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().u(var10.getBadlionItemStack());
               bfl.a(var26, var26, var26);
               var12.f().a(bgr.b.f);
               mc.ag().a(var10, var12);
               db.iW.aet();
            } else {
               db.iW.aes();
               float var27 = db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().v(var10.getBadlionItemStack());
               bfl.a(var27, var27, var27);
               var12.f().a(bgr.b.f);
               mc.ag().a(var10, var12);
               db.iW.aet();
               db.iW.s(0.0F, 0.0F, 0.05375F);
            }
         }

         db.iW.aet();
         db.iW.aep();
         db.iW.aea();
         var1.a(bmh.g);
         var1.d().a.b(var11).a();
         return true;
      }
   }

   private ahv getFluid(uz var1, boolean var2) {
      if (var1.o == null) {
         return null;
      } else {
         double var3 = var1.t + var1.aS();
         int var5 = XG.w(var1.s);
         int var6 = XG.w(XG.w(var3));
         if (var2) {
            var6--;
         }

         int var7 = XG.w(var1.u);
         cj var8 = new cj(var5, var6, var7);
         alz var9 = var1.o.p(var8);
         afh var10 = var9.c();
         if (var10 instanceof ahv) {
            ahv var11 = (ahv)var10;
            if (var2) {
               return var11;
            } else {
               double var12 = ahv.b((Integer)var9.b(ahv.b));
               if (var12 < 0.0) {
                  var12 *= -1.0;
                  if (var3 > var6 + (1.0 - var12)) {
                     return var11;
                  }
               } else if (var3 < var6 + var12) {
                  return var11;
               }

               return null;
            }
         } else {
            return null;
         }
      }
   }

   private Double getFluidDensity(uz var1, boolean var2) {
      ahv var3 = this.getFluid(var1, false);
      if (var3 == null) {
         if (var2) {
            var3 = this.getFluid(var1, true);
         }

         if (var3 == null) {
            return null;
         }
      }

      return var3 != afi.j && var3 != afi.i ? 3000.0 : 1000.0;
   }

   private int getModelCount(zx var1) {
      byte var2 = 1;
      if (var1.b > 48) {
         var2 = 5;
      } else if (var1.b > 32) {
         var2 = 4;
      } else if (var1.b > 16) {
         var2 = 3;
      } else if (var1.b > 1) {
         var2 = 2;
      }

      return var2;
   }
}
