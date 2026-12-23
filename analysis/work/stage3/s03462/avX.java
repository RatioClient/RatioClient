package net.badlion.a;
import mc.*;

class avX implements Iq.a {
   avX(avQ var1) {
      this.cjs = var1;
   }

   @Override
   public void slide(Iq<?> var1, float var2) {
      avQ.a(this.cjs, true);
      avQ.c(this.cjs).setValue(var2);
   }
}
