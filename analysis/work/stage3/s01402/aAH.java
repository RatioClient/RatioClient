package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.EnumMap;
import java.util.Map;

public class aAH {
   private final Map<aAE, aAI> cqW = new EnumMap<>(aAE.class);
   private volatile boolean completed = false;

   public void a(aAE var1, aAF var2) {
      this.b(var1).a(var2);
   }

   public void finish() {
      this.completed = true;
   }

   public Collection<aAF> a(aAE var1) {
      if (!this.completed) {
         throw new IllegalStateException("Mesh is not completed yet!");
      } else {
         return this.b(var1).bpB();
      }
   }

   public aAI b(aAE var1) {
      return this.cqW.computeIfAbsent(var1, var0 -> new aAI());
   }

   public void clearIdentifiers() {
      for (aAE var4 : aAE.values()) {
         this.b(var4).bpA();
      }
   }

   public void a(net.badlion.clientcommon.manager.buffer.c var1) {
      if (!this.completed) {
         throw new IllegalStateException("Mesh is not completed yet!");
      } else {
         for (aAE var3 : aAE.types()) {
            aAI var4 = this.b(var3);
            var4.a(var1);
         }
      }
   }

   public boolean isCompleted() {
      return this.completed;
   }
}
