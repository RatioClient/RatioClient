package net.badlion.a;
import mc.*;

class uI implements net.badlion.clientcommon.util.cx<uT.a> {
   uI(uB var1) {
      this.Pq = var1;
   }

   public void b(uT.a var1) {
      this.Pq.PL = var1;
      this.Pq.xf();
      db.getInstance().fu().a(var1);
   }
}
