package net.badlion.a;
import mc.*;

class rO implements net.badlion.clientcommon.util.co<Boolean> {
   rO(rM var1, YK var2) {
      this.MC = var1;
      this.Mn = var2;
   }

   public Boolean oX() {
      return rM.a(this.MC).contains(this.Mn.getInternalName());
   }
}
