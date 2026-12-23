package net.badlion.clientcommon.hooks;
import mc.*;

import net.badlion.a.WF;
import net.badlion.a.db;
import net.badlion.a.yQ;
import net.badlion.a.zh;

public class h {
   public static boolean KT() {
      yQ var0 = db.getInstance().fI();
      zh var1 = var0.zY();
      if (var1 == null) {
         return false;
      } else {
         byte var2 = 0;
         byte var3 = 0;
         int var4 = db.minecraft.UH();
         int var5 = db.minecraft.UI();
         float var6 = 2.0F;
         boolean var7 = db.minecraft.Vv().getId() == -1 || WF.aic() || WF.aie();
         if (var1.AD() && !var7) {
            var1.b(db.minecraft.Vv().getId(), var2, var3, var4, var5);
            var1.an(var6);
            var1.c(db.minecraft.Vv().getId(), var2, var3, var4, var5);
         } else {
            var1.a(var6, var2, var3, var4, var5);
         }

         return true;
      }
   }
}
