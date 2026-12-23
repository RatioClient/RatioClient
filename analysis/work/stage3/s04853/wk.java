package net.badlion.a;
import mc.*;

class wk implements At.a {
   wk(wf var1) {
      this.QT = var1;
   }

   @Override
   public void onClick() {
      awP var1 = awE.ckW;
      if (var1 != null && awE.ckT.rotate(var1, awE.clc, db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_RSHIFT)) || db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_LSHIFT)))) {
         wf.a(this.QT).cl(String.valueOf(var1.em().getX()));
         wf.b(this.QT).cl(String.valueOf(var1.em().getY()));
         wf.c(this.QT).cl(String.valueOf(var1.em().getZ()));
         awE.ckT.getRenderSchematic().refresh();
         awE.ckT.getPrinter().refresh();
      }
   }
}
