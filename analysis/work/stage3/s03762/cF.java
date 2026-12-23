package net.badlion.a;
import mc.*;

import java.util.concurrent.Callable;

class cF implements Callable {
   cF(cC var1, cv var2) {
      this.ih = var1;
      this.ii = var2;
   }

   public String call() {
      return this.ii.getClass().getName();
   }
}
