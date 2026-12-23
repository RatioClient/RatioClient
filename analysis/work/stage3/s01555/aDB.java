package net.badlion.a;
import mc.*;

import java.util.EnumSet;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3f;

public class aDB {
   private static final Logger LOGGER = LogManager.getLogger(aDB.class);
   private Wa Xf;
   private Wa akK;
   private final Vector3f cvd = new Vector3f();

   public void a(aCZ var1, Wa var2, aCU var3, List<aCU> var4) {
      aNM var5 = db.getInstance().eY().a(var3.bru(), aNH.PLAYER_PET);
      if (var5 == null) {
         LOGGER.error("Mini Me Renderer cosmetic data is null {}", var3);
      } else {
         aDm.b var6 = aDm.b.RIGHT;
         aDm.a var7 = aDm.a.SHOULDER;
         String var8 = "";
         float var9 = 1.0F;
         float var10 = 0.0F;
         float var11 = 0.0F;
         float var12 = 0.0F;
         aDm var13 = var3.brG();
         if (var13 != null) {
            var6 = var13.buw();
            var7 = var13.bux();
            var8 = var13.buy();
            var9 = var13.buA();
            var10 = var13.bpo();
            var11 = var13.bpp();
            var12 = var13.bpq();
         }

         boolean var14 = var1.btF();
         aCU var15 = null;

         for (aCU var17 : var4) {
            if (var17.brv() == aNH.PET) {
               var15 = var17;
               break;
            }
         }

         if (var15 != null) {
            aDm.b var42 = var15.brG().buw();
            if (var42 == aDm.b.LEFT) {
               var6 = aDm.b.RIGHT;
            } else {
               var6 = aDm.b.LEFT;
            }
         }

         Vector3f var43 = this.cvd;
         aDO.a(var43, var1, var7, var6, var10, var11, var12, var14);
         float var44 = var43.x;
         float var18 = var43.y;
         float var19 = var43.z;
         if (var1.bsZ()) {
            var18 -= 0.03F;
         }

         if (var1.lL()) {
            var18 += 0.05F;
         }

         net.badlion.clientcommon.util.aF.glPushMatrix();
         if (var1.cB()) {
            var2.a(Wa.a.BIPED_HEAD, 0.0625F);
            if (var7 != aDm.a.HEAD) {
               var18 -= 0.25F;
               var44 += var6 == aDm.b.RIGHT ? -0.2F : 0.2F;
            }
         }

         net.badlion.clientcommon.util.aF.glPushMatrix();
         aOa var20 = var5.bHy();
         float var21 = var6 != aDm.b.RIGHT && var7 != aDm.a.HEAD ? -var20.bpo() : var20.bpo();
         float var22 = -var20.bpp();
         float var23 = var6 != aDm.b.RIGHT && var7 != aDm.a.HEAD ? -var20.bpq() : var20.bpq();
         if (!var14 && var7 == aDm.a.HEAD) {
            net.badlion.clientcommon.util.aF.glRotatef(var1.btn() - var1.bth(), 0.0F, 1.0F, 0.0F);
            net.badlion.clientcommon.util.aF.glRotatef(var1.bto(), 1.0F, 0.0F, 0.0F);
         }

         net.badlion.clientcommon.util.aF.glTranslatef(var21, var22, var23);
         net.badlion.clientcommon.util.aF.glTranslatef(var44, var18, var19);
         net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 0.0F, 1.0F);
         net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glScaled(var20.getScale(), var20.getScale(), var20.getScale());
         if (var14) {
            net.badlion.clientcommon.util.aF.glScaled(1.5, 1.5, 1.5);
         }

         net.badlion.clientcommon.util.aF.glScaled(0.1, 0.1, 0.1);
         float var24 = db.minecraft.Vs() ? db.minecraft.VT() : db.minecraft.UR().ake();
         Yc var25 = db.minecraft.kA();
         UP var26 = var25 == null ? null : var25.q(var1.bsV());
         float var27 = 0.0F;
         float var28 = 0.0F;
         float var29 = 0.0F;
         float var30 = 0.0F;
         float var31 = 0.0F;
         float var32 = 0.0F;
         int var33 = 0;
         boolean var34 = false;
         boolean var35 = false;
         boolean var36 = var13.buu();
         if (var26 != null && var36) {
            var27 = var26.cd(var24);
            var29 = var26.bZ(var24);
            var30 = var26.cb(var24);
            var31 = var26.cc(var24);
            var32 = var26.WZ() + var24;
            var28 = (float)var26.Yp().lengthSquared();
            var33 = (int)var26.Yr();
            var34 = var26.Ys();
            var35 = var1.lL();
         }

         float var37 = aDC.cvx ? 0.0F : var1.btn() - var1.bth();
         float var38 = var1.bto();
         boolean var40 = var3.brG().buz() != null;
         WJ var39;
         if (!aDC.cvx && !var40) {
            var39 = db.jd.dY(var1.bsW());
         } else if (var40) {
            var39 = var3.brG().buz().blv();
         } else {
            var39 = db.getInstance().fo().Q(db.minecraft.lT().getPlayerUUID());
         }

         boolean var41 = var1.bpx();
         if (var39 == null) {
            var39 = var41 ? db.jl.bAd() : db.jl.eN();
         } else if (var40) {
            var41 = var3.brG().buz().bpa() == aAn.a.slim;
         }

         db.minecraft.UM().q(var39);
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glRotatef(-90.0F, 1.0F, 0.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glTranslatef(0.0F, -3.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glScalef(2.0F, 2.0F, 2.0F);
         if (this.Xf == null) {
            this.Xf = db.jd.g(0.0F, false);
            this.akK = db.jd.g(0.0F, true);
         }

         db.iW.aeo();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         aFw.a(
            var30,
            var31,
            var32,
            var37,
            var38,
            0.0625F,
            EnumSet.allOf(UU.class),
            true,
            false,
            var35,
            !aDC.cvx,
            var29,
            var28,
            var33,
            var34,
            var41 ? this.akK : this.Xf,
            var27
         );
         net.badlion.clientcommon.util.aF.glPopMatrix();
         net.badlion.clientcommon.util.aF.glPopMatrix();
         if (var8 != null
            && !var8.isEmpty()
            && var1.dH()
            && (!var1.cB() || db.getInstance().getActiveModProfile().getBetterframesConfig().getHideNameTagsInEmotes().isFalse())) {
            LH.f(var1.bsV());
            this.a(var13.buC(), var1, var9, var44, var18, var19);
            LH.f(null);
         }

         net.badlion.clientcommon.util.aF.glPopMatrix();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   private void a(Xl var1, aCZ var2, float var3, float var4, float var5, float var6) {
      afa var7 = db.getInstance().getWrapper().getActiveModProfile().getNameTags();
      if (!var7.o(null) && !var2.lL() && !net.badlion.clientcommon.hooks.m.apd) {
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef(var4, var5 - 0.65F, var6);
         net.badlion.clientcommon.util.aF.glRotatef(-var2.bth(), 0.0F, 1.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(db.minecraft.getRenderManager().getPlayerViewY(), 0.0F, 1.0F, 0.0F);
         net.badlion.clientcommon.util.aF.glRotatef(db.minecraft.getRenderManager().getPlayerViewX(), 1.0F, 0.0F, 0.0F);
         int var8 = db.minecraft.getGameSettings().ahf();
         aBS var9 = db.getInstance().fr();
         if (!var9.is1_14() || !var9.is1_16AndUp() || var8 != 2) {
            net.badlion.clientcommon.util.aF.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
         }

         float var10 = 0.015F * var3;
         net.badlion.clientcommon.util.aF.glScaled(var10, var10, var10);
         db.iW.adW();
         db.iW.dM(false);
         db.iW.adZ();
         db.iW.aem();
         db.iW.adX();
         net.badlion.clientcommon.hooks.m.a(var2.bsV(), false, var1, null, true, true, var7.isBadlionFont(), var2.bpG());
         db.iW.adV();
         db.iW.dM(true);
         db.iW.adZ();
         db.iW.adY();
         net.badlion.clientcommon.util.aF.glPopMatrix();
      }
   }
}
