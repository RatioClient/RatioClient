package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.collect.Sets;
import java.util.HashMap;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.ais;
import net.badlion.a.db;

class L extends HashMap<String, Set<String>> {
   L(K var1) {
      this.bpf = var1;
      ais.bgW.a("tooltipmanager-excoops", var1x -> var1x.allProfiles.forEach(var1xx -> {
         Set var2 = Sets.newConcurrentHashSet();
         var1xx.members.values().stream().filter(var0 -> var0.exMember).forEach(var1xxx -> {
            try {
               UUID var2x = UUID.fromString(var1xxx.playerId);
               db.getInstance().fH().LU().a(var2x, true, (var1xxxx, var2xx) -> var2.add(var2xx.toLowerCase(Locale.ROOT)));
            } catch (IllegalArgumentException var3) {
            }
         });
         this.put(var1xx.cuteName, var2);
      }));
   }
}
