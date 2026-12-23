package net.badlion.a;
import mc.*;

class sW implements Iq.a {
   sW(sA var1, age var2) {
      this.NK = var1;
      this.NM = var2;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      He var3 = (He)var1;
      sA.a(this.NK, var3);
      if (!this.NM.azm().equals(var3.FK())) {
         agC var4 = this.NM.gc(var3.FK());
         this.NM.gb(var3.FK());
         this.NM.a(var4);
      }
   }
}
