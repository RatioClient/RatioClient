package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vm;
import net.badlion.a.ais;
import net.badlion.a.akj;
import net.badlion.a.akk;
import net.badlion.a.akl;
import net.badlion.a.amB;
import net.badlion.a.asw;
import net.badlion.a.db;

public class j {
   private long bku;

   public void b(String var1, int var2, int var3, int var4, boolean var5) {
      if (asw.isOnSkyblock()) {
         ais var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var6.isEnabled() && var6.craftingPatterns.isTrue() && var1.equals("Craft Item") && akl.brd != akj.FREE) {
            int var7 = akj.slotToCraftingGridIndex(var2);
            if (var7 >= 0) {
               int var8 = var3 + 16;
               int var9 = var4 + 16;
               if (akl.brd.isSlotInPattern(var7)) {
                  if (!var5) {
                     db.iY.f(var3, var4, var8, var9, 2136342357);
                  }
               } else if (var5) {
                  db.iY.f(var3, var4, var8, var9, 2147439957);
               }
            }
         }
      }
   }

   public boolean a(Va var1, Vg var2, boolean var3, int var4, boolean var5) {
      if (amB.getCurrentInventoryType() == amB.CRAFTING_TABLE) {
         akj var6 = akl.brd;
         if (var6 != akj.FREE && var2 != null) {
            Vg[] var7 = Vm.cT(9);

            for (int var8 = 0; var8 < akj.CRAFTING_GRID_SLOTS.size(); var8++) {
               int var9 = akj.CRAFTING_GRID_SLOTS.get(var8);
               var7[var8] = var1.cJ(var9);
            }

            akk var11 = var6.checkAgainstGrid(var7);
            if (var3) {
               if (var11.aIm() && !var11.N(var2) && var5) {
                  long var12 = System.currentTimeMillis();
                  if (var12 > this.bku + 400L) {
                     db.minecraft.UP().b("note.bass", 1.0F, 0.5F);
                     this.bku = var12;
                  }

                  return true;
               }
            } else if (var4 == 24 && !var11.isSatisfied() && akl.bre) {
               long var13 = System.currentTimeMillis();
               if (var13 > this.bku + 400L) {
                  db.minecraft.UP().b("note.bass", 1.0F, 0.5F);
                  this.bku = var13;
               }

               return true;
            }
         }
      }

      return false;
   }
}
