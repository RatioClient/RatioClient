package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class atH implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   atH(atE var1) {
      this.cfo = var1;
   }

   public void g(MutableBoolean var1) {
      if (var1.booleanValue()) {
         this.cfo.bgB();
      } else {
         atE.a(this.cfo, net.badlion.a.aui.VERTICAL);
         this.cfo.unlock();
      }
   }
}
