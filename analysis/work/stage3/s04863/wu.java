package net.badlion.a;
import mc.*;

class wu implements At.a {
   wu(wf var1) {
      this.QT = var1;
   }

   @Override
   public void onClick() {
      awP var1 = awE.ckW;
      if (var1 != null) {
         awQ var2 = awQ.next(var1.ej());
         var1.a(var2);
         wf.d(this.QT).setLabel(var2.name);
         awE.ckT.getRenderSchematic().refresh();
      }
   }
}
