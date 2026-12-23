package net.badlion.a;
import mc.*;

class auJ implements net.badlion.clientcommon.util.cx<aHf> {
   auJ(auG var1) {
      this.cie = var1;
   }

   public void c(aHf var1) {
      if (var1 instanceof auV) {
         auV var2 = (auV)var1;
         auG.b(this.cie).remove(var2);
         auG.a(this.cie, var2);
         this.cie.gF(true);
      }
   }
}
