package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class Zc implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   Zc(YY var1, Zo var2) {
      this.aSm = var1;
      this.aSk = var2;
   }

   public void g(MutableBoolean var1) {
      YY.aoz().update(var1.booleanValue());
      if (this.aSk.Dw() != null) {
         this.aSk.Dw().update(var1);
      }
   }
}
