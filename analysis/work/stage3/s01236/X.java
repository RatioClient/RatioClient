package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;
import org.joml.Vector3f;

public class X {
   private static final Matrix4f dv = new Matrix4f();
   private static final Vector3f eb = new Vector3f();
   private static X ec;
   bfx ed = new bfx(10000);
   bfx ee = new bfx(10000);
   biu ef = ave.A().af();
   int[] eg = new int[24];
   int[] eh = new int[20];

   public X() {
      this.ed.c().a(7, bms.i);
      this.ee.c().a(7, bms.g);
   }

   public void a(pk var1, double var2, double var4, double var6, float var8, biv<?> var9) {
      if (this.ef.g != null) {
         if (this.ef.g.W && var9.c > 0.0F && !var1.ax() && this.ef.a()) {
            double var10 = this.ef.b(var1.s, var1.t, var1.u);
            float var12 = (float)((1.0 - var10 / 256.0) * var9.d);
            if (var12 > 0.0F) {
               this.a(var1, var2, var4, var6, var12, var8, var9);
            }
         }

         if (var1.aJ() && (!(var1 instanceof wn) || !((wn)var1).v())) {
            this.b(var1, var2, var4, var6);
         }
      }
   }

   private void a(pk var1, double var2, double var4, double var6, float var8, float var9, biv<?> var10) {
      if (!db.getInstance().fC().ayv() || var1.F() != -100 && !var1.equals(ave.A().ac())) {
         adm var11 = this.ef.b;
         float var12 = var10.c;
         if (var1 instanceof ps) {
            ps var13 = (ps)var1;
            var12 *= var13.bT();
            if (var13.j_()) {
               var12 *= 0.5F;
            }
         }

         if (ais.s(var1.getBadlionEntity())) {
            float var36 = ais.t(var1.getBadlionEntity());
            var12 *= var36;
         }

         double var37 = var1.P + (var1.s - var1.P) * var9;
         double var15 = var1.Q + (var1.t - var1.Q) * var9;
         double var17 = var1.R + (var1.u - var1.R) * var9;
         int var19 = ns.c(var37 - var12);
         int var20 = ns.c(var37 + var12);
         int var21 = ns.c(var15 - var12);
         int var22 = ns.c(var15);
         int var23 = ns.c(var17 - var12);
         int var24 = ns.c(var17 + var12);
         double var25 = var2 - var37;
         double var27 = var4 - var15;
         double var29 = var6 - var17;

         for (int var31 = var23; var31 <= var24; var31++) {
            for (int var32 = var21; var32 <= var22; var32++) {
               for (int var33 = var19; var33 <= var20; var33++) {
                  afh var34 = var11.getBlockState(var33, var32 - 1, var31).c();
                  int var35;
                  if (var34.b() != -1 && (var35 = var11.getLightFromNeighbors(var33, var32, var31)) > 3) {
                     this.a(var34, var2, var4, var6, var33, var32, var31, var8, var12, var25, var27, var29, var35);
                  }
               }
            }
         }
      }
   }

   private void a(
      afh var1,
      double var2,
      double var4,
      double var6,
      int var8,
      int var9,
      int var10,
      float var11,
      float var12,
      double var13,
      double var15,
      double var17,
      int var19
   ) {
      if (var1.d()) {
         float var20 = this.ef.b.t.p()[var19];
         double var21 = (var11 - (var4 - (var9 + var15)) / 2.0) * 0.5 * var20;
         if (var21 >= 0.0) {
            if (var21 > 1.0) {
               var21 = 1.0;
            }

            bfd var23 = this.ed.c();
            double var24 = var8 + var1.B() + var13;
            double var26 = var8 + var1.C() + var13;
            double var28 = var9 + var1.D() + var15 + 0.015625;
            double var30 = var10 + var1.F() + var17;
            double var32 = var10 + var1.G() + var17;
            float var34 = (float)((var2 - var24) / 2.0 / var12 + 0.5);
            float var35 = (float)((var2 - var26) / 2.0 / var12 + 0.5);
            float var36 = (float)((var6 - var30) / 2.0 / var12 + 0.5);
            float var37 = (float)((var6 - var32) / 2.0 / var12 + 0.5);
            int var38 = (int)(var21 * 255.0);
            int var39 = aJv.cJG ? var38 << 24 | 16777215 : var38 & 0xFF | -256;
            int[] var40 = this.eg;
            var40[0] = Float.floatToIntBits((float)var24);
            var40[1] = Float.floatToIntBits((float)var28);
            var40[2] = Float.floatToIntBits((float)var30);
            var40[3] = Float.floatToIntBits(var34);
            var40[4] = Float.floatToIntBits(var36);
            var40[5] = var39;
            var40[6] = Float.floatToIntBits((float)var24);
            var40[7] = Float.floatToIntBits((float)var28);
            var40[8] = Float.floatToIntBits((float)var32);
            var40[9] = Float.floatToIntBits(var34);
            var40[10] = Float.floatToIntBits(var37);
            var40[11] = var39;
            var40[12] = Float.floatToIntBits((float)var26);
            var40[13] = Float.floatToIntBits((float)var28);
            var40[14] = Float.floatToIntBits((float)var32);
            var40[15] = Float.floatToIntBits(var35);
            var40[16] = Float.floatToIntBits(var37);
            var40[17] = var39;
            var40[18] = Float.floatToIntBits((float)var26);
            var40[19] = Float.floatToIntBits((float)var28);
            var40[20] = Float.floatToIntBits((float)var30);
            var40[21] = Float.floatToIntBits(var35);
            var40[22] = Float.floatToIntBits(var36);
            var40[23] = var39;
            var23.a(var40);
         }
      }
   }

