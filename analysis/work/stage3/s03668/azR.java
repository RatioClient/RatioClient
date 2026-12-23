package net.badlion.a;
import mc.*;

import mc.io.netty.util.concurrent.Future;
import mc.io.netty.util.concurrent.FutureListener;

final class azR implements FutureListener<Object> {
   azR(adM var1) {
      this.cpq = var1;
   }

   public void operationComplete(Future<Object> var1) {
      azQ.f(this.cpq).run();
   }
}
