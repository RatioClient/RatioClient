package net.badlion.a;
import mc.*;

import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class aDW implements aDA {
   private Wb cwz;
   private float cwA = 0.0F;
   private float cwB = -16.0F;
   private final aFn cwC = new aFn();

   public void a(Wa var1) {
      this.cwz = db.jd.a(var1, 0, 17);
      this.cwz.aZ(22, 23);
      this.cwz.b(-5.0F, -1.0F, -2.0F, 2, 1, 5, 0.0F);
      this.cwz.b(3.0F, -1.0F, -2.0F, 2, 1, 5, 0.0F);
      var1.a(this.cwz);
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      if (var3 == null || !var3.brs()) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      GL11.glTexParameteri(3553, 10242, 33071);
      GL11.glTexParameteri(3553, 10243, 33071);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      if (var1.cB()) {
         var2.a(Wa.a.BIPED_BODY, 0.0625F);
      }

      double var4 = var1.bte();
      double var6 = var1.btf();
      double var8 = var1.btg();
      float var10 = var1.bth();
      double var11 = XG.sin(var10 * (float) Math.PI / 180.0F);
      double var13 = -XG.cos(var10 * (float) Math.PI / 180.0F);
      float var15 = (float)var6 * 10.0F;
      var15 = XG.v(var15, -6.0F, 32.0F);
      float var16 = (float)(var4 * var11 + var8 * var13) * 100.0F;
      float var17 = (float)(var4 * var13 - var8 * var11) * 100.0F;
      if (var16 < 0.0F) {
         var16 = 0.0F;
      }

      if (var16 > 165.0F) {
         var16 = 165.0F;
      }

      dF.c var18 = dF.c.DYNAMIC_CURVE;
      boolean var19 = true;
      if (var3 != null && var3.brE() != null) {
         var18 = var3.brE().bub();
         var19 = var3.brE().buc();
      }

      boolean var20 = var3 != null && var18.equals(dF.c.DYNAMIC_CURVE);
      float var21 = var20 ? 16.0F : 32.0F;
      float var22 = var1.bti();
      var15 += (float)XG.sin(var1.btj() * 6.0) * var21 * var22;
      if (!var1.cB() && var1.lL()) {
         if (var3 != null) {
            var16 += 5.0F;
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.1F, 0.0F);
         }

         var15 += 25.0F;
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.05F, -0.0178F);
      }

      if (var3 != null) {
         db.iW.adW();
         db.iW.r(0.0625F, 0.0625F, 0.0625F);
         db.iW.s(0.0F, 0.0F, 2.0F);
         aNM var23 = db.getInstance().eY().a(var3.brK());
         if (var23 != null) {
            aOa var24 = var23.bHy();
            if (var24 != null) {
               db.iW.s(var24.bpo(), var24.bpp(), var24.bpq());
               db.iW.r(var24.getScale(), var24.getScale(), var24.getScale());
            }
         }

         db.iW.A(6.0F + Math.min(var16 / 2.0F + var15, 90.0F), 1.0F, 0.0F, 0.0F);
         db.iW.A(var17 / 2.0F, 0.0F, 0.0F, 1.0F);
         db.iW.A(-var17 / 2.0F, 0.0F, 1.0F, 0.0F);
         db.iW.A(-90.0F, 0.0F, 1.0F, 0.0F);
         db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
         float var35 = Math.max(Math.min(0.0F, var15), -3.0F);
         float var25 = Math.min(var16 + var15, 90.0F);
         this.cwA = (var16 - var15) / 2.0F / (float) Math.PI - 1.0F;
         this.cwB = (-var16 + var15) / 4.0F / (float) Math.PI + 1.0F;
         boolean var26 = var23 != null && var23.bHO();
         int var27 = var23 != null ? var23.bHP() : 1;
         if (var26 && var27 != 0) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         boolean var28 = false;
         if (!db.getInstance().fr().is1_17AndUp() && db.getInstance().fr().is1_15AndUp() && !aDC.cvx) {
            db.minecraft.Va().dK(true);
            GL13.glMultiTexCoord2f(33986, net.badlion.clientcommon.util.aF.cGd.x, net.badlion.clientcommon.util.aF.cGd.y);
            var28 = true;
         }

         switch (var18) {
            case RECTANGLE:
               aEc.cvy = true;
               db.getInstance().eY().bsl().ap(var3);
               if (var3.brs() || var26) {
                  aEc.cvy = false;
                  this.a(var3, var26, var27);
                  db.getInstance().eY().bsl().ap(var3);
                  this.bvf();
               }

               this.cwC.o(new aFn.a(var3, var1, var2, dF.c.RECTANGLE, this.cwA, this.cwB));
               break;
            case CURVED_RECTANGLE:
               aEc.cvy = true;
               db.getInstance().eY().bsk().ap(var3);
               if (var3.brs() || var26) {
                  aEc.cvy = false;
                  this.a(var3, var26, var27);
                  db.getInstance().eY().bsk().ap(var3);
                  this.bvf();
               }

               this.cwC.o(new aFn.a(var3, var1, var2, dF.c.CURVED_RECTANGLE, this.cwA, this.cwB));
               break;
            case DYNAMIC_CURVE:
               aDY var29 = db.getInstance().eY().bsm().get(var1.bsV());
               if (var29 == null) {
                  var29 = new aDY();
                  var29.d(0.0F, 0.0F, true);
                  db.getInstance().eY().bsm().put(var1.bsV(), var29);
               } else {
                  afR var30 = db.getInstance().fC();
                  boolean var31 = !var30.ayv() || var30.ayr() != null && !var30.ayt().isPaused();
                  if (var31) {
                     var29.d(var25, var35, false);
                  }
               }

               aDY.cvy = true;
               var29.ao(var3);
               if (var3.brs() || var26) {
                  aDY.cvy = false;
                  this.a(var3, var26, var27);
                  var29.ao(var3);
                  this.bvf();
               }

               this.cwB = this.cwB * (-var29.bvk() / 2.0F + 1.0F);
               this.cwA = this.cwA * (-var29.bvk() / 2.0F + 1.0F);
               this.cwC.o(new aFn.a(var3, var1, var2, dF.c.DYNAMIC_CURVE, this.cwA, this.cwB));
         }

         if (var28) {
            db.minecraft.Va().dK(false);
         }

         db.iW.adV();
      } else {
         if (var1.lL()) {
            net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.142F, -0.0178F);
         }

         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 0.125F);
         net.badlion.clientcommon.util.aF.glRotatef(6.0F + var16 / 2.0F + var15, 1.0F, 0.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(var17 / 2.0F, 0.0F, 0.0F, 1.0F);
         net.badlion.clientcommon.util.aF.glRotatef(-var17 / 2.0F, 0.0F, 1.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
         if (var2 != null) {
            var2.b(Wa.a.PLAYER_CLOAK, 0.0625F);
         }
      }

      net.badlion.clientcommon.util.aF.glPopMatrix();
      if (var3 != null && var19) {
         db.iW.aes();
         db.getInstance().eY().Q(var3);
         if (var1.cB()) {
            var2.a(Wa.a.BIPED_BODY, 0.0625F);
         } else if (var1.lL()) {
            db.iW.s(0.0F, 0.2F, 0.0F);
            db.iW.A(10.0F, 1.0F, 0.0F, 0.0F);
         }

         db.iW.A(-var17 / 2.0F, 0.0F, 1.0F, 0.0F);
         db.iW.adZ();
         var3.getModColor().bind();
         this.cwz.d(0.0625F, var1.dH());
         if (var3.brS()) {
            if (db.getInstance().fr().is1_16AndUp()) {
               this.cwz.a(0.0625F, var1.dH(), var3.getGlintColor());
            } else {
               aDV var34 = aDV.bve();
               var34.a(() -> this.cwz.d(0.0625F, var1.dH()), var3.getGlintColor());
            }
         }

         net.badlion.clientcommon.util.W.aeq();
         db.iW.aet();
         db.iW.aea();
         return true;
      } else {
         return true;
      }
   }

   private void a(aCU var1, boolean var2, int var3) {
      aCX var4 = db.getInstance().eY();
      aCW var5 = var1.brK();
      aNM var6 = var4.bsD().get(var5);
      int var7 = 0;
      String var8;
      if (var2) {
         var7 = var4.a(var6, var1.brv(), var1.bru());
         var8 = var4.a(var6, !aCX.csB ? var7 : -1);
         if (var3 == 1) {
            var4.W(var1);
         } else {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      } else {
         var8 = var4.a(var6);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }

      var8 = var8 + "-1";
      if (aCX.csB) {
         net.badlion.a.dx var9 = db.jl.ma(var8);
         if (var9 != null) {
            db.iW.cw(var9.P(var7));
         }
      } else {
         db.jl.lZ(var8);
      }

      db.iW.aW(770, 771);
      db.iW.aes();
   }

   private void bvf() {
      db.iW.aet();
      db.iW.aW(770, 771);
   }
}
