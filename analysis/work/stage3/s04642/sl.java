package net.badlion.a;
import mc.*;

class sl implements net.badlion.clientcommon.util.cx<Boolean> {
   sl(sg var1) {
      this.MT = var1;
   }

   public void f(Boolean var1) {
      if (var1) {
         sg.a var2 = sg.a(this.MT);
         if (var2 != null) {
            if (var2.file.delete()) {
               var2.Ne = true;
               sg.d(this.MT).remove(var2);
               sg.a(this.MT, false);
            } else {
               sg.qI().warn("Replay file '" + var2.file.getAbsolutePath() + "' couldn't be deleted");
            }
         }
      }
   }
}
