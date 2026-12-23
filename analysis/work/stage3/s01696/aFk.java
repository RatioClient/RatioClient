package net.badlion.a;
import mc.*;

import java.util.concurrent.ThreadLocalRandom;
import org.joml.Matrix4f;
import org.joml.Vector3f;

public class aFk extends aFg<aFk.a> {
   private static final Matrix4f cyc = new Matrix4f();
   private static final Vector3f cyd = new Vector3f();

   protected void a(aFk.a var1, aEJ.a<?> var2) {
      aNM var3 = db.getInstance().eY().a(var1.Cf.bru(), var1.Cf.brv());
      if (var3 != null && var3.bHK() != null) {
         aOh var4 = var3.bHK();
         aCZ var5 = var1.cyb;
         aHs var6 = var1.cye;
         Wa var7 = var1.cyf;
         float var8 = (float)var5.btb();
         float var9 = (float)var5.btc();
         float var10 = (float)var5.btd();
         float var11 = db.minecraft.UR().ake();
         float var12 = var5.btl();
         float var13 = var5.btm();
         float var14 = var13 + (var13 - var12) * var11;
         if (var6.byE() != null && var6.byE().byc().size() >= 10) {
            aHo var15 = var6.byE().byc().get(9);
            float var16 = var15.cAm.x;
            float var17 = var15.cAm.y;
            float var18 = var15.cAm.z;
            Vector3f var19 = net.badlion.clientcommon.util.bi.N(var16 - 6.0F, var17, var18);
            Vector3f var20 = net.badlion.clientcommon.util.bi.N(var16 + 6.0F, var17, var18);
            if (var5.cB()) {
               cyc.identity().translate(var8, var9, var10).rotate((float)Math.toRadians(180.0F - (var14 - 180.0F)), 0.0F, 1.0F, 0.0F);
               if (var7.a(Wa.a.BIPED_BODY) == null) {
                  Matrix4f var21 = var7.p("low_body");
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
                  .translate(var8, var9, var10)
                  .rotate((float)Math.toRadians(180.0F - var14), 0.0F, 1.0F, 0.0F)
                  .scale(-1.0F, -1.0F, 1.0F)
                  .scale(0.9375F, 0.9375F, 0.9375F)
                  .translate(0.0F, -1.5078125F, 0.0F);
            }

            float var28 = var5.lL() ? 1.5F : 0.0F;
            float var29 = var5.lL() ? -0.6F : 0.0F;
            float var30 = var5.bsZ() ? 0.05F : 0.0F;
            if (var5.bsV() == null || var5.bsV().getLeastSignificantBits() == 0L) {
               cyc.scale(0.9F, 0.9F, 0.9F);
            }

            cyc.scale(0.055F, 0.055F, 0.055F);
            if (!db.getInstance().fr().is1_8AndUp() && var5.lL()) {
               cyc.translate(0.0F, -3.5F, 0.0F);
            }

            cyc.translate(0.0F, 0.4F, 5.0F);
            if (var5.lL()) {
               cyc.rotate((float)Math.toRadians(30.0), 1.0F, 0.0F, 0.0F);
            }

            cyc.translate(0.0F, var28, 0.15F + var30 + var29).rotate((float)Math.toRadians(90.0), 1.0F, 0.0F, 0.0F);

            for (int var31 = 0; var31 < 2; var31++) {
               float var25 = ThreadLocalRandom.current().nextFloat();
               if (var25 < var4.bIY()) {
                  cyd.set((float)XR.c(var19.x, var20.x), (float)XR.c(var19.y, var20.y), (float)XR.c(var19.z, var20.z));
                  cyc.transformPosition(cyd);
                  NH var26 = var2.b(var1);
                  var26.a(cyd);
                  this.a(var26);
               }
            }
         }
      }
   }

   public static class a extends aFj {
      public final aHs<?> cye;
      public final Wa cyf;

      public a(aCU var1, aCZ var2, aHs<?> var3, Wa var4) {
         super(var1, var2);
         this.cye = var3;
         this.cyf = var4;
      }
   }
}
