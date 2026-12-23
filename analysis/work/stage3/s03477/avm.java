package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class avm implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   avm(net.badlion.a.ava var1) {
      this.civ = var1;
   }

   public void g(MutableBoolean var1) {
      if (var1.booleanValue()) {
         this.civ.lock();
      } else {
         this.civ.unlock();
      }
   }
}
