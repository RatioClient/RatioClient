package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.acw;
import net.badlion.a.ais;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.db;
import net.badlion.a.oE;
import net.badlion.clientcommon.util.ck;
import org.jetbrains.annotations.NotNull;

public class k {
   private static final long bkv = 3000L;
   private String bkw;
   private long bkx = System.currentTimeMillis();
   private int bky = 1;
   private long bkz = System.currentTimeMillis();
   private String bkA;

   public boolean a(Va var1, @NotNull Vg var2) {
      if (!asw.isOnSkyblock()) {
         return false;
      } else {
         ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         return var3.aCC() && !asw.isInDungeon() && asy.c(var1) ? this.F(var2) : false;
      }
   }

   public boolean F(@NotNull Vg var1) {
      if (!ais.bia.aVU() && !db.getInstance().fI().p(oE.class)) {
         String var2 = !var1.isEmpty() && var1.aaG() ? var1.getDisplayName() : "";
         if (!var1.isEmpty() && this.a(var1, false)) {
            if (this.bkw == null || !this.bkw.equals(var2) || System.currentTimeMillis() - this.bkx >= 3000L || this.bky < 2) {
               if (this.bkw != null && this.bkw.equals(var2)) {
                  if (System.currentTimeMillis() - this.bkx > 3000L) {
                     this.bky = 1;
                  } else {
                     this.bky++;
                  }
               } else {
                  this.bky = 1;
               }

               acw.a(false, "§c" + LC.b("Click/drop this item {0} more times if you really want to do this.", 3 - this.bky)).send();
               this.bkw = var2;
               this.bkx = System.currentTimeMillis();
               return true;
            }

            this.bkx = System.currentTimeMillis();
         }

         this.bkw = null;
         return false;
      } else {
         return false;
      }
   }

   public boolean s(int var1, boolean var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      Vg var4 = db.minecraft.UP().YD();
      String var5 = !var4.isEmpty() && var4.aaG() ? var4.getDisplayName() : "";
      if (!var3.isEnabled()) {
         return false;
      } else if (var4.isEmpty()) {
         return true;
      } else {
         boolean var6 = asw.isInDungeon() && ais.bhD.isStarted();
         if (!var3.aCD() || !asw.isOnSkyblock() || var6 || !var3.aDA().contains(var1) || var1 < 9 && (!var2 || var1 < 5)) {
            if (var6) {
               return false;
            } else if (var3.aCC() && asw.isOnSkyblock() && this.a(var4, true)) {
               acw.a(false, "§c" + LC.b("Dropping was canceled because the item is rare or a tool.")).send();
               return true;
            } else if (var3.dropConfirmation.isTrue() && !asw.isInDungeon() && (var3.dropConfirmationInOtherGames.isTrue() || asw.isOnSkyblock())) {
               long var7 = System.currentTimeMillis();
               if (this.bkA != null && this.bkA.equals(var5) && var7 - this.bkz < 3000L) {
                  this.bkz = 0L;
                  this.bkA = null;
                  return false;
               } else {
                  this.bkz = var7;
                  this.bkA = var5;
                  acw.a(false, "§c" + LC.b("Confirm by dropping again!")).send();
                  return true;
               }
            } else {
               return false;
            }
         } else {
            db.minecraft.a(ck.BASS, 0.5F);
            acw.a(false, "§c" + LC.b("This slot is locked.")).send();
            return true;
         }
      }
   }

   private boolean a(@NotNull Vg var1, boolean var2) {
      if (asw.isInDungeon()) {
         return false;
      } else {
         asF var3 = asF.fromItem(var1);
         boolean var4 = var3 != null && var3 != asF.COMMON && var3 != asF.UNCOMMON;
         if (!var2) {
            var4 = var4 && var3 != asF.RARE;
         }

         return var1.kC().aan() || var4 || var1.aaG() && var1.getDisplayName().contains("Backpack");
      }
   }

   public boolean a(Vg var1, int var2, int var3, float var4, float var5, int var6, int var7) {
      ais var8 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var8.aCC() && asw.isOnSkyblock()) {
         boolean var9 = var4 < var2 || var5 < var3 || var4 >= var2 + var6 || var5 >= var3 + var7;
         return var9 && var1 != null && ais.bhi.F(var1);
      } else {
         return false;
      }
   }
}
