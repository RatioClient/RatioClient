package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;

class auT implements net.badlion.clientcommon.util.cx {
   final net.badlion.a.auG cie;

   auT(auG var1) {
      this.cie = var1;
   }

   public void g(MutableBoolean var1) {
      if (var1.booleanValue()) {
         this.cie.lock();
      } else {
         this.cie.unlock();
      }

      this.cie.gF(false);
   }

   public void update(Object var1) {
      this.g((MutableBoolean)var1);
   }
}
