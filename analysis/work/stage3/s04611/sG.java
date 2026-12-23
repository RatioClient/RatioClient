package net.badlion.a;
import mc.*;

class sG implements At.a {
   sG(sA var1) {
      this.NK = var1;
   }

   @Override
   public void onClick() {
      agC var1 = db.getInstance().fC().ayj().azl();
      ahE var2 = var1.aAo();
      if (sA.a(this.NK).FG() == null) {
         long var3 = sA.a(this.NK).getLongValue();
         int var5 = sA.b(this.NK) ? db.minecraft.Vj().Wy() : -1;
         if (sA.e(var3)) {
            return;
         }

         int var6 = db.minecraft.kA().ani().getId();
         var1.a(var3, sA.c(this.NK), var5, var6);
      } else {
         var1.b(var2, sA.a(this.NK).FG());
         sA.a(this.NK).FE();
      }

      var2.aBa();
      var2.update();
   }
}
