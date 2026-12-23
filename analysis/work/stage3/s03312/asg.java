package net.badlion.a;
import mc.*;

class asg implements net.badlion.clientcommon.util.cx<Object> {
   asg(asf var1) {
      this.bWd = var1;
   }

   @Override
   public void update(Object var1) {
      f var2 = this.bWd.aDS();
      if (this.bWd.mz() instanceof i) {
         gy.a((i)this.bWd.mz());
      }

      f var3 = this.bWd.mz();
      if (var3 != null) {
         if (var1 instanceof String && var1.equals("init")) {
            asf.a(this.bWd);
            double var8 = var3.getWidth() * ((double)var2.getWidth() / var2.getHeight() / ((double)var3.getWidth() / var3.getHeight()));
            var3.setSize((int)Math.round(var8), var3.getHeight());
         } else {
            double var4 = (double)var3.getWidth() / var2.getWidth();
            double var6 = (double)var3.getHeight() / var2.getHeight();
            asf.a(this.bWd);
            var3.setSize((int)Math.round(var2.getWidth() * var4), (int)Math.round(var2.getHeight() * var6));
         }
      }
   }
}
