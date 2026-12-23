package net.badlion.a;
import mc.*;

public class aLj implements aLa {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void d(aKU var1) {
      aLa var2 = null;
      switch (var1.bFd()) {
         case OVERLAY_CTM:
            var2 = aLz.CTM.strategyInstance;
            break;
         case OVERLAY_RANDOM:
            var2 = aLz.RANDOM.strategyInstance;
            break;
         case OVERLAY_REPEAT:
            var2 = aLz.REPEAT.strategyInstance;
            break;
         case OVERLAY_FIXED:
            var2 = aLz.FIXED.strategyInstance;
      }

      if (var2 != null) {
         var2.d(var1);
         var1.cMk.a(var1);
      }
   }

   @Override
   public boolean isOverlay() {
      return true;
   }
}
