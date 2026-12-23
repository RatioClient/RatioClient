package net.badlion.a;
import mc.*;


class HD implements net.badlion.clientcommon.util.co<WJ> {
   final HB ajx;
   HD(HB var1) {
      this.ajx = var1;
   }

   public WJ FU() {
      WJ var1 = net.badlion.a.HB.a(this.ajx).getResourceLocation();
      if (var1 == null) {
         net.badlion.a.HB.a(this.ajx).aiv();
         return net.badlion.a.HB.a(this.ajx).getResourceLocation();
      } else {
         return var1;
      }
   }

   @Override
   public WJ get() {
      return this.FU();
   }
}
