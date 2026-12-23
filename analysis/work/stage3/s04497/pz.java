package net.badlion.a;
import mc.*;

class pz implements net.badlion.clientcommon.util.cx<String> {
   pz(py var1) {
      this.Kq = var1;
   }

   public void av(String var1) {
      py.a(this.Kq, System.currentTimeMillis());
      VJ var2 = null;

      for (VJ var4 : db.jf.adq()) {
         if (var1.equals(var4.Vy())) {
            var2 = var4;
            break;
         }
      }

      if (var2 != null) {
         py.a(this.Kq, System.currentTimeMillis() - 1000L);
         py.a(this.Kq, var2);
         db.jf.c(var2);
      } else {
         py.a(this.Kq, db.jf.o("Server", var1));
      }
   }
}
