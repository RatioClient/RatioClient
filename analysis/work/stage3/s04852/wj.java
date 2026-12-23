package net.badlion.a;
import mc.*;

class wj implements At.a {
   wj(wf var1) {
      this.QT = var1;
   }

   @Override
   public void onClick() {
      awP var1 = awE.ckW;
      if (var1 != null && awE.ckT.flip(var1, awE.clb, db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_RSHIFT)) || db.minecraft.isKeyDown(db.jG.j(Xv.a.KEY_LSHIFT)))) {
         wf.a(this.QT).cl(String.valueOf(var1.em().getX()));
         wf.b(this.QT).cl(String.valueOf(var1.em().getY()));
         wf.c(this.QT).cl(String.valueOf(var1.em().getZ()));
         awE.ckT.getRenderSchematic().refresh();
         awE.ckT.getPrinter().refresh();
      }
   }
}
