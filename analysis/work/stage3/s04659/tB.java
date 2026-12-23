package net.badlion.a;
import mc.*;

class tB implements net.badlion.clientcommon.util.cx<String> {
   tB(ty var1) {
      this.Oi = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty() && ty.wG().matcher(var1).matches()) {
         long var2 = ty.a(this.Oi, var1);
         if (var2 > ty.a(this.Oi).start.longValue()) {
            ty.a(this.Oi).end.setValue(var2);
         }
      }
   }
}
