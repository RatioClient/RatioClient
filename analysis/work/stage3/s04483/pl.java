package net.badlion.a;
import mc.*;

import java.util.HashMap;

class pl implements At.a {
   pl(pi var1) {
      this.JP = var1;
   }

   @Override
   public void onClick() {
      String var1 = pi.a(this.JP).Eg().DU();
      String var2 = pi.b(this.JP).Eg().DU();
      String var3 = pi.c(this.JP).Eg().DU();
      if (!var1.isEmpty() && !var3.isEmpty()) {
         String[] var4 = var1.split(":");
         int var5;
         if (var4.length > 1) {
            try {
               var5 = Integer.parseInt(var4[1]);
            } catch (NumberFormatException var7) {
               var5 = 9987;
            }
         } else {
            var5 = 9987;
         }

         HashMap var6 = new HashMap();
         var6.put("address", var4[0] + ":" + var5);
         var6.put("password", var2);
         var6.put("nickname", var3);
         db.jJ.a("connect", var6);
         db.getInstance().getActiveModProfile().getTeamSpeak().a(new net.badlion.clientcommon.mods.render.dh.a(var4[0] + ":" + var5, var2, var3));
         db.getInstance().getModProfileManager().aoe();
         this.JP.close();
      }
   }
}
