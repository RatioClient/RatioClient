package net.badlion.a;
import mc.*;

public class aPo implements VG {
   private ek cVg;

   public aPo(ek var1) {
      this.cVg = var1;
   }

   @Override
   public boolean acV() {
      return this.cVg.g();
   }

   @Override
   public boolean acW() {
      return false;
   }

   @Override
   public Object acX() {
      return this.cVg;
   }
}
