package net.badlion.a;
import mc.*;

class tA implements net.badlion.clientcommon.util.cx<String> {
   tA(ty var1) {
      this.Oi = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty() && ty.wG().matcher(var1).matches()) {
         long var2 = ty.a(this.Oi, var1);
         if (var2 > ty.a(this.Oi).end.longValue()) {
            ty.a(this.Oi).end.setValue(var2 + 100L);
         }

         if (var2 < ty.a(this.Oi).end.longValue()) {
            ty.a(this.Oi).start.setValue(var2);
         }
      }
   }
}
