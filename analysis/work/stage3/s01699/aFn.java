package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class aFn extends aFg<aFn.a> {
   private static final Matrix4f cyc = new Matrix4f();
   private static final Vector3f cyd = new Vector3f();

   protected void a(aFn.a var1, aEJ.a<?> var2) {
      aCU var3 = var1.Cf;
      aNM var4 = db.getInstance().eY().a(var3.bru(), var3.brv());
      if (var4 != null && var4.bHK() != null) {
         aOh var5 = var4.bHK();
         aCZ var6 = var1.cyb;
         dF.c var7 = var1.cloakRenderType;
         float var8 = var1.cwA;
         float var9 = var1.cwB;
         Wa var10 = var1.cyf;
         float var11 = (float)var6.btb();
         float var12 = (float)var6.btc();
         float var13 = (float)var6.btd();
         float var14 = db.minecraft.UR().ake();
         float var15 = var6.btl();
         float var16 = var6.btm();
         float var17 = var16 + (var16 - var15) * var14;
         float var18 = var7.equals(dF.c.CURVED_RECTANGLE) ? 8.0F : 4.0F + var8;
         Vector3f var19 = net.badlion.clientcommon.util.bi.N(-6.0F, var18, 18.0F + var9);
         Vector3f var20 = net.badlion.clientcommon.util.bi.N(6.0F, var18, 18.0F + var9);
         if (var6.cB()) {
            cyc.identity().translate(var11, var12, var13).rotate((float)Math.toRadians(180.0F - (var17 - 180.0F)), 0.0F, 1.0F, 0.0F);
            if (var10.a(Wa.a.BIPED_BODY) == null) {
               Matrix4f var21 = var10.p("low_body");
               cyc.mul(var21).rotate((float)Math.toRadians(180.0), 0.0F, 0.0F, 1.0F).translate(0.0F, -0.375F, 0.0F);
            }
         } else {
            float var27 = 0.0F;
            float var22 = 0.0F;
            float var23 = 0.0F;
            UP var24 = db.minecraft.UP();
            if (var24 != null) {
               var27 = var24.Zj();
               var22 = var24.Zk();
               var23 = var24.Zl();
            }

            cyc.identity()
               .translate(var27, var22, var23)
               .translate(var11, var12, var13)
               .rotate((float)Math.toRadians(180.0F - var17), 0.0F, 1.0F, 0.0F)
               .scale(-1.0F, -1.0F, 1.0F)
               .scale(0.9375F, 0.9375F, 0.9375F)
               .translate(0.0F, -1.5078125F, 0.0F);
         }

         float var28 = var6.lL() ? -0.5F : 0.0F;
         float var29 = var6.lL() ? -0.5F : 0.0F;
         float var30 = var6.bsZ() ? 0.05F : 0.0F;
         if (var6.bsV() == null || var6.bsV().getLeastSignificantBits() == 0L) {
            cyc.scale(0.9F, 0.9F, 0.9F);
         }

         cyc.scale(0.055F, 0.055F, 0.055F);
         if (!db.getInstance().fr().is1_8AndUp() && var6.lL()) {
            cyc.translate(0.0F, -3.5F, 0.0F);
         }

         cyc.translate(0.0F, 0.4F, 3.0F);
         if (var6.lL()) {
            cyc.rotate((float)Math.toRadians(30.0), 1.0F, 0.0F, 0.0F);
         }

         cyc.translate(0.0F, var28, 0.15F + var30 + var29)
            .rotate((float)Math.toRadians(-180.0), 0.0F, 0.0F, 1.0F)
            .rotate((float)Math.toRadians(90.0), 1.0F, 0.0F, 0.0F);

         for (int var31 = 0; var31 < 2; var31++) {
            float var25 = ThreadLocalRandom.current().nextFloat();
            if (var25 < var5.bIY()) {
               cyd.set((float)XR.c(var19.x, var20.x), (float)XR.c(var19.y, var20.y), (float)XR.c(var19.z, var20.z));
               cyc.transformPosition(cyd);
               NH var26 = var2.b(var1);
               var26.a(cyd);
               var26.H(var6.btn(), var6.bto());
               this.a(var26);
            }
         }
      }
   }

   public static class a extends aFj {
      public final Wa cyf;
      public final dF.c cloakRenderType;
      public final float cwA;
      public final float cwB;

      public a(aCU var1, aCZ var2, Wa var3, dF.c var4, float var5, float var6) {
         super(var1, var2);
         this.cyf = var3;
         this.cloakRenderType = var4;
         this.cwA = var5;
         this.cwB = var6;
      }
   }
}
