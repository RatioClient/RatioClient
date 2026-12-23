package net.badlion.a;
import mc.*;

import java.util.HashSet;
import java.util.Set;

public class aoi extends aiP {
   private static final char[] bDE = new char[]{'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H'};
   private final At.a bDF = () -> {
      if (this.aRf() && this.aax()) {
         db.minecraft.UP().dP("/pc BLC 2P SOUL: " + this.aRe());
      }
   };
   private final Set<Integer> bDG = new HashSet<>();
   @aiG
   private final ajZ.a bDH = new ajZ.a().aHU().aHW().a(ake.CONTAINS, "BLC 2P SOUL: ").a((var1, var2) -> {
      this.bDG.clear();
      String var3 = var1.bqz.split("BLC 2P SOUL: ")[1];
      String[] var4 = var3.split("\\|");

      for (String var8 : var4) {
         if (var8.length() == 2) {
            char var9 = var8.charAt(0);
            char var10 = var8.charAt(1);
            int var11 = -1;
            int var12 = -1;

            for (int var13 = 0; var13 < bDE.length; var13++) {
               if (var9 == bDE[var13]) {
                  var11 = var13;
               }
            }

            try {
               var12 = Integer.parseInt(String.valueOf(var10));
            } catch (NumberFormatException var14) {
            }

            if (var11 != -1 && var12 != -1) {
               this.bDG.add(var11 + 1 + var12 * 9);
            }
         }
      }
   });

   @aiG
   private void e(fT var1) {
      if (this.aRf()) {
         if (this.aax()) {
            ais.bia.aVY().d("Send Solution To Party Chat", this.bDF);
         }
      }
   }

   private String aRe() {
      StringBuilder var1 = new StringBuilder();
      UZ var2 = (UZ)db.minecraft.UP().Zb();
      boolean var3 = true;

      for (int var4 = 0; var4 < 8; var4++) {
         for (int var5 = 0; var5 < 5; var5++) {
            Vg var6 = var2.cJ(var4 + 1 + (var5 + 1) * 9);
            if (!var6.isEmpty() && var6.aaG() && WY.getTextWithoutFormattingCodes(var6.getDisplayName()).startsWith("Button")) {
               if (!var3) {
                  var1.append("|");
               }

               var1.append(bDE[var4]).append(var5 + 1);
               var3 = false;
            }
         }
      }

      return var1.toString();
   }

   private boolean aRf() {
      if (db.minecraft.UP() != null && db.minecraft.UP().Zb() != null && db.minecraft.UP().Zb() instanceof UZ) {
         ais var1 = aiP.getSkyblockAddons();
         if (var1.twoPlayerEnigmaPuzzleEnabled.isFalse()) {
            return false;
         } else {
            String var2 = asA.bbb().orElse(null);
            return var2 != null && var2.startsWith("2 Players Soul");
         }
      } else {
         return false;
      }
   }

   private boolean aax() {
      return asA.bbb().get().endsWith("Beacon");
   }

   public void a(int var1, float var2, float var3, Vg var4) {
      ais.bij.a(var1, var2, var3, var4);
      ais.bik.a(var1, var2, var3, var4);
      ais.bit.a(var2, var3, var1);
      aiP.getSkyblockAddons().aDD().a(var1, var2, var3, var4);
      aiP.getSkyblockAddons().riftWizardman4InARow.a(var1, var2, var3, var4);
      if (var4 != null && !var4.isEmpty() && var4.kC() != null && var4.kC().aad()) {
         if (this.bDG.contains(var1)) {
            if (this.aRf() && !this.aax()) {
               gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, new aCN(1.0F, 0.0F, 0.0F, 1.0F));
            }
         }
      }
   }
}
