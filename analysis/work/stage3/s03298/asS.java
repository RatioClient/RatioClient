package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class asS implements Function<Boolean, Boolean> {
   asS(asQ var1) {
      this.bYg = var1;
   }

   public Boolean d(Boolean var1) {
      if (var1 && this.bYg.a(asV.LOCK_ITEMS_IN_INVENTORY)) {
         Us var2 = db.minecraft;
         Wr var3 = var2.US();
         UP var4 = var2.UP();
         if (var4.Zs() != XV.SURVIVAL) {
            return var1;
         } else {
            int var5 = -1;
            if (var3 == null) {
               if (!var4.YD().isEmpty()) {
                  var5 = var4.YF().abn();
               }
            } else if (var3.afJ().isInventoryType()) {
               Vk var6 = var3.afS();
               if (var6 != null && var6.abt() instanceof Vi) {
                  var5 = var6.kX();
               }
            }

            if (var5 != -1 && !asQ.a(this.bYg).add(var5)) {
               asQ.a(this.bYg).remove(var5);
            }

            return true;
         }
      } else {
         return var1;
      }
   }
}
