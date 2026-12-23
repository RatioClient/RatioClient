package net.badlion.a;
import mc.*;

import java.util.ArrayList;

class vr implements net.badlion.clientcommon.util.cx<String> {
   vr(vq var1) {
      this.Qe = var1;
   }

   public void av(String var1) {
      if (!uT.i(this.Qe.PZ).containsKey(var1)) {
         uT.i(this.Qe.PZ).put(var1, new ArrayList());
         uT.b(this.Qe.PZ, var1);
         db.getInstance().fB();
      }
   }
}
