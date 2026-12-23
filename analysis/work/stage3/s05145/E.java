package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.collect.Sets;
import java.util.Set;
import net.badlion.a.UJ;
import net.badlion.a.ais;
import net.badlion.a.amP;
import net.badlion.a.asw;
import net.badlion.a.db;

public class E {
   private static Set<String> bnE;

   public boolean hd(String var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var2.isEnabled() && asw.isOnSkyblock() && var2.stopBonzoStaffSounds.isTrue() && bnE.contains(var1);
   }

   public boolean aGq() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock() && var1.healingCircleOverlay.isTrue();
   }

   public void b(UJ var1) {
      if (var1.XS() && var1.lP() % 1.0 == 0.0) {
         ais.bhz.a(new amP(var1.lO(), var1.lQ()));
      }
   }

   static {
      if (db.getInstance().fr().is1_12AndUp()) {
         bnE = Sets.newHashSet(
            new String[]{
               "entity.firework_rocket.blast",
               "entity.firework_rocket.blast_far",
               "entity.firework_rocket.twinkle",
               "entity.firework_rocket.twinkle_far",
               "entity.ghast.warn"
            }
         );
      } else {
         bnE = Sets.newHashSet(new String[]{"fireworks.blast", "fireworks.blast_far", "fireworks.twinkle", "fireworks.twinkle_far", "mob.ghast.moan"});
      }
   }
}
