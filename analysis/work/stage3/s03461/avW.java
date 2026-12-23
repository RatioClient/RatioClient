package net.badlion.a;
import mc.*;

class avW implements Iq.a {
   avW(avQ var1) {
      this.cjs = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      avQ.a(this.cjs, true);
      avQ.b(this.cjs).setValue(var2);
   }
}
