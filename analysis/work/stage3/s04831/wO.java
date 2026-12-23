package net.badlion.a;
import mc.*;

import java.util.Collection;

public abstract class wO extends yM {
   public wO() {
      zu var1;
      this.c(
         new zu[]{
            ((Ab)new Ab().bT("side-settings-anchor"))
               .d(
                  new zu[]{
                     var1 = ((Ab)new Ab().bT("side-settings-main-container")).l(this.xJ()),
                     ((AC)((AC)((AC)new AC("side-settings-left-icon", gP.vA).c(new yZ(300L, 100L))).c(new za(-100.0F, 0.0F, 500L))).f(new wP(this)))
                        .b(Ae.a.BOTH)
                        .y(new II(LC.b("Click to close")).a(IJ.a.LEFT))
                  }
               )
         }
      );
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(new za(-var1.width, 0.0F, 200L));
      this.b(new zb(-var1.width, 0.0F, 200L));
      this.aQ(true);
   }

   protected abstract Collection<zu<?>> xJ();

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4 && !this.H(var1, var2)) {
         this.zq();
      }

      return var4;
   }
}
