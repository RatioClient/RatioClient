package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aor extends aoq {
   private static final aCN bEa = new aCN(-65536);
   private static final aCN bEb = new aCN(-1996554240);
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   private transient UI bEc;

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Killer Spring Highlight"), this.enabled);
   }

   @aiK(
      aDT = 5
   )
   private void update() {
      if (this.bEc == null) {
         this.P(3.0, 3.0, 3.0).forEach(var1 -> {
            String var2 = WY.getTextWithoutFormattingCodes(var1.WN());
            if (var2.startsWith("BOOM ")) {
               this.bEc = var1;
            }
         });
      }
   }

   @aiG
   private void c(fY var1) {
      if (this.bEc != null && !this.bEc.isDead()) {
         net.badlion.clientcommon.util.ci.a(this.bEc, 1.0, -5.0, bEb, 3.0F, true, true, var1.lY());
         net.badlion.clientcommon.util.ci.a(this.bEc, 1.0, -5.0, bEa, 3.0F, false, true, var1.lY());
      } else {
         this.bEc = null;
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue();
   }
}
