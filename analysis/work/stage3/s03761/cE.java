package net.badlion.a;
import mc.*;

import java.util.concurrent.Callable;

class cE implements Callable {
   cE(cD var1, cv var2) {
      this.ij = var1;
      this.ii = var2;
   }

   public String call() {
      return this.ii.getClass().getName();
   }
}
