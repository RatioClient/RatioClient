package net.badlion.a;
import mc.*;

class ws implements net.badlion.clientcommon.util.cx<Integer> {
   ws(wf var1) {
      this.QT = var1;
   }

   public void b(Integer var1) {
      awP var2 = awE.ckW;
      wf.b(this.QT).cl(String.valueOf(var1));
      if (var2 != null) {
         XH var3 = var2.em();
         var3.Q(var3.getX(), var1, var3.getZ());
         awE.ckT.getRenderSchematic().refresh();
      }
   }
}
