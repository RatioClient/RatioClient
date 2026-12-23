package net.badlion.a;
import mc.*;

class aA implements net.badlion.clientcommon.util.ac<Qd> {
   aA(av var1) {
      this.eQ = var1;
   }

   public void a(Qd var1) {
      if (var1.TO() != null && !var1.Tw()) {
         avs var2 = this.eQ.D(var1.getId());
         if (var2.a()) {
            var1.TO().onChange(var1.TK());
            var1.t(var1.TK());
            var2.j = var1.getText();
         }
      }
   }
}
