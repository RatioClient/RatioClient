package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.collect.Sets;
import java.awt.Rectangle;
import java.util.EnumSet;
import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.Xw;
import net.badlion.a.aBS;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajY;
import net.badlion.a.akh;
import net.badlion.a.amc;
import net.badlion.a.asA;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fq;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.ck;

public class n extends aiP {
   private static final Set<asw> bkO = EnumSet.of(
      asw.DEEP_CAVERNS, asw.GUNPOWDER_MINES, asw.LAPIS_QUARRY, asw.PIGMAN_DEN, asw.SLIMEHILL, asw.DIAMOND_RESERVE, asw.OBSIDIAN_SANCTUARY
   );
   private static final Set<asw> bkP = EnumSet.of(
      asw.BIRCH_PARK, asw.SPRUCE_WOODS, asw.SAVANNA_WOODLAND, asw.DARK_THICKET, asw.JUNGLE_ISLAND, asw.MELODYS_PLATEAU
   );
   private static final Set<String> bkQ = Sets.newHashSet(
      new String[]{
         "MITHRIL_DRILL_1",
         "MITHRIL_DRILL_2",
         "TITANIUM_DRILL_1",
         "TITANIUM_DRILL_2",
         "TITANIUM_DRILL_3",
         "TITANIUM_DRILL_4",
         "DIVAN_DRILL",
         "GEMSTONE_DRILL_1",
         "GEMSTONE_DRILL_2",
         "GEMSTONE_DRILL_3",
         "GEMSTONE_DRILL_4",
         "GEMSTONE_GAUNTLET"
      }
   );
   private static final Rectangle bkR = new Rectangle(-33, -33, 80, 80);
   private long bkS = -1L;
   private long bkT;
   private long bkU;
   private long bkV;
   private boolean bkW;
   private boolean bkX;
   private long bkY;
   private double bkZ;
   private long bla;

   public boolean aEU() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      Xw var2 = db.minecraft.UU();
      if (var2 != null && var2.ajV() != null) {
         if (var1.showAutomatonParts.isTrue()) {
            var1.aDd().i(var2.ajW());
         }

         if (aiP.getSkyblockAddons().aCK().S(var2.ajV())) {
            return true;
         }
      }

