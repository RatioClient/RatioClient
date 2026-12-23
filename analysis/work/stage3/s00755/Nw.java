package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL13;

public class Nw {
   private static final Logger LOGGER = LogManager.getLogger(Nw.class);
   private final aCU Cf;
   private final aNM aAQ;
   private final NB aAR;
   private final float aAS;
   private final float yOffset;

   public Nw(aCU var1, NB var2, float var3, float var4) {
      this.Cf = var1;
      this.aAR = var2;
      this.aAS = var3;
      this.yOffset = var4;
      this.aAQ = db.getInstance().eY().a(this.Cf.bru(), this.Cf.brv());
   }

   public void render() {
      if (!db.getInstance().eY().Q(this.Cf)) {
         LOGGER.info("Failed to bind icon texture for cosmetic id: {}", this.Cf.bru());
      } else {
         Vw var1 = db.minecraft.getRenderManager();
         double var2 = this.aAR.aBE.getX() - var1.acs();
         double var4 = this.aAR.aBE.getY() - var1.act();
         double var6 = this.aAR.aBE.lg() - var1.acu();
         float var8 = -this.aAR.getScale();
         db.iW.aes();
         db.iW.z(var2, var4, var6);
         if (!db.getInstance().fr().is1_15AndUp()) {
            GL11.glNormal3f(0.0F, 1.0F, 0.0F);
            net.badlion.clientcommon.mods.render.aL var9 = db.getInstance().getWrapper().getActiveModProfile().getFullbright();
            if (!var9.useFullbright()) {
               GL13.glMultiTexCoord2f(33985, this.aAR.aBM & 65535, this.aAR.aBM >> 16);
            }
         }

         db.iW.A(-db.minecraft.getRenderManager().acy(), 0.0F, 1.0F, 0.0F);
         db.iW.A(db.minecraft.getRenderManager().acx(), 1.0F, 0.0F, 0.0F);
         db.iW.r(-var8, -var8, var8);
         db.iW.dM(false);
         db.iW.adX();
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         aCN var23 = this.Cf.getModColor();
         boolean var10 = this.Cf.bru() == 1;
         boolean var11 = var10 && var23.brj();
         int var12 = var10 && !var23.brj() ? var23.brc() : -1;
         int var13 = 503316480 | var12 & 16777215;
         float var14 = this.aAS / 2.0F;
         if (db.getInstance().fr().is1_19_4AndUp()) {
            var14 += this.getWidth();
         }

         float var15 = -var14 - 0.25F;
         float var16 = this.yOffset - 0.75F;
         float var17 = -var14 + 8.25F;
         float var18 = this.yOffset + 8.0F;
         float var19 = var17 - var15;
         float var20 = var18 - var16;
         float var21 = -0.8F + this.yOffset;
         if (var11) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.dg(7425);
            int var22 = var23.brc();
            var23.setColor(520093695 & var22);
            db.iY.a(var15, var21, 0.0F, 0.0F, var19, var20, var19, var20, var23, this.aAR.aBM);
            var23.setColor(var22);
         } else {
            db.iY.a(var15, var21, 0.0F, 0.0F, var19, var20, var19, var20, this.aAR.aBM, var13);
         }

         db.iW.adY();
         db.iW.dM(true);
         if (var11) {
            db.iY.a(var15, var21, 0.0F, 0.0F, var19, var20, var19, var20, var23, this.aAR.aBM);
            db.iW.dg(7424);
         } else {
            db.iY.a(var15, var21, 0.0F, 0.0F, var19, var20, var19, var20, this.aAR.aBM, var12);
         }

         db.iW.aea();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aet();
      }
   }

   public int getWidth() {
      return this.aAQ.bHC().getIconWidth();
   }

   public aCU CH() {
      return this.Cf;
   }
}
