package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.Queue;

public class WV {
   private static final Queue<WV> aNu = new ArrayDeque<>();
   public final WV.a<Boolean> aNv = new WV.a<>();
   public final WV.a<Integer> aNw = new WV.a<>();
   private boolean aNx = false;

   private void aiZ() {
      if (!this.aNx) {
         aNu.add(this);
         this.aNx = true;
      }
   }

   private void reset() {
      this.aNv.reset();
      this.aNx = false;
   }

   public static void aja() {
      WV var0;
      while ((var0 = aNu.poll()) != null) {
         var0.reset();
      }
   }

   public class a<T> {
      private T value;

      public boolean isSet() {
         return this.value != null;
      }

      public T A(T var1) {
         this.value = (T)var1;
         WV.this.aiZ();
         return (T)var1;
      }

      public T get() {
         return this.value;
      }

      private void reset() {
         this.value = null;
      }
   }
}
