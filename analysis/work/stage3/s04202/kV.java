package net.badlion.a;
import mc.*;

class kV implements net.badlion.clientcommon.util.cx<Boolean> {
   kV(kU var1) {
      this.Dp = var1;
   }

   public void f(Boolean var1) {
      if (var1 != null) {
         String[] var2 = kL.d(this.Dp.Dm).getText().split(" ");
         int var3;
         if (var2.length > 1) {
            var3 = Integer.parseInt(var2[0]);
         } else {
            var3 = this.Dp.Dl.bxe();
         }

         var3 += var1 ? 1 : -1;
         if (var3 < 0) {
            var3 = 0;
         }

         kL.d(this.Dp.Dm).ca(LC.b("{0} likes", var3));
         kL.e(this.Dp.Dm).setLabel(var1 ? LC.b("Unlike Pack") : LC.b("Like Pack"));
      }
   }
}
