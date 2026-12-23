package net.badlion.a;
import mc.*;

class DB implements net.badlion.clientcommon.util.cx<T> {
   DB(Dz var1) {
      this.acN = var1;
   }

   @Override
   public void update(T var1) {
      this.acN.h(var1);
   }
}
