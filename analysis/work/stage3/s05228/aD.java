package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.gy;
import net.badlion.clientcommon.util.cx;

class aD implements cx<Object> {
   aD(aC var1) {
      this.bLR = var1;
   }

   @Override
   public void update(Object var1) {
      net.badlion.a.f var2 = this.bLR.aDS();
      if (this.bLR.mz() instanceof net.badlion.a.i) {
         gy.a((net.badlion.a.i)this.bLR.mz());
      }

      net.badlion.a.f var3 = this.bLR.mz();
      if (var3 != null) {
         if (var1 instanceof String && var1.equals("init")) {
            aC.c(this.bLR).setSize(aC.a(this.bLR), aC.b(this.bLR));
            double var8 = var3.getWidth() * ((double)var2.getWidth() / var2.getHeight() / ((double)var3.getWidth() / var3.getHeight()));
            var3.setSize((int)Math.round(var8), var3.getHeight());
         } else {
            double var4 = (double)var3.getWidth() / var2.getWidth();
            double var6 = (double)var3.getHeight() / var2.getHeight();
            aC.d(this.bLR).setSize(aC.a(this.bLR), aC.b(this.bLR));
            var3.setSize((int)Math.round(var2.getWidth() * var4), (int)Math.round(var2.getHeight() * var6));
         }
      }
   }
}
