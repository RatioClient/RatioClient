package net.badlion.a;
import mc.*;


class Dl<T> implements net.badlion.clientcommon.util.cx<T> {
   private final Dj acA;
   Dl(Dj var1) {
      this.acA = var1;
   }

   @Override
   public void update(T var1) {
      this.acA.h(var1);
   }
}