      return false;
   }

   public boolean ac(int var1, int var2, int var3) {
      ais var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (asw.isOnSkyblock() && var4.isEnabled()) {
         Vg var5 = db.minecraft.UP().YD();
         Xk var6 = db.minecraft.Vr().T(var1, var2, var3);
         XX var7 = db.minecraft.kA().k(var6);
         XW var8 = var7.alW();
         ais.bio.B(var6);
         var4.aDp().d(var7, var6);
         ais.biv.d(var8);
         var4.farmingTracker.d(var8);
         if (!var5.isEmpty()) {
            if (var4.avoidBreakingStems.isTrue() && var8.akl()) {
               long var15 = System.currentTimeMillis();
               if (var4.disableSBAMiningMessages.isFalse() && var15 - this.bkT > 20000L) {
                  this.bkT = var15;
                  Xl var17 = ab.a(
                     LC.b("SkyblockAddons has stopped you from breaking this stem. Use your bare hand if you'd like to actually break it."), WY.RED
                  );
                  db.minecraft.UP().f(var17);
               }

               return true;
            }

            if (var4.onlyMineOresDeepCavern.isTrue() && this.H(var5) && !var8.akn() && bkO.contains(asw.getCurrentLocation())) {
               long var14 = System.currentTimeMillis();
               if (var4.disableSBAMiningMessages.isFalse() && var14 - this.bkU > 60000L) {
                  this.bkU = var14;
                  Xl var16 = ab.a(LC.b("A SkyblockAddons feature has stopped you from mining this block here."), WY.RED);
                  db.minecraft.UP().f(var16);
               }

               return true;
            }

            if (var4.onlyMineValuablesNether.isTrue()
               && this.H(var5)
               && !var8.ako()
               && asw.getCurrentLocation() != null
               && asw.getCurrentLocation().isInNether()) {
               long var13 = System.currentTimeMillis();
               if (var4.disableSBAMiningMessages.isFalse() && var13 - this.bkU > 60000L) {
                  this.bkU = var13;
               }

               return true;
            }

            if (var4.onlyBreakLogsPark.isTrue() && bkP.contains(asw.getCurrentLocation()) && var5.kC().aai() && !var8.akp()) {
               long var12 = System.currentTimeMillis();
               if (var4.disableSBAMiningMessages.isFalse() && var12 - this.bkU > 60000L) {
                  this.bkU = var12;
                  Xl var11 = ab.a(LC.b("A SkyblockAddons feature has stopped you from breaking this block here."), WY.RED);
                  db.minecraft.UP().f(var11);
               }

               return true;
            }

            if (var4.jungleAxeCooldown.isTrue() && var5.kC().aai()) {
               String var9 = asp.ad(var5);
               akh var10 = null;
               if ("JUNGLE_AXE".equals(var9) || "TREECAPITATOR_AXE".equals(var9)) {
                  var10 = ais.bho.gG(var5.getDisplayName());
               }

               if (var10 != null && var8.akp() && var10.aIk() + var10.aIi() > System.currentTimeMillis()) {
                  return true;
               }
            }
         }

         return false;
      } else {
         return false;
      }
   }

   private boolean H(Vg var1) {
      if (var1.kC().aah()) {
         return true;
      } else {
         String var2 = asA.ad(var1);
         return var2 != null && bkQ.contains(var2);
      }
   }

   public boolean aEV() {
      return this.t(null);
   }

   public boolean t(Xk var1) {
      if (!asw.isOnSkyblock()) {
         return false;
      } else {
         aiP.getSkyblockAddons().smoothAote.aOC();
         ais.bio.B(var1);
         Vg var2 = db.minecraft.UP().YD();
         ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var3.isEnabled()) {
            amc.x(var1);
            var3.waterRoomSolver.G(var1);
            if (var1 != null && !var2.isEmpty() && var2.kC().isBlock() && asw.getCurrentLocation() == asw.ISLAND && !bkR.contains(var1.getX(), var1.getZ())) {
               String var4 = ais.bhA.getProfileName();
               if (var4 != null) {
                  Set var5 = var3.profileEnabledChallenges.get(var4);
                  if (var5 != null && var5.contains(ajY.SMALL_ISLAND)) {
                     Xl var6 = ab.a(LC.b("You cannot build here because of your currently enabled SkyblockAddons challenges!"), WY.RED);
                     db.minecraft.UP().f(var6);
                     return true;
                  }
               }
            }
         }

         ais var7 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var7.isEnabled()) {
            if (asw.isInDungeon()) {
               if (var7.enableBoulderSolver.getValue()) {
                  var7.aCx().C(var1);
               }

               if (var7.enableTerminalSolver.getValue()) {
                  var7.aCK().C(var1);
               }

               if (var7.dungeonSecretDisplay.getValue()) {
                  var7.aCL().C(var1);
               }
            }

            if (var7.disableEmberRod.isTrue() && asw.getCurrentLocation() == asw.ISLAND && !var2.isEmpty() && var2.kC().aag() && var2.aaR()) {
               return true;
            }

            if (!var2.isEmpty() && var2.kC().aac()) {
               if (!db.getInstance().fr().is1_8() && var7.fishingSoundIndicator.isTrue()) {
                  this.bkX = false;
                  this.bkY = Long.MAX_VALUE;
                  this.bkZ = 0.0;
               }

               if (var7.showItemCooldowns.isTrue() && db.minecraft.UP().Zd() != null) {
                  ais.bho.B(db.minecraft.UP().YD());
               }
            }
         }

         return false;
      }
   }

   public void n(boolean var1, boolean var2) {
      if (var1 && this.bkW) {
         this.bkV = System.currentTimeMillis();
         this.bkW = false;
      } else {
         if (!var1) {
            this.bkW = var2;
         }
      }
   }

   public boolean aEW() {
      if (!asw.isOnSkyblock()) {
         return true;
      } else {
         ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         return !var1.isEnabled() || !var1.dontResetCursorInventory.isTrue() || System.currentTimeMillis() - this.bkV > 300L;
      }
   }

   @aiG
   private void b(fq var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         UI var3 = var2.Zd();
         if (var3 != null) {
            Vg var4 = var2.YD();
            if (!db.getInstance().fr().is1_8() && !var4.isEmpty() && var4.kC().aac() && aiP.getSkyblockAddons().fishingSoundIndicator.isTrue()) {
               long var5 = System.currentTimeMillis();
               boolean var7;
               if (db.getInstance().fr().is1_14AndUp()) {
                  int var8 = (int)Math.round(var3.lO());
                  int var9 = (int)Math.round(var3.lP());
                  int var10 = (int)Math.round(var3.lQ());
                  XX var11 = db.minecraft.kA().k(db.minecraft.Vr().T(var8, var9, var10));
                  XX var12 = db.minecraft.kA().k(db.minecraft.Vr().T(var8, var9 - 1, var10));
                  var7 = var11.alW().akr() || var12.alW().akr() || ais.bhK.aOl();
               } else {
                  var7 = var3.Xg() || ais.bhK.aOl();
               }

               if (var7 && !this.bkX) {
                  this.bkY = var5;
               }

               this.bkX = var7;
               if (var7 && Math.abs(var3.Xh()) < 0.01 && Math.abs(var3.Xj()) < 0.01 && var5 - this.bla > 1000L && var5 - this.bkY > 1500L) {
                  double var13 = var3.lP() - this.bkZ;
                  this.bkZ = var3.lP();
                  if (var13 < -0.04) {
                     this.bla = var5;
                     if (db.getInstance().fr().equals(aBS.v1_8)) {
                        var2.b("random.successful_hit", 1.0F, 0.8F);
                     } else {
                        db.minecraft.a(ck.XP_ORB, 0.8F);
                     }
                  }
               }
            }
         }
      }
   }

   public void a(Xk var1, XW var2) {
      if (asw.isOnSkyblock()) {
         amc.a(var1, var2);
         ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         var3.farmingTracker.f(var2);
         ais.biv.e(var2);
         Vg var4 = db.minecraft.UP().YD();
         if (var3.isEnabled() && var3.jungleAxeCooldown.isTrue() && !var4.isEmpty() && var4.aaG() && var2.akp()) {
            String var5 = asp.ad(var4);
            if ("JUNGLE_AXE".equals(var5) || "TREECAPITATOR_AXE".equals(var5)) {
               ais.bho.B(var4);
            }
         }
      }
   }
}
