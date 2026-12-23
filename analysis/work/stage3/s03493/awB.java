package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.IOException;
import javax.imageio.ImageIO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awB {
   private static final Logger LOGGER = LogManager.getLogger(awB.class);
   private static final WJ ckR = db.jd.dY("textures/gui/sprites/hud/food_empty.png");
   private static WG ckS;
   private final awy ckQ;

   awB(awy var1) {
      this.ckQ = var1;
   }

   void b(YO var1) {
      var1.fg(LC.b("Options"))
         .a(
            new Zs(
                  LC.b("Hunger Bar Overlay"),
                  LC.b("Draw an overlay around the hunger bar to represent current food saturation value."),
                  this.ckQ.hungerBarOverlayColor
               )
               .aoK(),
            new Zh(LC.b("Food Item Hover Info"), LC.b("Show a visual representation of the food value when hovering a food item."), this.ckQ.itemHoverStat)
         );
   }

   void reset() {
      this.ckQ.hungerBarOverlayColor.setColor(-1192156);
      this.ckQ.hungerBarOverlayColor.d(aCN.a.STATIC);
      this.ckQ.hungerBarOverlayColor.setEnabled(true);
      this.ckQ.itemHoverStat.setValue(true);
   }

   public boolean dC(float var1) {
      return this.isActive() && this.ckQ.hungerBarOverlayColor.isEnabled() && var1 > 0.0F;
   }

   public boolean bkK() {
      return this.isActive() && this.ckQ.itemHoverStat.isTrue();
   }

   private boolean isActive() {
      return this.ckQ.isEnabled() && this.ckQ.mode == awy.a.MODERN;
   }

   public int dD(float var1) {
      return (int)Math.round(Math.ceil(var1) / 2.0);
   }

   public void a(int var1, int var2, int var3, int var4, int var5, int var6, float var7, int var8, float var9) {
      int var10 = this.dD(var9);
      if (var8 < var10) {
         if (this.jI()) {
            try {
               aCN var11 = this.ckQ.hungerBarOverlayColor;
               var11.awq();
               float var12 = var11.bqZ();
               float var13 = var11.bra();
               float var14 = var11.brb();
               float var15 = var11.getAlpha();
               db.iW.adT();
               db.iW.adZ();
               float var16 = 0.00390625F;
               float var17;
               float var18;
               float var19;
               float var20;
               if (db.getInstance().fr().is1_20_2AndUp()) {
                  var18 = 0.0F;
                  var17 = 0.0F;
                  var20 = 1.0F;
                  var19 = 1.0F;
               } else {
                  var17 = var3 * var16;
                  var18 = var4 * var16;
                  var19 = (var3 + var5) * var16;
                  var20 = (var4 + var6) * var16;
               }

               if (var11.bqU() != aCN.a.RAINBOW) {
                  var6 /= 2;
                  if (db.getInstance().fr().is1_20_2AndUp()) {
                     var20 = (float)var6 / var6;
                  } else {
                     var20 = (var4 + var6) * var16;
                  }

                  db.iW.color(1.0F, 1.0F, 1.0F, var15);
                  db.ja.a(7, Wf.a.POSITION_TEX);
                  db.ja.A(var1, var2 + var6, var7).b(var17, var20).endVertex();
                  db.ja.A(var1 + var5, var2 + var6, var7).b(var19, var20).endVertex();
                  db.ja.A(var1 + var5, var2, var7).b(var19, var18).endVertex();
                  db.ja.A(var1, var2, var7).b(var17, var18).endVertex();
                  db.ja.RH();
                  var20 = var20;
                  var6 = var6;
               }

               db.iW.color(var12, var13, var14, var15 * 0.8F);
               db.ja.a(7, Wf.a.POSITION_TEX);
               db.ja.A(var1, var2 + var6, var7).b(var17, var20).endVertex();
               db.ja.A(var1 + var5, var2 + var6, var7).b(var19, var20).endVertex();
               db.ja.A(var1 + var5, var2, var7).b(var19, var18).endVertex();
               db.ja.A(var1, var2, var7).b(var17, var18).endVertex();
               db.ja.RH();
            } finally {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               if (!db.getInstance().fr().is1_20_2AndUp()) {
                  db.minecraft.UM().q(db.iY.afp());
               }
            }
         }
      }
   }

   public void a(int var1, int var2, int var3, float var4) {
      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      if (!db.getInstance().fr().is1_20_2AndUp()) {
         db.minecraft.UM().q(db.iY.afp());
      }

      boolean var5 = var3 % 2 != 0;
      var3 /= 2;
      int var6 = 0;
      if (var5) {
         if (db.getInstance().fr().is1_20_2AndUp()) {
            Wp var7 = db.iY.afr();
            Wp var8 = db.iY.afq();
            db.minecraft.UM().q(var7.afC());
            db.iY.a((double)var1, (double)var2, var7.x(), var7.y(), var7.afD(), var7.afE(), var7.afF(), var7.afG());
            db.minecraft.UM().q(var8.afC());
            db.iY.a((double)var1, (double)var2, var8.x(), var8.y(), var8.afD(), var8.afE(), var8.afF(), var8.afG());
         } else {
            db.iY.c(var1, var2, 16.0F, 27.0F, 9, 9, 256.0F, 256.0F);
            db.iY.c(var1, var2, 61.0F, 27.0F, 9, 9, 256.0F, 256.0F);
         }

         var6++;
      }

      for (; var6 < var3; var6++) {
         if (db.getInstance().fr().is1_20_2AndUp()) {
            Wp var12 = db.iY.afr();
            Wp var14 = db.iY.afq();
            db.minecraft.UM().q(var12.afC());
            db.iY.a((double)(var1 + 8 * var6), (double)var2, var12.x(), var12.y(), var12.afD(), var12.afE(), var12.afF(), var12.afG());
            db.minecraft.UM().q(var14.afC());
            db.iY.a((double)(var1 + 8 * var6), (double)var2, var14.x(), var14.y(), var14.afD(), var14.afE(), var14.afF(), var14.afG());
         } else {
            db.iY.c(var1 + 8 * var6, var2, 16.0F, 27.0F, 9, 9, 256.0F, 256.0F);
            db.iY.c(var1 + 8 * var6, var2, 52.0F, 27.0F, 9, 9, 256.0F, 256.0F);
         }
      }

      var2 += 9;
      int var13 = this.dD(var4);

      for (int var15 = 0; var15 < var13; var15++) {
         this.a(var1 + 8 * var15, var2, 16, 27, 9, 9, 0.0F, var15, var4);
      }

      if (db.getInstance().fr().is1_20_2AndUp()) {
         Wp var16 = db.iY.afq();
         db.minecraft.UM().q(var16.afC());

         for (int var9 = 0; var9 < var13; var9++) {
            db.iY.a((double)(var1 + 8 * var9), (double)var2, var16.x(), var16.y(), var16.afD(), var16.afE(), var16.afF(), var16.afG());
         }
      } else {
         for (int var17 = 0; var17 < var13; var17++) {
            db.iY.c(var1 + 8 * var17, var2, 52.0F, 27.0F, 9, 9, 256.0F, 256.0F);
         }
      }

      db.iW.aen();
   }

   private boolean jI() {
      if (ckS == null) {
         try {
            WI var1 = db.minecraft.UN().o(db.getInstance().fr().is1_20_2AndUp() ? ckR : db.iY.afp());
            BufferedImage var2 = ImageIO.read(var1.getInputStream());

            for (int var3 = 0; var3 < var2.getWidth(); var3++) {
               for (int var4 = 0; var4 < var2.getHeight(); var4++) {
                  int var5 = var2.getRGB(var3, var4);
                  if (net.badlion.clientcommon.util.W.getAlpha(var5) > 0) {
                     var2.setRGB(var3, var4, -1);
                  }
               }
            }

            ckS = db.minecraft.UM().aS(var2.getWidth(), var2.getHeight());
            int[] var7 = ckS.aio();
            System.arraycopy(net.badlion.clientcommon.hooks.o.getPixelData(var2), 0, var7, 0, var2.getWidth() * var2.getHeight());
            ckS.aip();
         } catch (IOException var6) {
            LOGGER.throwing(var6);
            return false;
         }
      }

      db.iW.cw(ckS.Da());
      return true;
   }

   public static void reloadTextures() {
      if (ckS != null) {
         db.iW.df(ckS.Da());
         ckS = null;
      }
   }
}
