package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.HashSet;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UT;
import net.badlion.a.UX;
import net.badlion.a.Ve;
import net.badlion.a.XG;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.fR;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.ci;
import org.joml.Vector3d;

public class ay extends ait {
   private static final Ve bGY = db.minecraft.UW().b(UX.CHEST).kC();
   private transient HashSet<ay.a> bLw = new HashSet<>();
   private transient ay.a bLx;

   public ay() {
      super("Treasure Chest Helper", "", false);
      this.setShowInModslist(false);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showTreasureChestHelper.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showTreasureChestHelper.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Treasure Chest Helper");
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.PARTICLE_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.SOUND_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.BLOCK_CHANGE);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
   }

   @Override
   public void onEvent(Event var1) {
      if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isCrystalHollows()) {
         if (var1 instanceof fY) {
            float var2 = db.minecraft.UR().ake();

            for (ay.a var4 : this.bLw) {
               if (var4.a(var4.equals(this.bLx), this, var2)) {
                  this.bLx = var4;
               }
            }
         }

         if (var1 instanceof eL) {
            eL var8 = (eL)var1;
            Xk var11 = var8.kx();
            XX var14 = db.minecraft.kA().k(var11);
            ay.a var5 = new ay.a(var11);
            if (var14.alW().akD().a(bGY)) {
               if (db.minecraft.UP().b(var11) <= 150.0 && !this.bLw.contains(var5)) {
                  this.bLw.add(var5);
               }
            } else if (this.bLw.contains(var5)) {
               this.bLw.remove(var5);
               if (var5.equals(this.bLx)) {
                  this.bLx = null;
               }
            }
         }

         if (var1 instanceof fR) {
            UP var9 = db.minecraft.UP();
            if (this.bLx != null && var9 != null) {
               fR var12 = (fR)var1;
               Vector3d var15 = new Vector3d(var12.lO(), var12.lP(), var12.lQ());
               if (var15.distance(var9.lO(), var9.lP(), var9.lQ()) <= 100.0) {
                  if (var12.lM().equals("random.orb") && var12.lS() == 1.0F && var12.lR() == 1.0F) {
                     this.bLx.bLy++;
                  } else if (var12.lM().equals("mob.villager.no")) {
                     this.bLx.bLy = 0;
                  }
               }
            }
         }

         if (var1 instanceof ft) {
            ft var10 = (ft)var1;
            if (var10.lq().XU()) {
               var10.lq().p(1.0F, 0.0F, 0.0F);
               Xk var13 = null;
               if (XG.F(var10.lk() % 1.0, 0.1, 0.001)) {
                  var13 = db.minecraft.Vr().T((int)var10.lk() - 1, (int)var10.ll(), (int)var10.lm());
               }

               if (XG.F(var10.lk() % 1.0, 0.9, 0.001)) {
                  var13 = db.minecraft.Vr().T((int)var10.lk() + 1, (int)var10.ll(), (int)var10.lm());
               }

               if (XG.F(var10.lm() % 1.0, 0.1, 0.001)) {
                  var13 = db.minecraft.Vr().T((int)var10.lk(), (int)var10.ll(), (int)var10.lm() - 1);
               }

               if (XG.F(var10.lm() % 1.0, 0.9, 0.001)) {
                  var13 = db.minecraft.Vr().T((int)var10.lk(), (int)var10.ll(), (int)var10.lm() + 1);
               }

               if (var13 != null) {
                  ay.a var16 = new ay.a(var13);
                  boolean var17 = false;

                  for (ay.a var7 : this.bLw) {
                     if (var7.equals(var16)) {
                        var7.bLz = var10;
                        var17 = true;
                     }
                  }

                  if (!var17) {
                     this.bLw.add(var16);
                     var16.bLz = var10;
                  }
               }
            }
         }

         super.onEvent(var1);
      }
   }

   private static class a {
      public int bLy = 0;
      public Xk blockPos;
      public ft bLz;
      private static final double bzf = 0.005;

      public a(Xk var1) {
         this.blockPos = var1;
      }

      @Override
      public int hashCode() {
         return this.blockPos.hashCode();
      }

      @Override
      public boolean equals(Object var1) {
         return var1 == null ? false : this.blockPos.equals(((ay.a)var1).blockPos);
      }

      public boolean a(boolean var1, ay var2, float var3) {
         XX var4 = db.minecraft.kA().k(this.blockPos);
         if (!var4.alW().afN()) {
            return false;
         } else {
            UT var5 = db.minecraft.kA().l(this.blockPos);
            if (var5.ZC()) {
               return false;
            } else {
               boolean var6 = this.aUX();
               if (this.bLz != null) {
                  aCN var7;
                  if (var6) {
                     this.bLz.lq().p(0.0F, 1.0F, 0.0F);
                     var7 = new aCN(-16711936);
                  } else {
                     this.bLz.lq().p(1.0F, 0.0F, 0.0F);
                     var7 = new aCN(-65536);
                  }

                  ais var8 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                  if (var8.treasureChestReplaceParticles.isTrue()) {
                     ci.a(this.bLz.lk() - 0.1, this.bLz.ll() - 0.1, this.bLz.lm() - 0.1, 0.2, 0.2, 0.2, var7, true, true, var3);
                  }
               }

               if (var1 || var6) {
                  ci.a(
                     this.blockPos.getX() + 0.5,
                     this.blockPos.getY() + 1.2,
                     this.blockPos.getZ() + 0.5,
                     "Progress: " + this.bLy,
                     var2.textModeSettings.iG().isTrue(),
                     false,
                     false,
                     false,
                     var3
                  );
               }

               return var6;
            }
         }
      }

      private boolean aUX() {
         if (this.bLz == null) {
            return false;
         } else {
            UP var1 = db.minecraft.UP();
            Vector3d var2 = var1.WJ().normalize(bi.bBS()).mul(0.005);
            Object var3 = asA.bbe();

            for (double var4 = 0.0; var4 < 5.0; var4 += 0.005) {
               var3 = var3.add(var2, bi.bBS());
               double var6 = var3.x();
               double var8 = var3.y();
               double var10 = var3.z();
               if (XG.F(var6, this.bLz.lk(), 0.1) && XG.F(var8, this.bLz.ll(), 0.1) && XG.F(var10, this.bLz.lm(), 0.1)) {
                  return true;
               }
            }

            return false;
         }
      }
   }
}
