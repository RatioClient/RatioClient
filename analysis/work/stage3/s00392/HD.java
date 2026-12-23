package net.badlion.a;
import mc.*;

class HD implements net.badlion.clientcommon.util.co<WJ> {
   HD(HB var1) {
      this.ajx = var1;
   }

   public WJ FU() {
      WJ var1 = HB.a(this.ajx).getResourceLocation();
      if (var1 == null) {
         HB.a(this.ajx).aiv();
         return HB.a(this.ajx).getResourceLocation();
      } else {
         return var1;
      }
   }
}
