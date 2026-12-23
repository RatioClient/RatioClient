package net.badlion.a;
import mc.*;

import java.util.Locale;

class abC implements net.badlion.clientcommon.util.cx<String> {
   abC(abB var1, abq.a var2) {
      this.aUV = var1;
      this.aUU = var2;
   }

   public void av(String var1) {
      try {
         String var2 = var1.toLowerCase(Locale.ROOT).replace(" ", "_");
         Vg var3 = net.badlion.clientcommon.util.aW.H(var2, 0);
         if (var3.isEmpty()) {
            var2 = abq.a(this.aUV.aUT, var2);
            var3 = net.badlion.clientcommon.util.aW.H(var2, 0);
            if (var3.isEmpty()) {
               var3 = db.minecraft.UW().c(var2, 1, 0);
            }
         }

         if (!var3.isEmpty()) {
            Ve var4 = var3.kC();
            if (var4 != null && var4.aap() != 0) {
               String var5 = this.aUU.aqL();
               String var6 = abq.a(this.aUV.aUT, var3);
               if (!var5.equals(var6)) {
                  this.aUU.fp(var6);
                  this.aUV.aUT.refreshSettingsPage();
               }
            }
         }
      } catch (Exception var7) {
      }
   }
}
