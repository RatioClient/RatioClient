package net.badlion.a;
import mc.*;

class FS implements net.badlion.clientcommon.util.cx<Boolean> {
   FS(FR var1) {
      this.agX = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         FR.b(this.agX).getBoxes().remove(FR.a(this.agX));
         FR.c(this.agX).rR();
      }
   }
}
