package net.badlion.a;
import mc.*;


class aLE implements net.badlion.clientcommon.util.co<aLD.a> {
   public aLD.a get() {
      return this.bFJ();
   }





   private final aLD cOb;
   aLE(aLD var1) {
      this.cOb = var1;
   }

   public aLD.a bFJ() {
      aLJ var1 = aMb.b("color.properties", aLJ.class);
      return var1 != null ? var1.cOy.get() : aLD.a.VANILLA;
   }
}
