package net.badlion.a;
import mc.*;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

class acR implements Runnable {
   acR(acQ var1, Future var2, acQ.a var3) {
      this.aWH = var1;
      this.aWF = var2;
      this.aWG = var3;
   }

   @Override
   public void run() {
      try {
         this.aWF.get();
      } catch (CancellationException var6) {
      } catch (ExecutionException | InterruptedException var7) {
      } finally {
         acQ.a(this.aWH).remove(this.aWG);
      }
   }
}
