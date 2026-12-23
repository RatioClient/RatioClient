package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public abstract class ns implements net.badlion.a.nt {
   public int a(@NotNull net.badlion.a.nt var1) {
      int var2 = 0;
      int var3 = 0;
      var2 += this.isFavorite() ? 1 : 0;
      var3 += var1.isFavorite() ? 1 : 0;
      if (asw.isOnSkyblock()) {
         if (this instanceof nj) {
            var2 += ((nj)this).sy() instanceof ais ? 2 : 0;
         }

         if (var1 instanceof nj) {
            var3 += ((nj)var1).sy() instanceof ais ? 2 : 0;
         }
      }

      int var4 = Integer.compare(var3, var2);
      if (var4 == 0 && db.getInstance().getActiveModProfile().getBetterframesConfig().getEnhancedModSorting().booleanValue()) {
         var2 += this.isEnabled() ? 1 : 0;
         var3 += var1.isEnabled() ? 1 : 0;
         var4 = Integer.compare(var3, var2);
      }

      if (var4 == 0) {
         var4 = this.getDisplayName().compareTo(var1.getDisplayName());
      }

      return var4;
   }
}
