package net.badlion.a;
import mc.*;

import org.joml.Vector4f;

public class r implements eH {
   public pr cL;
   public o controller;

   public r(o var1) {
      this.controller = var1;
   }

   @Override
   public Vector4f a(eB var1, float var2, float var3, float var4, float var5) {
      return this.controller.a(this.cL, var1, var2, var3, var4, var5);
   }

   @Override
   public net.badlion.a.eq q(String var1) {
      return this.controller.cr.meshes.get(var1);
   }

   @Override
   public eF.a cE() {
      return this.controller.cm.oY;
   }

   @Override
   public UI cF() {
      return new aOq(this.cL);
   }

   @Override
   public void a(eB var1) {
      this.controller.a(var1);
   }

   @Override
   public void a(Vg var1) {
      this.controller.cE = var1 == null ? null : (zx)var1.aaV();
   }

   @Override
   public void o(float var1) {
      this.controller.cF = var1;
   }

   @Override
   public void l(boolean var1) {
      this.controller.cG = var1;
   }

   @Override
   public void a(aOk var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (var1 == aOk.POPCORN) {
         ave.A().j.a(new v(this.cL.o, var2, var4, var6, var10));
      } else if (var1 == aOk.SALT) {
         ave.A().j.a(new x(this.cL.o, var2, var4, var6, var8, var10, var12));
      } else if (var1 == aOk.END_ROD) {
         ave.A().j.a(new u(this.cL.o, var2, var4, var6, var8, var10, var12));
      } else {
         cy var14 = bec.getParticle(var1);
         if (var14 != null) {
            this.cL.o.a(var14, var2, var4, var6, var8, var10, var12);
         }
      }
   }

   @Override
   public void a(Vg var1, double var2, double var4, double var6, double var8, double var10, double var12) {
      if (var1 != null) {
         zw var14 = ((zx)var1.aaV()).b();
         cy var15;
         int var16;
         if (var14 instanceof yo) {
            var15 = cy.L;
            var16 = afh.a(((yo)var14).d());
         } else {
            var15 = cy.K;
            var16 = zw.b(var14);
         }

         this.cL.o.a(var15, var2, var4, var6, var8, var10, var12, var16, var1.aaI());
      }
   }

   @Override
   public void b(Vg var1) {
      zw var2 = ((zx)var1.aaV()).b();
      if (var2 instanceof yo) {
         bgd var3 = ave.A().ae();
         ave.A().P().a(bmh.g);
         var3.a(((yo)var2).d().Q(), 1.0F);
      }
   }

   @Override
   public void b(double var1, double var3, double var5, double var7, double var9, double var11) {
      this.controller.cq.add(new s(this, var1, var3, var5, var7, var9, var11));
   }

   @Override
   public void a(double var1, double var3, double var5, double var7, double var9, double var11, VN var13) {
      if (var13 != null) {
         this.cL.o.a(var1, var3, var5, var7, var9, var11, ((aPx)var13).bJp());
      }
   }
}
