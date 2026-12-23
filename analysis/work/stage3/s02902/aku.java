package net.badlion.a;
import mc.*;

public class aku extends akn {
   private static final aCN brp = new aCN(-16711936);
   private Xk brB = null;

   public aku() {
      super(akp.SWIFTNESS);
   }

   @Override
   public void aIo() {
   }

   @Override
   public void aIp() {
      this.brB = null;
   }

   @Override
   public void KO() {
   }

   @Override
   public void cM(float var1) {
      if (this.brB != null) {
         net.badlion.clientcommon.util.ci.a(this.brB, brp, 3.0F, false, false, var1);
      }
   }

   @Override
   public void a(eL var1) {
      Xk var2 = var1.kx();
      XX var3 = db.minecraft.kA().k(var2);
      if (var3.amg() == 5) {
         this.brB = var2;
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.dojoSwiftnessHelper.isTrue();
   }
}
