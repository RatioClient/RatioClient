package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.asA;
import net.badlion.a.db;
import net.badlion.a.eK;
import net.badlion.a.eX;
import net.badlion.a.fT;

public class ao extends aiP {
   private final Set<UUID> bKv = new HashSet<>();
   private final Set<UUID> bKw = new HashSet<>();
   private final Map<String, Integer> bKx = new HashMap<>();
   private int adj = 0;

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && aiP.getSkyblockAddons().showSwordKills.isTrue();
   }

   @aiG
   private void a(eK var1) {
      this.bKv.add(var1.kw().WI());
   }

   @aiG
   private void e(fT var1) {
      if (++this.adj > 60) {
         this.adj = 0;
         this.bKv.removeAll(this.bKw);
         this.bKw.clear();
      }
   }

   @aiG
   private void a(eX var1) {
      UI var2 = var1.kw();
      if (this.bKv.contains(var2.WI()) && !this.bKw.contains(var2.WI())) {
         String var3 = this.aUI();
         if (var3 != null && !var3.isEmpty()) {
            Integer var4 = ais.bhq.aFe().swordKillsTracker.get(var3);
            if (var4 != null && var4 > 0) {
               ais.bhq.aFe().swordKillsTracker.put(var3, var4 + 1);
            } else {
               ais.bhq.aFe().swordKillsTracker.put(var3, 1);
            }

            ais.bhq.save();
         }

         this.bKx.put(var3, ais.bhq.aFe().swordKillsTracker.get(var3));
         this.bKw.add(var2.WI());
         this.adj = 0;
      }
   }

   public int iU(String var1) {
      Integer var2 = ais.bhq.aFe().swordKillsTracker.get(var1);
      return var2 != null ? var2 : 0;
   }

   private String aUI() {
      Vg var1 = db.minecraft.UP().YD();
      return !var1.isEmpty() ? asA.ag(var1) : null;
   }

   public Map<String, Integer> aUJ() {
      return this.bKx;
   }
}
