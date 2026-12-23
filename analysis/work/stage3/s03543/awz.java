package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

class awz {
   private final awy ckQ;
   private final auh aUF;
   private final MutableInt renderStringId;

   awz(awy var1) {
      this.ckQ = var1;
      this.aUF = new auh(var1);
      this.renderStringId = new MutableInt(-1);
      var1.h(new net.badlion.a.b(l.BOTTOM_CENTER, 0.204F, 0.5F, 161.0F, 22.0F, 1920, 1080));
      var1.getGraphicModeSettings().jg().setEnabled(false);
   }

   void b(YO var1) {
      var1.fg(LC.b("Options"))
         .a(
            new Ze<>(LC.b("Display"), this.ckQ.displayMode, net.badlion.a.awz.a.values(), var1x -> {
               if (var1x != this.ckQ.displayMode) {
                  double var2 = this.ckQ.getScaleX();
                  double var4 = this.ckQ.getScaleY();
                  this.ckQ.displayMode = var1x;
                  this.ckQ.h(var2, var4);
               }
            }),
            new Zh(LC.b("Rounded Corners"), this.ckQ.getGraphicModeSettings().jo()),
            new Zs(LC.b("Background"), this.ckQ.getGraphicModeSettings().jg()).aoL(),
            new Zs(LC.b("Background Border"), this.ckQ.getGraphicModeSettings().jh()).aoL()
         );
   }

   void init() {
      this.ckQ.textColor.init();
   }

   void reset() {
      this.ckQ.displayMode = net.badlion.a.awz.a.ICON;
      this.ckQ.textColor.setColor(-1);
      this.ckQ.textColor.d(aCN.a.STATIC);
      this.ckQ.getGraphicModeSettings().jg().bBf();
      this.ckQ.getGraphicModeSettings().jg().setEnabled(false);
      this.ckQ.getGraphicModeSettings().iG().setValue(false);
   }

   void render() {
      this.ckQ.getGraphicModeSettings().jg().awq();
      this.ckQ.textColor.awq();
      this.ckQ.fd(true);
      int var1;
      if (db.getInstance().fD().isOpen()) {
         var1 = 20;
      } else {
         var1 = (int)db.minecraft.UP().YY();
      }

      if (this.ckQ.displayMode == net.badlion.a.awz.a.ICON) {
         if (var1 > 1) {
            int var2 = var1 / 2;
            int var3 = 8 * var2 + 2;
            if (this.ckQ.getGraphicModeSettings().jg().isEnabled()) {
               float var4 = 0.0F;
               switch (this.ckQ.mz().getQuadrant()) {
                  case TOP_CENTER:
                  case MIDDLE_CENTER:
                  case BOTTOM_CENTER:
                     var4 = -(this.ckQ.ayg() / 2.0F - var3 / 2.0F);
                     break;
                  case TOP_RIGHT:
                  case MIDDLE_RIGHT:
                  case BOTTOM_RIGHT:
                     var4 = -(this.ckQ.ayg() - var3);
               }

               this.aUF.c(var4, 0.0F, var3, this.ckQ.ayf(), this.ckQ.getGraphicModeSettings().jg());
            }

            db.iW.aem();
            db.iW.adZ();
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (db.getInstance().fr().is1_20_2AndUp()) {
               Wp var9 = db.iY.afr();
               Wp var5 = db.iY.afq();

               for (int var6 = 0; var6 < var2; var6++) {
                  db.minecraft.UM().q(var9.afC());
                  db.iY.a((double)(8 * var6), 1.0, var9.x(), var9.y(), var9.afD(), var9.afE(), var9.afF(), var9.afG());
                  db.minecraft.UM().q(var5.afC());
                  db.iY.a((double)(8 * var6), 1.0, var5.x(), var5.y(), var5.afD(), var5.afE(), var5.afF(), var5.afG());
               }
            } else {
               db.minecraft.UM().q(db.iY.afp());

               for (int var10 = 0; var10 < var2; var10++) {
                  db.iY.c(8 * var10, 1, 16.0F, 27.0F, 9, 9, 256.0F, 256.0F);
                  db.iY.c(8 * var10, 1, 52.0F, 27.0F, 9, 9, 256.0F, 256.0F);
               }
            }
         }
      } else {
         float var7 = 2.0F * (float)this.ckQ.getScaleY();
         int var8;
         if (!this.ckQ.getGraphicModeSettings().iG().booleanValue()) {
            var8 = (int)(db.minecraft.UO().cq(String.valueOf(var1)) * var7);
         } else {
            var8 = (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var7, String.valueOf(var1));
         }

         if (var8 > this.ckQ.ayg()) {
            var8 = this.ckQ.ayg();
         }

         this.aUF.c(0.0F, 0.0F, var8, this.ckQ.ayf(), this.ckQ.getGraphicModeSettings().jg());
         this.ckQ
            .a(
               (int)(var8 * this.ckQ.getScaleX()),
               this.ckQ.getHeight(),
               new net.badlion.clientcommon.util.cq(this.renderStringId, String.valueOf(var1), 0.4F, this.ckQ.textColor)
            );
      }

      this.ckQ.fe(true);
   }

   static enum a {
      ICON(82, 11),
      NUMBER(14, 10);

      final f defaultBox;

      private a(int var3, int var4) {
         this.defaultBox = new net.badlion.a.b(l.MIDDLE_CENTER, 0.5F, 0.5F, var3, var4, 1920, 1080);
      }
   }
}
