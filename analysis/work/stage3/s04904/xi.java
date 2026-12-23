package net.badlion.a;
import mc.*;

class xi implements At.a {
   xi(xa var1) {
      this.RV = var1;
   }

   @Override
   public void onClick() {
      String var1 = this.RV.RL.Eg().DU();
      if (!var1.isEmpty() && var1.length() <= 16) {
         xa.a(this.RV, var1);
      }
   }
}
