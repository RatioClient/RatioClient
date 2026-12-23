package net.badlion.a;
import mc.*;

class ase implements net.badlion.clientcommon.util.cx<Object> {
   ase(asd var1) {
      this.bWa = var1;
   }

   @Override
   public void update(Object var1) {
      f var2 = this.bWa.aDS();
      if (this.bWa.mz() instanceof i) {
         gy.a((i)this.bWa.mz());
      }

      f var3 = this.bWa.mz();
      if (var3 != null) {
         boolean var4 = var1 instanceof String && var1.equals("init");
         if (var4) {
            asd.c(this.bWa).setSize(asd.a(this.bWa), asd.b(this.bWa));
            double var9 = var3.getWidth() * ((double)var2.getWidth() / var2.getHeight() / ((double)var3.getWidth() / var3.getHeight()));
            var3.setSize((int)Math.round(var9), var3.getHeight());
         } else {
            double var5 = (double)var3.getWidth() / var2.getWidth();
            double var7 = (double)var3.getHeight() / var2.getHeight();
            asd.d(this.bWa).setSize(asd.a(this.bWa), asd.b(this.bWa));
            var3.setSize((int)Math.round(var2.getWidth() * var5), (int)Math.round(var2.getHeight() * var7));
         }
      }
   }
}
