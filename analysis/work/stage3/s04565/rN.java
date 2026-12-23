package net.badlion.a;
import mc.*;

class rN implements At.a {
   rN(rM var1, YK var2) {
      this.MC = var1;
      this.Mn = var2;
   }

   @Override
   public void onClick() {
      if (!rM.a(this.MC).contains(this.Mn.getInternalName())) {
         rM.a(this.MC).add(this.Mn.getInternalName());
      } else {
         rM.a(this.MC).remove(this.Mn.getInternalName());
      }

      rM.a(this.MC, rM.b(this.MC).Eg().DU());
   }
}
