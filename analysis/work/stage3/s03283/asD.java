package net.badlion.a;
import mc.*;

import java.util.ArrayList;

public class asD {
   public static String[] a(String[] var0, String var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!var2.isEnabled() || !asw.isOnSkyblock() || var2.warpTabComplete.isFalse()) {
         return var0;
      } else if (var1 != null && var1.startsWith("/warp ")) {
         String[] var3 = var1.split(" ");
         String var4 = null;
         if (var3.length > 1) {
            var4 = var3[1];
         }

         ArrayList var5 = new ArrayList();
         if (var4 == null) {
            for (apt var9 : apt.values()) {
               var5.add(var9.getWarpName());
            }
         } else {
            for (apt var13 : apt.values()) {
               if (var13.getWarpName().equals(var4)) {
                  break;
               }

               if (var13.getWarpName().startsWith(var4)) {
                  var5.add(var13.getWarpName());
               }
            }
         }

         return var5.toArray(new String[0]);
      } else {
         return var0;
      }
   }
}
