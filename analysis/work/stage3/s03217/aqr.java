package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Locale;

public class aqr extends aqh {
   private Vg bOv;

   public aqr(aqg var1) {
      super(var1);
   }

   public int a(Vg var1, int var2, int var3, boolean var4) {
      if (this.aWj().G(var2, var3, 16, 16)) {
         return -1;
      } else {
         int var5 = 16;
         int var6 = var2;
         int var7 = var3;
         if (var4) {
            var5++;
            var6 = var2 - 1;
            var7 = var3 - 1;
            if (!var1.isEmpty() && this.aWd().bNY) {
               asE.b(var2, var3, var1);
            }
         }

         if (this.aWd().bNY) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            db.iW.aes();
            db.iW.s(0.0F, 0.0F, 35.0F);
         }

         if (!var1.isEmpty()) {
            if (this.aWd().bNY) {
               db.iW.aei();
               db.minecraft.UV().a(var1, var2, var3, false, false);
               db.iW.aej();
               db.iW.aea();
               db.iW.adX();
            }

            if (this.aWd().bNT && this.bNS.D(var6, var7, var5, var5)) {
               List var8 = var1.dB(db.minecraft.getGameSettings().ahq());
               if (!var8.isEmpty() && (var8.size() != 1 || !WY.getTextWithoutFormattingCodes((String)var8.get(0)).trim().equals(""))) {
                  ais.bhm.a(var1, var8);
                  this.bNS.c(var8, true);
               }

               if (this.bOv != var1) {
                  db.jK.bA(-1);
               }

               this.bOv = var1;
            }
         }

         if (this.aWd().bNY) {
            db.iW.aet();
            if (var1.getStackSize() > 1) {
               String var11 = WY.WHITE.toString() + var1.getStackSize();
               int var9 = var2 + 17 - this.bNS.cq(var11);
               int var10 = var3 + 9;
               db.iW.s(0.0F, 0.0F, 60.0F);
               this.bNS.b(var11, var9, var10, true);
               db.iW.s(0.0F, 0.0F, -60.0F);
            }

            if (!this.aWo().aWz() && var4 && this.bNS.D(var2, var3, 16, 16) && this.aWd().bNV) {
               this.bNS.f(var2, var3, 16, 16, -2130706433);
            }

            boolean var12 = true;
            if (this.aWd().bNX != null) {
               if (var1.isEmpty()) {
                  var12 = false;
               } else if (!WY.getTextWithoutFormattingCodes(var1.getDisplayName()).toLowerCase(Locale.ROOT).contains(this.aWd().bNX)) {
                  var12 = false;
               }
            }

            if (!var12) {
               this.bNS.f(var2, var3, 16, 16, this.aWt().searchNoMatchOverlay);
            }
         }

         return this.bNS.C(var6, var7, var5, var5);
      }
   }

   public void aWg() {
      Vg var1 = db.minecraft.UP().YF().abj();
      this.bNS.pushState();
      this.bNS.fY(false);
      this.bNS.fV(false);
      db.iW.s(0.0F, 0.0F, 100.0F);
      String var2 = null;
      int var3 = this.aWo().aWy();
      if (var3 != -1) {
         var1 = var1.aaL();
         var1.cQ(var3);
         if (var1.getStackSize() == 0) {
            var1.cQ(1);
            var2 = "" + WY.YELLOW + "0";
         }
      }

      this.bNS.d(var1, this.aWr().kY() - 8, this.aWr().kZ() - 8);
      if (var2 != null) {
         int var4 = this.aWr().kY() + 9 - this.bNS.cq(var2);
         int var5 = this.aWr().kZ() + 1;
         db.iW.s(0.0F, 0.0F, 60.0F);
         this.bNS.b(var2, var4, var5, true);
         db.iW.s(0.0F, 0.0F, -60.0F);
      }

      this.bNS.aWe();
   }
}
