package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;

public class Lr {
   private static final Map<String, Lr.a> arB = new HashMap<>();

   public static void cP(String var0) {
      Lr.a var1;
      synchronized (arB) {
         var1 = arB.get(var0);
         if (var1 == null) {
            var1 = new Lr.a(new ReentrantLock(true), null);
            arB.put(var0, var1);
         }

         var1.arD.add(Thread.currentThread());
      }

      var1.arC.lock();
   }

   public static void cQ(String var0) {
      Lr.a var1;
      synchronized (arB) {
         var1 = arB.get(var0);
         if (var1 == null) {
            return;
         }

         var1.arD.remove(Thread.currentThread());
         if (var1.arD.isEmpty()) {
            arB.remove(var0);
         }
      }

      var1.arC.unlock();
   }

   public static AutoCloseable cR(String var0) {
      cP(var0);
      return () -> cQ(var0);
   }

   private static class a {
      private final ReentrantLock arC;
      private final List<Thread> arD;

      private a(ReentrantLock var1) {
         this.arC = var1;
         this.arD = new ArrayList<>(1);
      }
   }
}
