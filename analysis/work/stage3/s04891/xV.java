package net.badlion.a;
import mc.*;

class xV implements net.badlion.clientcommon.util.cx<IR> {
   xV(xU var1, IS var2) {
      this.St = var1;
      this.Sg = var2;
   }

   public void d(IR var1) {
      this.St.Sq.i(var1);
      this.St.Sq.setTitle(var1.getName());
      xU.a(this.St, var1);
      this.Sg.cE(var1.getName());
      db.getInstance().fu().O(var1.getName());
      db.getInstance().fB();
      this.St.yl();
   }
}
