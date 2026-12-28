package net.badlion.a;
import mc.*;


class CE implements net.badlion.clientcommon.util.co<aCN> {
   public aCN get() {
      return this.rH();
   }

   private final CA.a abm;
   private final CA abj;
   private final aCN abk;
   private final aCN abl;
   CE(CA.a var1, CA var2, aCN var3, aCN var4) {
      this.abm = var1;
      this.abj = var2;
      this.abk = var3;
      this.abl = var4;
   }

   public aCN rH() {
      return this.abm.H(CA.a.a(this.abm), CA.a.b(this.abm)) ? this.abk : this.abl;
   }
}
