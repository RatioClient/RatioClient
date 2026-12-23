package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.Queue;

public class awp {
   private final Queue<awo> ckk = new ArrayDeque<>();

   public awo bkb() {
      return !this.ckk.isEmpty() ? this.ckk.poll() : new awo(this);
   }

   public void cleanUp() {
      for (awo var2 : this.ckk) {
         var2.cleanUp();
      }

      this.ckk.clear();
   }

   void a(awo var1) {
      this.ckk.add(var1);
   }
}
