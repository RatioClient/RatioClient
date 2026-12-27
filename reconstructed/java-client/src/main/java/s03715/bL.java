package net.badlion.a;
import mc.*;
import mc.adf;
import mc.ave;


import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.ListenableFutureTask;

public class bL extends bho {
   @Override
   public ListenableFuture<Object> a(mc.adf var1, mc.bfd var2, mc.bht var3, mc.bhq var4) {
      if (ave.A().aJ()) {
         if (bqs.f()) {
            this.a(var2, var3.b(var1.ordinal()));
         } else {
            this.a(var2, ((bT)var3).a(var1, var4), var3);
         }

         var2.c(0.0, 0.0, 0.0);
         return Futures.immediateFuture(null);
      } else {
         ListenableFutureTask var5 = ListenableFutureTask.create(new bM(this, var1, var2, var3, var4), null);
         synchronized (this.h) {
            this.h.add(var5);
            return var5;
         }
      }
   }
}
