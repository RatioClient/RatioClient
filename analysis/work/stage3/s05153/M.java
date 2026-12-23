package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.UI;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.eK;
import net.badlion.a.eX;

public class M extends aiP {
   private final transient Set<UUID> bpg = new HashSet<>();

   @aiG
   private void a(eX var1) {
      UI var2 = var1.kw();
      if (!var2.isDead() && var2.Xk() && this.bpg.remove(var2.WI())) {
         UUID var3 = db.getInstance().getActiveModProfile().getModProfileInfo().anH();
         PersistentValuesManager.b var4 = ais.bhq.aFe().z(var3);
         if (var4 != null) {
            var4.kills++;
         } else {
            ais.bhq.aFe().a(new PersistentValuesManager.b(1, 0, 0));
         }

         ais.bhu.aEN();
         ais.bhq.save();
      }
   }

   @aiG
   private void a(eK var1) {
      UI var2 = var1.kw();
      if (var2.Xk() && !var2.isDead()) {
         List var3 = db.minecraft.kA().e(var2.lO() - 1.0, var2.lP(), var2.lQ() - 1.0, var2.lO() + 1.0, var2.lP() + 5.0, var2.lQ() + 1.0);
         if (!var3.isEmpty()) {
            for (UI var5 : var3) {
               if (var5.WL()) {
                  String var6 = var5.WN();
                  if (var6 != null && var6.contains("Zealot")) {
                     this.bpg.add(var2.WI());
                  }
                  break;
               }
            }
         }
      }
   }
}
