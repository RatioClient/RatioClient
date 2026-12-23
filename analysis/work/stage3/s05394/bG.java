package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.MT;
import net.badlion.a.aCN;
import net.badlion.a.gc;

class bG implements gc.a {
   bG(bF var1, boolean var2, int var3, float var4) {
      this.cdg = var1;
      this.cdd = var2;
      this.cde = var3;
      this.cdf = var4;
   }

   @Override
   public int a(String var1, int var2, aCN var3) {
      if (var1 != null) {
         return this.cdd
            ? (int)(net.badlion.a.db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, this.cde * this.cdf, var1) / this.cdf)
            : net.badlion.a.db.minecraft.UO().cq(var1);
      } else {
         return 0;
      }
   }
}
