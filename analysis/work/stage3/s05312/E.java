package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.gy;

class E implements net.badlion.clientcommon.util.cx<Object> {
   E(D var1) {
      this.caj = var1;
   }

   @Override
   public void update(Object var1) {
      net.badlion.a.f var2 = this.caj.aDS();
      if (this.caj.mz() instanceof net.badlion.a.i) {
         gy.a((net.badlion.a.i)this.caj.mz());
      }

      net.badlion.a.f var3 = this.caj.mz();
      if (var3 != null) {
         if (var1 instanceof String && var1.equals("init")) {
            this.caj.defaultBox.setSize(D.a(this.caj), D.b(this.caj));
            double var8 = var3.getHeight() / ((double)var2.getWidth() / var2.getHeight() / ((double)var3.getWidth() / var3.getHeight()));
            var3.setSize(var3.getWidth(), (int)Math.round(var8));
         } else {
            double var4 = (double)var3.getWidth() / var2.getWidth();
            double var6 = (double)var3.getHeight() / var2.getHeight();
            this.caj.defaultBox.setSize(D.a(this.caj), D.b(this.caj));
            var3.setSize((int)Math.round(var2.getWidth() * var4), (int)Math.round(var2.getHeight() * var6));
         }
      }
   }
}
