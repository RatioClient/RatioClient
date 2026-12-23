package net.badlion.a;
import mc.*;

import java.util.List;

public class amI {
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.enableVisitorCopperValues.getValue();
   }

   public void a(amF.a var1, List<String> var2) {
      int var3 = var1.aNH();

      for (int var4 = 0; var4 < var2.size(); var4++) {
         String var5 = (String)var2.get(var4);
         String var6 = WY.getTextWithoutFormattingCodes(var5).trim();

         for (amJ var8 : var1.aNI()) {
            if (var6.contains(var8.getName())) {
               var2.set(var4, var5 + " " + this.N(var3));
            }
         }

         if (var6.contains("Garden Experience")) {
            var2.set(var4, var5 + " " + this.M((float)var3 / var1.aNJ()));
         }

         if (var6.contains("Copper")) {
            var2.set(var4, var5 + " " + this.M((float)var3 / var1.aNK()));
         }
      }
   }

   private String M(double var1) {
      return WY.GRAY + "(" + WY.GOLD + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.g(var1, 1) + WY.GRAY + " per)";
   }

   private String N(double var1) {
      return WY.GRAY + "(" + WY.GOLD + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.g(var1, 1) + WY.GRAY + ")";
   }
}
