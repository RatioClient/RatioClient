package net.badlion.a;
import mc.*;

public class ky extends kr {
   @aBV
   public static final String CR = LC.b("Spray Wheel");

   public ky() {
      super(false, aNH.SPRAY);
   }

   @Override
   protected void qA() {
      this.CL.f(new kz(this));
   }

   @Override
   protected void qB() {
      this.CM.f(new kA(this));
   }

   @Override
   public String aH(String var1) {
      ed var2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
      aFJ var3 = var2.Z(var1);
      return var3 != null ? var3.getKey() : null;
   }

   @Override
   public void am(int var1) {
      ed var2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
      db.getInstance().eY().bsE().a(var2.W(var1));
   }
}
