package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableInt;

public class Fh extends Ab<Fh> {
   private final MutableInt renderStringId = new MutableInt(-1);
   private net.badlion.clientcommon.util.cx<Integer> Pk;
   private WD afL;
   private boolean afD = false;
   private long afM = -1L;

   public Fh(WD var1) {
      this.a(var1);
      this.a(new Kc[]{Kc.RENDER, Kc.KEY_PRESS, Kc.MOUSE_CLICK, Kc.KEY_RELEASE, Kc.CURSOR_TYPE});
      this.bT("keybind");
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (!this.afD) {
         if (this.afM != -1L && System.currentTimeMillis() - this.afM <= 250L) {
            this.afM = -1L;
            return false;
         } else if (var3 == 0 && net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.width, this.height)) {
            yQ.bc(true);
            this.afD = true;
            db.getInstance().fI().q(this);
            return true;
         } else {
            return false;
         }
      } else {
         this.i(var3, true);
         return true;
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.width, this.height) ? gG.a.HAND : super.B(var1, var2);
   }

   @Override
   public boolean d(char var1, int var2) {
      if (this.afD) {
         if (var2 == db.jG.j(Xv.a.KEY_ESCAPE)) {
            db.minecraft.getGameSettings().a(this.afL, db.getInstance().fr().is1_14AndUp() ? -1 : 0, false);
            this.cancel();
            return true;
         }

         if (var2 < 0) {
            this.i(var2 + 100, true);
         } else {
            this.i(var2, false);
         }
      }

      return super.d(var1, var2);
   }

   @Override
   public boolean e(char var1, int var2) {
      if (this.afD) {
         this.cancel();
         return true;
      } else {
         return false;
      }
   }

   private void cancel() {
      yQ.bc(false);
      this.afD = false;
      db.getInstance().fI().q(null);
   }

   private void i(int var1, boolean var2) {
      db.minecraft.getGameSettings().a(this.afL, var1, var2);
      this.afM = System.currentTimeMillis();
      this.cancel();
      if (this.Pk != null) {
         this.Pk.update(var2 ? var1 - 100 : var1);
      }

      db.getInstance().getWrapper().getModProfileManager().aoe();
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gM var2 = this.nv();
      Jm var3 = var2.om();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aem();
      db.iW.adZ();
      boolean var4 = this.afL.getKeyCode() == -1 || this.afL.getKeyCode() == 0;
      String var5;
      if (this.afD) {
         if (System.currentTimeMillis() % 1000L > 500L) {
            var5 = "";
         } else {
            var5 = "____";
         }
      } else {
         String var6 = this.Ey().ahX();
         var5 = var6 != null && !var4 ? var6 : "NONE";
         var5 = var5.toUpperCase(Locale.ROOT);
      }

      float var16 = var3.Ji();
      float var7 = this.width - 2.0F;
      var5 = db.customFontManager.a(var7, MT.OPEN_SANS_BOLD, var16, var5);
      float var8 = db.customFontManager.a(MT.OPEN_SANS_BOLD, var16, var5);
      float var9 = this.x + (this.width - var8) * 0.5F;
      float var10 = this.y + this.height * 0.5F;
      boolean var11 = false;
      if (!var4) {
         var11 = db.jI.b(this.afL.getKeyCode(), this.afL);
      }

      short var12 = 255;
      if (var11 && !this.afD) {
         var12 = 0;
      }

      net.badlion.clientcommon.util.U var13 = var3.getTextColor().Ay();
      db.customFontManager
         .a(
            this.Hv,
            this.Wf,
            this.renderStringId,
            var1.om().Jj(),
            var9,
            var10,
            var16,
            var5,
            MO.DESCENT,
            MO.ASCENT,
            var13.getRed(),
            var13.getGreen() & var12,
            var13.getBlue() & var12,
            var13.getAlpha()
         );
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
   }

   public WD Ey() {
      return this.afL;
   }

   public void a(WD var1) {
      this.afL = var1;
   }

   public Fh D(net.badlion.clientcommon.util.cx<Integer> var1) {
      this.Pk = var1;
      return this;
   }
}
