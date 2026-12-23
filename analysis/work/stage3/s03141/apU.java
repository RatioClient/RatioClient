package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

class apU extends HashMap<String, Map<apS, Long>> {
   apU(apT var1) {
      this.bMR = var1;
      ais.bgW.a("caketime-expiry", var1x -> var1x.allProfiles.forEach(var1xx -> {
         HashMap var2 = new HashMap();

         for (aKy var4 : new aKy(var1xx.thePlayer).mN("player_data").mN("temp_stat_buffs").asList()) {
            long var5 = var4.mN("expire_at").bEu().orElse(0L);
            if (var5 != 0L) {
               apS.fromApi(var4.mN("key").bEv().orElse(null)).ifPresent(var3 -> {
                  Long var10000 = var2.put(var3, var5);
               });
            }
         }

         this.put(var1xx.cuteName, var2);
      }));
   }
}
