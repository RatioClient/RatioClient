package net.badlion.clientcommon.util;
import mc.*;


final class aZ<T> extends aY<T> {
   private final co cGy;
   aZ(co var1) {
      this.cGy = var1;
   }

   @Override
   protected T run() {
      return (T)this.cGy.get();
   }
}
