package net.badlion.a;
import mc.*;

import java.util.List;

public class LB {
   private int arY = 0;
   private int arZ = -1;
   private long asa = 0L;
   private double asb = 0.0;

   public int getScroll() {
      return this.arY;
   }

   private double Md() {
      long var1 = System.currentTimeMillis();
      if (var1 > this.asa) {
         return this.arY;
      } else {
         double var3 = XG.sin((Math.PI / 2) * (1.0 - (this.asa - var1) / 100.0));
         return this.asb + var3 * (this.arY - this.asb);
      }
   }

   private void Me() {
      this.asb = this.Md();
      this.asa = System.currentTimeMillis() + 100L;
   }

   public int bz(int var1) {
      if (var1 < this.arY) {
         this.Me();
         this.arY = var1;
      }

      return this.arY;
   }

   public void bA(int var1) {
      if (var1 == -1 || this.arZ != var1) {
         this.arZ = var1;
         this.arY = 0;
         this.asa = 0L;
      }
   }

   public void Mf() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Va var2 = var1.Zb();
         if (var2 != null && db.minecraft.US() != null && db.minecraft.Vo() != 0) {
            this.Me();
            this.arY = this.arY + -db.minecraft.Vo() / 120;
            this.arY = Math.max(0, this.arY);
         }
      }
   }

   public <T> List<T> t(List<T> var1) {
      dF var2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      if (!var2.getScrollableTooltip().isFalse() && !var2.getScrollableTooltipSmooth().isTrue()) {
         int var3 = db.jK.bz(var1.size());
         if (var3 != -1) {
            var1 = var1.subList(
               var3, Math.min(var1.size(), var3 + (var2.getScrollableSizeLimit().isTrue() ? var2.getScrollableMaxHeight().intValue() : var1.size()))
            );
         }

         return var1;
      } else {
         return var1;
      }
   }

   public int bB(int var1) {
      dF var2 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      if (var2.getScrollableTooltipSmooth().isFalse()) {
         return 0;
      } else {
         int var3 = var1 * 10;
         int var4 = (int)(this.Md() * 10.0);
         int var5 = var3 + 8 - db.minecraft.UK();
         if (var5 < 0) {
            this.arY = 0;
            return 0;
         } else {
            this.arY = Math.min(this.arY, var5 / 10 + 1);
            return var4 > var5 ? -var5 : -var4;
         }
      }
   }

   public boolean Mg() {
      dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      return var1.getScrollableTooltipSmooth().isTrue() ? false : this.getScroll() > 0;
   }
}
