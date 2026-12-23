package net.badlion.a;
import mc.*;

public class aQl implements WJ {
   private final jy cXb;

   public aQl(jy var1) {
      this.cXb = var1;
   }

   public aQl(String var1) {
      this.cXb = new jy(var1);
   }

   public aQl(String var1, String var2) {
      this.cXb = new jy(var1, var2);
   }

   @Override
   public String ais() {
      return this.cXb.a();
   }

   @Override
   public String ait() {
      return this.cXb.b();
   }

   @aBP
   public jy getResourceLocation() {
      return this.cXb;
   }

   @Override
   public int eE() {
      bmk var1 = ave.A().P().b(this.cXb);
      return var1 != null ? var1.b() : -1;
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof aQl)) {
         return false;
      } else {
         aQl var2 = (aQl)var1;
         return this.cXb.equals(var2.getResourceLocation());
      }
   }

   @Override
   public int hashCode() {
      return this.cXb.hashCode();
   }

   @Override
   public String toString() {
      return this.cXb.toString();
   }
}
