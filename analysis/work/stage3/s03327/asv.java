package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.regex.Pattern;

public class asv {
   private static final Pattern bWY = Pattern.compile(":");
   private static String CU = "";

   public static String baP() {
      return CU;
   }

   public static void baQ() {
      CU = "";
   }

   public static boolean baR() {
      ais var0 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var0.isEnabled() && var0.guiSearch.isTrue() && asw.isOnSkyblock();
   }

   public static void a(String var0, Vg var1, int var2, int var3) {
      if (var1 != null && !var1.isEmpty() && baR()) {
         CU = var0;
         var0 = var0.toLowerCase(Locale.ROOT);
         if (!var0.isEmpty()) {
            ais var4 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            aCN var5 = var4.guiSearchColor;
            if (!var0.contains(":")) {
               if (var1.getDisplayName().toLowerCase(Locale.ROOT).contains(var0)) {
                  gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, var5);
               }
            } else {
               boolean var6 = false;
               String[] var7 = bWY.split(var0);
               if (var7.length >= 2) {
                  String var8 = var7[0];
                  String var9 = var7[1].trim();
                  if (!var9.isEmpty()) {
                     if (var8.equals("lore")) {
                        for (String var11 : var1.dB(false)) {
                           var11 = net.badlion.clientcommon.util.bZ.parseString(var11.toUpperCase(Locale.ROOT)).toLowerCase(Locale.ROOT);
                           if (var11.contains(var9)) {
                              var6 = true;
                              break;
                           }
                        }
                     }

                     if (var6) {
                        gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, var5);
                     }
                  }
               }
            }
         }
      }
   }
}
