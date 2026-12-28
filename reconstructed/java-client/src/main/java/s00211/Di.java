package net.badlion.a;
import mc.*;


class Di<T> implements net.badlion.clientcommon.util.cx<T> {
   private final Dg acz;
   Di(Dg var1) {
      this.acz = var1;
   }

   @Override
   public void update(T var1) {
      this.acz.h(var1);
   }
}
