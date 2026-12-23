package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;

public class aqC extends yM {
   private final zt bOO;
   private String bOP;
   private int bOQ;

   public aqC(String var1) {
      this.bOP = var1;
      this.bQ("skyblock-spiritleap-overlay");
      this.p(this.bOO = new zt().bT("spirit-leap-buttons-container"));
      alw var2 = ais.bhD.aJA().orElse(null);
      if (var2 != null) {
         alj var3 = db.getInstance().getActiveModProfile().getSkyblockAddons().aCJ().fx(1);
         this.p(new aqA(var2, var3, var1x -> this.jr(var1x.fs(false))));
      }

      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.aWG();
   }

   private void aWG() {
      if (ais.bhD.aJA().isPresent()) {
         alw var1 = ais.bhD.aJA().get();
         this.bOO.Bj().Bi();
         this.bOO.Bi();
         this.bOQ = 0;
         ArrayList var2 = new ArrayList();

         for (alB var4 : var1.aKO()) {
            if (!var4.lb()) {
               if (!var4.isDead() && var4.aJD() != null) {
                  this.bOQ++;
               }

               aqE var5 = new aqE(var4, var4.fs(false).equals(this.bOP));
               var2.add(var5);
               var5.f(() -> this.jr(var4.fs(false)));
            }
         }

         var2.sort(Comparator.comparing(aqE::getName));

         for (aqE var7 : var2) {
            this.bOO.y(var7);
         }

         this.bOO.Bl();
      }
   }

   private void jr(String var1) {
      if (db.minecraft.US() != null && db.minecraft.UP() != null && db.minecraft.UP().Zb() != null) {
         Va var2 = db.minecraft.UP().Zb();

         for (int var3 = 0; var3 < var2.ZV(); var3++) {
            Vg var4 = var2.cJ(var3);
            if (!var4.isEmpty() && var4.aaG()) {
               String var5 = WY.getTextWithoutFormattingCodes(var4.getDisplayName());
               if (var5.equals(var1) || var5.endsWith(" " + var1)) {
                  db.minecraft.US().dp(var3);
                  return;
               }
            }
         }
      }
   }

   @Override
   public void Y(boolean var1) {
      db.minecraft.UP().Zi();
   }

   public void KO() {
      if (ais.bhD.aJA().isPresent()) {
         alw var1 = ais.bhD.aJA().get();
         int var2 = 0;

         for (alB var4 : var1.aKO()) {
            if (!var4.lb() && !var4.isDead() && var4.aJD() != null) {
               var2++;
            }
         }

         if (var2 != this.bOQ) {
            this.aWG();
         }
      }
   }

   public void js(String var1) {
      this.bOP = var1;
      this.aWG();
   }
}
