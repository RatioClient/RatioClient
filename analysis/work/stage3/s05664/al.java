package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.aBP;

public class al<T> {
   private transient al<T> cEQ;
   @aBP
   private boolean set;
   @aBP
   private T value;

   public al(T var1) {
      this.value = (T)var1;
      this.set = false;
   }

   public void a(al<T> var1) {
      this.cEQ = var1;
   }

   public T getValue() {
      return !this.set && this.cEQ != null ? this.cEQ.getValue() : this.value;
   }

   public void setValue(T var1) {
      this.value = (T)var1;
      this.set = true;
   }
}
