package net.badlion.a;
import mc.*;

class Zb implements net.badlion.clientcommon.util.cx<Boolean> {
   Zb(YY var1, Zk var2) {
      this.aSm = var1;
      this.aSj = var2;
   }

   public void f(Boolean var1) {
      YY.aoz().update(var1);
      if (this.aSj.aoO() != null) {
         this.aSj.aoO().update(var1);
      }
   }
}
