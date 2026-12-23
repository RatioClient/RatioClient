package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.gy;

class aa implements net.badlion.clientcommon.util.cx<Object> {
   aa(Z var1) {
      this.cba = var1;
   }

   @Override
   public void update(Object var1) {
      Z.a(this.cba);
      if (this.cba.mz() instanceof net.badlion.a.i && (!(var1 instanceof String) || !var1.equals("init"))) {
         gy.a((net.badlion.a.i)this.cba.mz());
      }

      net.badlion.a.f var2 = this.cba.aDS();
      net.badlion.a.f var3 = this.cba.mz();
      if (var3 != null) {
         if (var1 instanceof String && var1.equals("init")) {
            Z.b(this.cba);
            if (var3 instanceof net.badlion.a.i) {
               Z.a(this.cba, true);
               return;
            }

            Z.c(this.cba);
         } else {
            double var4 = (double)var3.getWidth() / var2.getWidth();
            double var6 = (double)var3.getHeight() / var2.getHeight();
            Z.b(this.cba);
            var3.setSize((int)Math.round(var2.getWidth() * var4), (int)Math.round(var2.getHeight() * var6));
         }
      }
   }
}