   private void b(pk var1, double var2, double var4, double var6) {
      if (!db.getInstance().fC().ayv() || var1.F() != -100 && !var1.equals(ave.A().ac())) {
         bmh var8 = ave.A().T();
         bmi var9 = var8.a("minecraft:blocks/fire_layer_0");
         bmi var10 = var8.a("minecraft:blocks/fire_layer_1");
         Matrix4f var11 = dv;
         Vector3f var12 = eb;
         int[] var13 = this.eh;
         var11.identity();
         if (ais.s(var1.getBadlionEntity())) {
            float var14 = ais.t(var1.getBadlionEntity());
            var11.scale(var14, var14, var14);
         }

         var11.translate((float)var2, (float)var4, (float)var6);
         float var28 = var1.J * 1.4F;
         var11.scale(var28, var28, var28);
         bfd var15 = this.ee.c();
         float var16 = 0.5F;
         float var17 = 0.0F;
         float var18 = var1.K / var28;
         float var19 = (float)(var1.t - var1.aR().b);
         var11.rotate((float)Math.toRadians(-this.ef.e), 0.0F, 1.0F, 0.0F);
         var11.translate(0.0F, 0.0F, -0.3F + (int)var18 * 0.02F);
         float var20 = 0.0F;

         for (int var21 = 0; var18 > 0.0F; var21++) {
            bmi var22 = var21 % 2 == 0 ? var9 : var10;
            float var23 = var22.e();
            float var24 = var22.g();
            float var25 = var22.f();
            float var26 = var22.h();
            if (var21 / 2 % 2 == 0) {
               float var27 = var25;
               var25 = var23;
               var23 = var27;
            }

            var11.transformPosition(var16 - var17, 0.0F - var19, var20, var12);
            var13[0] = Float.floatToIntBits(var12.x);
            var13[1] = Float.floatToIntBits(var12.y);
            var13[2] = Float.floatToIntBits(var12.z);
            var13[3] = Float.floatToIntBits(var25);
            var13[4] = Float.floatToIntBits(var26);
            var11.transformPosition(-var16 - var17, 0.0F - var19, var20, var12);
            var13[5] = Float.floatToIntBits(var12.x);
            var13[6] = Float.floatToIntBits(var12.y);
            var13[7] = Float.floatToIntBits(var12.z);
            var13[8] = Float.floatToIntBits(var23);
            var13[9] = Float.floatToIntBits(var26);
            var11.transformPosition(-var16 - var17, 1.4F - var19, var20, var12);
            var13[10] = Float.floatToIntBits(var12.x);
            var13[11] = Float.floatToIntBits(var12.y);
            var13[12] = Float.floatToIntBits(var12.z);
            var13[13] = Float.floatToIntBits(var23);
            var13[14] = Float.floatToIntBits(var24);
            var11.transformPosition(var16 - var17, 1.4F - var19, var20, var12);
            var13[15] = Float.floatToIntBits(var12.x);
            var13[16] = Float.floatToIntBits(var12.y);
            var13[17] = Float.floatToIntBits(var12.z);
            var13[18] = Float.floatToIntBits(var25);
            var13[19] = Float.floatToIntBits(var24);
            var15.a(var13);
            var18 -= 0.45F;
            var19 -= 0.45F;
            var16 *= 0.9F;
            var20 += 0.03F;
         }
      }
   }

   public void finish() {
      if (this.ed.c().h() != 0) {
         this.ef.a.a(new jy("textures/misc/shadow.png"));
         bfl.l();
         bfl.b(770, 771);
         bfl.a(false);
         this.ed.b();
         bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
         bfl.k();
         bfl.a(true);
         this.ed.c().a(7, bms.i);
      }

      if (this.ee.c().h() != 0) {
         this.ef.a.a(bmh.g);
         bfl.f();
         this.ee.b();
         bfl.e();
         this.ee.c().a(7, bms.g);
      }
   }

   public static X cY() {
      if (ec == null) {
         ec = new X();
      }

      return ec;
   }
}
