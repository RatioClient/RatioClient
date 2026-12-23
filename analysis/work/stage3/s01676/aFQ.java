package net.badlion.a;
import mc.*;

public class aFQ implements aDA {
   private final int id;
   private final aFs czg;
   private final aDC czn;
   private final aDC czo;
   private double czl;
   private double czm;

   public aFQ(int var1, aDl var2) {
      this.id = var1;
      this.czg = new aFs();
      this.czn = var2 != null ? (var2.bus().size() > 0 ? var2.bus().get(0) : null) : null;
      if (var2 != null && var2.buq() != null && var2.buq().size() > 0) {
         this.czo = var2.buq().get(0).bus().get(0);
      } else {
         this.czo = null;
      }

      this.czl = -1.0;
      this.czm = 0.0;
   }

   public aDC bwN() {
      return this.czn;
   }

   @Override
   public boolean a(aCZ var1, Wa var2, aCU var3) {
      if (this.czn != null && this.czn.buO()) {
         aCX var4 = db.getInstance().eY();
         aNM var5 = var4.a(this.id, aNH.WINGS);
         aOa var6 = var5.bHy();
         aNR var7 = var5.bHz();
         db.iW.aes();
         db.iW.aeq();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.aeo();
         db.iW.adW();
         if (var1.cB()) {
            var2.a(Wa.a.BIPED_BODY, 0.0625F);
         }

         float var8 = 1.0F;
         long var9 = System.currentTimeMillis();
         if (xt.Sb) {
            switch (this.id) {
               case 15:
               case 17:
               case 20:
               case 21:
               case 22:
               case 23:
               case 24:
               case 25:
               case 27:
               case 29:
               case 30:
                  this.czm = 1000.0;
                  break;
               case 16:
               case 26:
               case 32:
                  this.czm = 500.0;
                  break;
               case 18:
               case 19:
               case 28:
               case 31:
               case 33:
               case 34:
               case 35:
               case 36:
               case 37:
               case 38:
               case 39:
               case 40:
               case 41:
               case 42:
               case 43:
               case 44:
               case 45:
               case 46:
               case 47:
               case 48:
               case 49:
               case 50:
               case 51:
               case 52:
               default:
                  this.czm = 1000.0;
                  break;
               case 53:
               case 54:
               case 55:
                  this.czm = 250.0;
            }
         } else if (!db.minecraft.Vs()) {
            this.czm = (var9 - this.czl + this.czm) % 10000.0;
         }

         this.czl = var9;
         var8 = (float)(var8 + this.czm / 2000.0);
         var8 = net.badlion.a.aip.cW(var8);
         float var11 = var8 * (float) Math.PI * 2.0F;
         float var12 = 0.1F;
         if (var6.getScale() != 1.0F) {
            var12 = var6.getScale();
         }

         db.iW.r(var12, var12, var12);
         float var13 = var1.lL() ? var7.bIf() : 0.0F;
         float var14 = var1.lL() ? var7.bIg() : 0.0F;
         float var15 = var1.bsZ() ? var7.bIh() : 0.0F;
         db.iW.s(-1.0F + var6.bpo(), 2.0F + var6.bpp() + var13, 2.0F + var6.bpq() + var15 + var14);
         if (var1.lL()) {
            db.iW.A(30.0F, 1.0F, 0.0F, 0.0F);
         }

         db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
         float var16 = db.getInstance().getActiveModProfile().getBetterframesConfig().getActualWingsScale();
         db.iW.r(var16, var16, var16);
         db.iW.aei();
         float var17 = var7.bIl();
         byte var18 = 30;
         aDC.cve.set((float)var1.btb(), (float)var1.btc(), (float)var1.btd());

         for (int var19 = 0; var19 < 2; var19++) {
            db.iW.aes();
            db.iW.s(var7.bIi(), var7.bIj(), var7.bIi());
            float var20 = var17 - (float)XG.cos(var11) * var18;
            db.iW.A(var20, 0.0F, 1.0F, 0.0F);
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            if (this.czo != null) {
               if (var19 == 1) {
                  var4.Q(var3);
               }

               db.iW.q(1.0F, 1.0F, 1.0F);
               this.czn.aj(var3);
            }

            db.getInstance().eY().W(var3);
            aDC.cvy = true;
            if (this.czo != null) {
               String var21 = "";
               if (var5.bHH() != null) {
                  int var22 = var4.a(var5, var3.brv(), var3.bru());
                  if (var22 != -1) {
                     var21 = var4.a(var5, var22);
                  }
               } else {
                  var21 = var4.a(var5);
               }

               var21 = var21 + "-overlay";
               if (db.jl.lZ(var21)) {
                  this.czo.aj(var3);
               }
            } else {
               this.czn.aj(var3);
            }

            aDC.cvy = false;
            db.iW.aet();
            if (var7.bIm()) {
               db.iW.s(2.0F, 0.0F, 0.0F);
            }

            db.iW.r(-1.0F, 1.0F, 1.0F);
            if (var19 == 0) {
               db.iW.de(1028);
            }

            this.czg.o(new aFs.a(var3, var1, var20, 0.0F, var19 == 0));
         }

         aDC.cve.set(0.0F, 0.0F, 0.0F);
         db.iW.adV();
         db.iW.de(1029);
         db.iW.aep();
         db.iW.aet();
         return true;
      } else {
         return false;
      }
   }
}
