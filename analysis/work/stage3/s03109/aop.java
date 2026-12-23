package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aop extends aoq {
   private static final aCN bEa = new aCN(-65536);
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Box Around Boss"), this.enabled);
   }

   @aiG
   private void d(fY var1) {
      this.aGR().ifPresent(var1x -> net.badlion.clientcommon.util.ci.a(var1x, 0.75, 2.0, bEa, 3.0F, false, true, var1.lY()));
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue();
   }
}
