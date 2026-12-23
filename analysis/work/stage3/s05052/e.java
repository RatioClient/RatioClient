package net.badlion.clientcommon.cef;
import mc.*;

import java.awt.SecondaryLoop;
import net.badlion.a.aBP;
import sun.awt.FwDispatcher;

class e implements FwDispatcher {
   e(net.badlion.clientcommon.cef.b var1) {
      this.nd = var1;
   }

   @aBP
   @Override
   public boolean isDispatchThread() {
      return true;
   }

   @aBP
   @Override
   public void scheduleDispatch(Runnable var1) {
      var1.run();
   }

   @aBP
   @Override
   public SecondaryLoop createSecondaryLoop() {
      return null;
   }
}
