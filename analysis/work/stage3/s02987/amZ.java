package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amZ {
   private static final Logger LOGGER = LogManager.getLogger(amZ.class);
   private static final aCN bro = new aCN(1.0F, 0.0F, 0.0F, 1.0F);
   private static final aCN bzC = new aCN(1.0F, 0.5F, 0.0F, 1.0F);
   private static final aCN bzD = new aCN(1.0F, 1.0F, 0.0F, 1.0F);
   private static final aCN brp = new aCN(0.0F, 1.0F, 0.0F, 1.0F);
   private static final int Y = 79;
   private final int x;
   private final int z;
   private amZ.a bzE = amZ.a.EMPTY;
   private int bzF = 0;

   public amZ(int var1, int var2) {
      this.x = var1;
      this.z = var2;
   }

   public void reset() {
      this.bzE = amZ.a.EMPTY;
      this.bzF = 0;
   }

   public void update() {
      for (UI var2 : db.minecraft.kA().getEntities()) {
         if (var2.zM() && var2.WL() && !var2.isDead() && var2.WN() != null && !(Math.abs(var2.lO() - this.x) + Math.abs(var2.lQ() - this.z) > 1.0)) {
            String var3 = WY.getTextWithoutFormattingCodes(var2.WN());
            if (var3.equals("PROGRESS: COMPLETE")) {
               this.bzE = amZ.a.BUILDING;
               this.bzF = 100;
            } else if (var3.startsWith("PROGRESS: ")) {
               this.bzE = amZ.a.BUILDING;
               String var4 = var3.split(" ")[1].replace("%", "");

               try {
                  this.bzF = Integer.parseInt(var4);
               } catch (NumberFormatException var6) {
                  LOGGER.error("Failed to parse building progress!");
               }
            }

            if (var3.equals("✓ SUPPLIES RECEIVED ✓")) {
               this.bzE = amZ.a.FULL;
            }
         }
      }
   }

   public void cM(float var1) {
      if (!db.getInstance().getActiveModProfile().getSkyblockAddons().showKuudraSupplyPiles.isFalse()
         && this.bzE != amZ.a.FULL
         && (this.bzE != amZ.a.BUILDING || this.bzF != 100)) {
         aCN var2;
         if (this.bzE == amZ.a.BUILDING && this.bzF > 90) {
            var2 = brp;
         } else if (this.bzE == amZ.a.BUILDING && this.bzF > 65) {
            var2 = bzD;
         } else if (this.bzE == amZ.a.BUILDING && this.bzF > 50) {
            var2 = bzC;
         } else {
            var2 = bro;
         }

         net.badlion.clientcommon.util.ci.a(this.x - 0.5, 0.0, this.z - 0.5, var2, true, var1);
      }
   }

   public void dg(float var1) {
      if (!db.getInstance().getActiveModProfile().getSkyblockAddons().kuudraCleanVisuals.isFalse()) {
         if (this.bzE == amZ.a.BUILDING) {
            if (this.bzF != 100) {
               String var2;
               if (this.bzF > 90) {
                  var2 = WY.GREEN.toString();
               } else if (this.bzF > 65) {
                  var2 = WY.YELLOW.toString();
               } else if (this.bzF > 50) {
                  var2 = WY.GOLD.toString();
               } else {
                  var2 = WY.RED.toString();
               }

               net.badlion.clientcommon.util.ci.a(this.x, 80.0, this.z, var2 + this.bzF + "%", false, true, false, var1);
            }
         }
      }
   }

   public boolean aOI() {
      return this.bzE == amZ.a.FULL;
   }

   public int aOJ() {
      return this.bzF;
   }

   public double g(double var1, double var3) {
      return Math.pow(this.x - var1, 2.0) + Math.pow(this.z - var3, 2.0);
   }

   public double getX() {
      return this.x;
   }

   public double lg() {
      return this.z;
   }

   private static enum a {
      EMPTY,
      FULL,
      BUILDING;
   }
}
