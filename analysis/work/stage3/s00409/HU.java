package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

class HU implements net.badlion.clientcommon.util.cx<MutableBoolean> {
   HU(HT var1) {
      this.ajX = var1;
   }

   public void g(MutableBoolean var1) {
      if (var1.isTrue()) {
         for (aCU var3 : db.getInstance().eY().bsc().buK()) {
            if (var3.brv() == aNH.HD_SKIN && var3.bru() == HT.c(this.ajX).getId()) {
               HT.eR().debug("Enabling HD skin: " + var3.bru());
               db.getInstance().eY().O(var3);
               break;
            }
         }

         HT.d(this.ajX).b(this.ajX);
      } else {
         for (aCU var5 : db.getInstance().eY().bsd()) {
            if (var5.brv() == aNH.HD_SKIN) {
               HT.eR().debug("Disabling HD skin: " + var5.bru());
               db.getInstance().eY().N(var5);
               break;
            }
         }
      }
   }
}
