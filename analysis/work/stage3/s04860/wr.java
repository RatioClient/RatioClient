package net.badlion.a;
import mc.*;

class wr implements net.badlion.clientcommon.util.cx<Integer> {
   wr(wf var1) {
      this.QT = var1;
   }

   public void b(Integer var1) {
      awP var2 = awE.ckW;
      wf.a(this.QT).cl(String.valueOf(var1));
      if (var2 != null) {
         XH var3 = var2.em();
         var3.Q(var1, var3.getY(), var3.getZ());
         awE.ckT.getRenderSchematic().refresh();
      }
   }
}
