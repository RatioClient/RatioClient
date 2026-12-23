package net.badlion.a;
import mc.*;

class wi implements At.a {
   wi(wf var1) {
      this.QT = var1;
   }

   @Override
   public void onClick() {
      awP var1 = awE.ckW;
      if (var1 != null) {
         awE.c(var1);
         awE.ckT.getRenderSchematic().refresh();
         wf.a(this.QT).cl(String.valueOf(var1.em().getX()));
         wf.b(this.QT).cl(String.valueOf(var1.em().getY()));
         wf.c(this.QT).cl(String.valueOf(var1.em().getZ()));
      }
   }
}
