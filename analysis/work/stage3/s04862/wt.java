package net.badlion.a;
import mc.*;

class wt implements net.badlion.clientcommon.util.cx<Integer> {
   wt(wf var1) {
      this.QT = var1;
   }

   public void b(Integer var1) {
      awP var2 = awE.ckW;
      wf.c(this.QT).cl(String.valueOf(var1));
      if (var2 != null) {
         XH var3 = var2.em();
         var3.Q(var3.getX(), var3.getY(), var1);
         awE.ckT.getRenderSchematic().refresh();
      }
   }
}
