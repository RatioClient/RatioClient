package net.badlion.clientcommon.hooks;
import mc.*;

import net.badlion.a.Uu;
import net.badlion.a.WJ;
import net.badlion.a.XT;
import net.badlion.a.Yc;
import net.badlion.a.aLN;
import net.badlion.a.db;

public class j {
   public static final WJ aoO = db.jd.dY("blc/textures/white.png");
   public static boolean aoP = true;
   public static boolean aoQ = false;

   private j() {
   }

   public static boolean a(Yc var0, float var1, Uu var2, boolean var3, float var4, float var5) {
      aLN[] var6 = db.jU.bFY();
      if (var0 != null && var6 != null) {
         int var7 = b(var0.ani());
         int var8 = var7 - db.jU.bFZ();
         if (var8 >= 0 && var8 < var6.length) {
            aLN var9 = var6[var8];
            return var9 == null ? false : var9.a(var0, var1, var2, var3, var4, var5);
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static int b(XT var0) {
      int var1 = var0.getId();
      if (var1 == Integer.MIN_VALUE) {
         var1 = 0;
      }

      return var1;
   }
}
