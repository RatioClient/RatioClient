package net.badlion.a;
import mc.*;

public class aOF implements Vb {
   private aci cUq;

   public aOF(aci var1) {
      this.cUq = var1;
   }

   @Override
   public Xl cL(int var1) {
      return net.badlion.clientcommon.util.ab.mr(this.cUq.d(var1));
   }

   @Override
   public int ZX() {
      return this.cUq.B;
   }

   @Override
   public WJ getResourceLocation() {
      return null;
   }

   @Override
   public Object ZY() {
      return this.cUq;
   }

   @Override
   public boolean a(Vb var1) {
      return this.cUq.a((aci)var1.ZY());
   }
}
