package net.badlion.a;
import mc.*;

import java.util.Iterator;

public class aKp<T> implements aKu<T> {
   private final Iterator<T> cKv;
   private final adK<T, T> cKw;

   public aKp(Iterator<T> var1, adK<T, T> var2) {
      this.cKv = var1;
      this.cKw = var2;
   }

   @Override
   public void V(T var1) {
      this.cKw.accept((T)var1, this.cKv.next());
   }

   @Override
   public boolean hasNext() {
      return this.cKv.hasNext();
   }
}
