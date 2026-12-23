package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Map.Entry;

class IV implements Runnable {
   IV(IU var1) {
      this.amf = var1;
   }

   @Override
   public void run() {
      net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
      boolean var2 = false;
      if (var1 != null) {
         label41:
         for (aCU var5 : db.getInstance().eY().bsc().buK()) {
            switch (var5.brv()) {
               case INSIDER_NAMETAG_ICON:
               case INSIDER_NAMETAG_MESSAGE:
               case INSIDER_NAMETAG_BORDER:
                  var2 = true;
                  break label41;
            }
         }
      }

      if (!var2) {
         ArrayList var6 = new ArrayList();

         for (Entry var9 : IS.a(this.amf.ame).entrySet()) {
            if (((IR)var9.getValue()).Hx()) {
               var6.add(var9.getKey());
               if (IS.b(this.amf.ame).equals(var9.getValue())) {
                  this.amf.ame.cE("Dark");
               }
            }
         }

         for (String var10 : var6) {
            IS.a(this.amf.ame).remove(var10);
         }
      }
   }
}
