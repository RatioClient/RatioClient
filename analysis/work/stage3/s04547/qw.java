package net.badlion.a;
import mc.*;

class qw implements At.a {
   qw(qt var1) {
      this.LB = var1;
   }

   @Override
   public void onClick() {
      try {
         int var1 = qt.b(this.LB).getIndex();
         String var2 = (String)qt.c(this.LB).get(var1);
         if (var2 != null && !var2.isEmpty()) {
            db.minecraft.dI(var2);
         }
      } catch (Exception var3) {
         qt.qI().catching(var3);
      }
   }
}
