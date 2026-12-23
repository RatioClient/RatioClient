package net.badlion.a;
import mc.*;

import mc.io.netty.channel.Channel;
import mc.io.netty.util.concurrent.Future;

public class azQ {
   public static void a(Future<?> var0, adM<Runnable> var1) {
      var0.addListener(new azR(var1));
   }

   public static void a(Channel var0, adM<Runnable> var1) {
      a(var0.closeFuture(), var1);
   }

   public static Runnable f(adM<Runnable> var0) {
      return new azS(var0);
   }
}
