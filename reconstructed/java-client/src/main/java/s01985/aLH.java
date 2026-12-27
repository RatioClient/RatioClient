package net.badlion.a;
import mc.*;


class aLH implements net.badlion.clientcommon.util.co<net.badlion.clientcommon.util.U> {
   public net.badlion.clientcommon.util.U get() {
      return this.bFK();
   }





   private final aLD cOb;
   aLH(aLD var1) {
      this.cOb = var1;
   }

   public net.badlion.clientcommon.util.U bFK() {
      aLD.a var1 = (aLD.a)aLD.a(this.cOb).get();
      if (var1 == aLD.a.VANILLA) {
         Integer var2 = this.cOb.iW(127 + 127 * aLD.b(this.cOb));
         if (var2 == null) {
            return null;
         } else {
            int var3 = var2 >> 16 & 0xFF;
            int var4 = var2 >> 8 & 0xFF;
            int var5 = var2 & 0xFF;
            return new net.badlion.clientcommon.util.U(var3, var4, var5);
         }
      } else {
         return var1 == aLD.a.GRID ? this.cOb.b(aLC.cNO, 0, 64, 0) : null;
      }
   }
}
