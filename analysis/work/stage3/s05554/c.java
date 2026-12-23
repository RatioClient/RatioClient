package net.badlion.clientcommon.redirect;
import mc.*;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;

public class c<T> implements Runnable {
   T cpT;
   public volatile boolean bBB = false;
   Callable<T> task;

   public c(Callable<T> var1) {
      this.task = var1;
   }

   public c(Runnable var1, T var2) {
      this.task = Executors.callable(var1, (T)var2);
      this.cpT = (T)var2;
   }

   @Override
   public void run() {
      try {
         this.cpT = this.task.call();
         this.bBB = true;
      } catch (Throwable var2) {
         throw new RuntimeException(var2);
      }
   }

   public boolean isDone() {
      return this.bBB;
   }

   public T get() {
      return this.cpT;
   }
}
