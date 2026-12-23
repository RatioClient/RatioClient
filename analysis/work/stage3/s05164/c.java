package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.badlion.a.UI;
import net.badlion.a.UJ;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.aBN;
import net.badlion.a.aCN;
import net.badlion.a.aeQ;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajX;
import net.badlion.a.anO;
import net.badlion.a.aoz;
import net.badlion.a.asA;
import net.badlion.a.asf;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.db;
import net.badlion.a.eV;
import net.badlion.a.eZ;
import net.badlion.a.fO;
import net.badlion.a.fY;
import net.badlion.a.ft;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.cB;
import org.joml.Quaternionf;
import org.joml.Vector3f;

public class c extends aiP {
   private static final int byx = 3;
   private static final int byy = 200;
   private net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.a byz = null;
   private long byA = 0L;
   private boolean byB = false;
   private double byC = -1.0;
   private long byD = -1L;
   private double byE;
   private double byF;
   private double byG;
   private boolean byH;
   private final Map<Integer, UI> byI = new HashMap<>();
   private final List<net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.d> byJ = new ArrayList<>();
   private UI byK;

   private boolean L(double var1, double var3, double var5) {
      double var7 = Math.abs(var1 - var3);
      if (var7 > 180.0) {
         var7 = 360.0 - var7;
      }

      return var7 <= var5;
   }

   private double f(double var1, double var3) {
      double var5 = Math.toDegrees(Math.acos(var1 / 0.04F));
      double var7 = Math.toDegrees(Math.asin(var3 / 0.04F));
      if (var1 < 0.0) {
         var7 = 180.0 - var7;
      }

      if (var3 < 0.0) {
         var5 = 360.0 - var5;
      }

      var5 %= 360.0;
      var7 %= 360.0;
      if (var5 < 0.0) {
         var5 += 360.0;
      }

      if (var7 < 0.0) {
         var7 += 360.0;
      }

      double var9 = var5 - var7;
      if (var9 < -180.0) {
         var9 += 360.0;
      }

      if (var9 > 180.0) {
         var9 -= 360.0;
      }

      return var7 + var9 / 2.0;
   }

   public void aOc() {
      if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableBaitList.isTrue()) {
         ais.bhw.aEs();
      }

      if (!this.aOe()) {
         this.aOd();
      }
   }

   @aiG
   private void c(eV var1) {
      UI var2 = var1.kw();
      if (var2.XJ()) {
         this.byI.put(var2.Wy(), var2);
      }
   }

   @aiG
   private void a(eZ var1) {
      UI var2 = var1.kw();
      if (var2.XJ()) {
         this.byI.remove(var2.Wy());
      }
   }

   private void aOd() {
      if (ais.bhw.aEm() && this.byz == null && asw.isOnSkyblock() && !asw.isInDungeon()) {
         this.byz = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.a(asw.getCurrentIsland());
      }
   }

   public boolean aOe() {
      return this.byz != null;
   }

   @aiK(
      aDT = 20
   )
   private boolean aOf() {
      if (this.byz == null) {
         return true;
      } else if (!asw.isOnSkyblock()) {
         asf.aRT().aRP().P(this.byz.aOp());
         ais.bhq.save();
         this.byz = null;
         return true;
      } else {
         asw.b var1 = asw.getCurrentIsland();
         boolean var2 = var1 != null && (this.byz.aOm() == null || this.byz.aOm() != var1);
         int var3 = 120000;
         if (!var2 && (this.byB || this.byA + var3 >= System.currentTimeMillis())) {
            return false;
         } else {
            asf.aRT().aRP().P(this.byz.aOp());
            ais.bhq.save();
            this.byz = null;
            this.byI.clear();
            return true;
         }
      }
   }

   @aiK(
      aDT = 20
   )
   private void tick() {
      long var1 = System.currentTimeMillis();
      ArrayList var3 = new ArrayList();

      for (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.d var5 : this.byJ) {
         if (var1 - var5.aOq().tL > 700L) {
            var3.add(var5);
         }
      }

      this.byJ.retainAll(var3);
   }

   private net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b a(UI var1, double var2, double var4, double var6, double var8, double var10) {
      double var12 = var4 - var1.lP();
      float var14 = this.byH ? 1.5F : 0.5F;
      if (Math.abs(var12) > var14) {
         return net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.NONE;
      } else {
         double var15 = var2 - var1.lO();
         double var17 = var6 - var1.lQ();
         double var19 = Math.sqrt(var15 * var15 + var17 * var17);
         if (var19 < 0.2) {
            return net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.EITHER;
         } else {
            float var21 = (float)Math.toDegrees(Math.atan2(0.03125, var19)) * 1.5F;
            float var22 = (float)Math.toDegrees(Math.atan2(var15, var17));
            var22 %= 360.0F;
            if (var22 < 0.0F) {
               var22 += 360.0F;
            }

            if (this.L(var8, var22, var21)) {
               return net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.ANGLE1;
            } else {
               return this.L(var10, var22, var21)
                  ? net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.ANGLE2
                  : net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.NONE;
            }
         }
      }
   }

   @aiG
   private void c(ft var1) {
      if (aiP.getSkyblockAddons().enableFishTracker.isTrue() || aiP.getSkyblockAddons().aCU()) {
         UP var2 = db.minecraft.UP();
         if (var2 != null && !this.byI.isEmpty()) {
            UJ var3 = var1.lq();
            if (var3 != null) {
               double var4 = XG.d(var2.lO(), var2.lP(), var2.lQ(), var3.lO(), var3.lP(), var3.lQ());
               boolean var6 = this.aOl() ? var3.XW() : var3.XV();
               if (var4 <= 250.0 && this.aOi() && var6 && Math.abs(var1.lo() - 0.01F) < 0.001F) {
                  double var7 = this.f(var1.ln(), -var1.lp());
                  double var9 = this.f(-var1.ln(), var1.lp());
                  ArrayList var11 = new ArrayList();
                  ArrayList var12 = new ArrayList();

                  for (UI var14 : this.byI.values()) {
                     if (!var14.isDead() && !var11.contains(var14.Wy()) && !var12.contains(var14.Wy())) {
                        net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b var15 = this.a(var14, var1.lk(), var1.ll(), var1.lm(), var7, var9);
                        if (var15 == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.ANGLE1) {
                           var11.add(var14.Wy());
                        } else if (var15 == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.ANGLE2) {
                           var12.add(var14.Wy());
                        } else if (var15 == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.b.EITHER) {
                           var11.add(var14.Wy());
                           var12.add(var14.Wy());
                        }
                     }
                  }

                  if (!var11.isEmpty() || !var12.isEmpty()) {
                     boolean var39 = false;
                     long var40 = System.currentTimeMillis();
                     Iterator var16 = this.byJ.iterator();

                     while (true) {
                        net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.d var17;
                        net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR var18;
                        double var19;
                        ArrayList var21;
                        while (true) {
                           if (!var16.hasNext()) {
                              if (!var39) {
                                 var11.removeAll(var12);
                                 if (!var11.isEmpty()) {
                                    net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR var41 = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR(
                                       var40, var7, var1.lk(), var1.lm()
                                    );

                                    for (Integer var45 : var11) {
                                       UI var47 = this.byI.get(var45);
                                       if (var45 != null && !var47.isDead()) {
                                          double var20 = var47.lO() - var1.lk();
                                          double var50 = var47.lQ() - var1.lm();
                                          double var52 = Math.sqrt(var20 * var20 + var50 * var50);
                                          var41.byP.put(var45, var52);
                                       }
                                    }

                                    this.byJ.add(new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.d(var41, var11));
                                 } else if (!var12.isEmpty()) {
                                    net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR var42 = new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR(
                                       var40, var9, var1.lk(), var1.lm()
                                    );

                                    for (Integer var46 : var12) {
                                       UI var48 = this.byI.get(var46);
                                       if (var46 != null && !var48.isDead()) {
                                          double var49 = var48.lO() - var1.lk();
                                          double var51 = var48.lQ() - var1.lm();
                                          double var53 = Math.sqrt(var49 * var49 + var51 * var51);
                                          var42.byP.put(var46, var53);
                                       }
                                    }

                                    this.byJ.add(new net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.d(var42, var12));
                                    return;
                                 }

                                 return;
                              }

                              return;
                           }

                           var17 = (net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.d)var16.next();
                           var18 = var17.aOq();
                           if (var40 - var18.tL <= 200L) {
                              if (this.L(var18.byM, var7, 16.0)) {
                                 var21 = var11;
                                 var19 = var7;
                                 break;
                              }

                              if (this.L(var18.byM, var9, 16.0)) {
                                 var21 = var12;
                                 var19 = var9;
                                 break;
                              }
                           }
                        }

                        if (!Collections.disjoint(var17.aOr(), var21)) {
                           HashSet var22 = new HashSet();

                           for (int var24 : var21) {
                              if (var17.aOr().contains(var24) && var18.byP.containsKey(var24)) {
                                 UI var25 = this.byI.get(var24);
                                 if (var25 != null && !var25.isDead()) {
                                    double var26 = var18.byP.get(var24);
                                    double var28 = var25.lO() - var1.lk();
                                    double var30 = var25.lQ() - var1.lm();
                                    double var32 = Math.sqrt(var28 * var28 + var30 * var30);
                                    double var34 = var26 - var32;
                                    if (var32 < 0.2 || var34 > -0.1 && var34 < 0.3) {
                                       if (var2.Zd() != null && var2.Zd().Wy() == var24 && var18.byL > 3) {
                                          double var36 = XG.d(var25.lO(), var25.lP(), var25.lQ(), var3.lO(), var3.lP(), var3.lQ());
                                          if (this.byC <= -1.0 || this.byD <= -1L) {
                                             this.byC = var36;
                                             this.byD = System.currentTimeMillis();
                                             continue;
                                          }

                                          if (var36 > this.byC && System.currentTimeMillis() - this.byD >= 200L) {
                                             this.byC = -1.0;
                                             this.byD = -1L;
                                             continue;
                                          }

                                          if (var36 < this.byC) {
                                             this.byC = var36;
                                             this.byD = System.currentTimeMillis();
                                             this.byE = var3.lO();
                                             this.byF = var3.lP();
                                             this.byG = var3.lQ();
                                             ais var38 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                                             if (var36 <= 0.15 && (var38.playFishNotificationSound.isTrue() || var38.aCU())) {
                                                var2.b("note.pling", 1.0F, 1.0F);
                                             }
                                          }
                                       }

                                       var18.byP.put(var24, var32);
                                       var22.add(var24);
                                    }
                                 }
                              }
                           }

                           if (!var22.isEmpty()) {
                              var17.aOr().retainAll(var22);
                              var18.byP.keySet().retainAll(var22);
                              var18.tL = var40;
                              var18.byL++;
                              var18.byM = var19;
                              var39 = true;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @aiG
   private void a(fY var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var2.enableFishTracker.isTrue()) {
         if (ais.bhw.aEm() && this.aOi() || !(this.byC > 0.0) && this.byD <= 0L) {
            if (this.byC > 0.0 && this.byC < 8.5 && this.byD > 0L && this.aOi()) {
               net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b var3 = var2.fishTrackerMarker;
               aCN var4;
               if (this.byC <= 0.15) {
                  var4 = WY.DARK_RED.getModColor();
               } else if (this.byC <= 2.0) {
                  var4 = WY.RED.getModColor();
               } else if (this.byC <= 5.0) {
                  var4 = WY.GOLD.getModColor();
               } else {
                  var4 = WY.GRAY.getModColor();
               }

               if (var3 == net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.b.NUMBERS) {
                  cB.a(new cB.a((int)this.byC + "m", var4), false, true, this.byE, this.byF, this.byG);
               } else {
                  try (aF.b var5 = aF.push(true)) {
                     db.iW.aes();
                     db.iW.adZ();
                     db.iW.n(770, 771, 1, 0);
                     db.iW.dg(7425);
                     db.iW.i(516, 0.0F);
                     db.ja.a(7, Wf.a.POSITION_TEX_COLOR);
                     db.iW.dM(false);
                     db.iW.adX();
                     db.jl.lZ(aeQ.DANGER.getTextureKey());
                     float var7 = XG.v((float)(1.0 / this.byC), 0.45F, 1.0F);
                     Vector3f var8 = bi.N(var7 / 2.0F, var7 / 2.0F, 0.0F);
                     Vector3f var9 = bi.N(var7 / 2.0F, -var7 / 2.0F, 0.0F);
                     Vector3f var10 = bi.N(-var7 / 2.0F, -var7 / 2.0F, 0.0F);
                     Vector3f var11 = bi.N(-var7 / 2.0F, var7 / 2.0F, 0.0F);
                     float var12 = 0.0F;
                     float var13 = (float)Math.toRadians(-90.0);
                     if (db.minecraft.kA() != null) {
                        var12 = (float)Math.toRadians(-db.minecraft.getRenderManager().getPlayerViewY());
                        var13 = (float)Math.toRadians(db.minecraft.getRenderManager().getPlayerViewX());
                     }

                     Quaternionf var14 = bi.a(bi.H(var12, 0.0F, 1.0F, 0.0F));
                     Quaternionf var15 = bi.a(bi.H(var13, 1.0F, 0.0F, 0.0F));
                     float var16 = (float)db.minecraft.getRenderManager().acs();
                     float var17 = (float)db.minecraft.getRenderManager().act();
                     float var18 = (float)db.minecraft.getRenderManager().acu();
                     Vector3f var19 = bi.N(var16, var17, var18);
                     Vector3f var20 = bi.N((float)this.byE, (float)this.byF, (float)this.byG);
                     var8.rotate(var15).rotate(var14).add(var20).sub(var19);
                     var9.rotate(var15).rotate(var14).add(var20).sub(var19);
                     var10.rotate(var15).rotate(var14).add(var20).sub(var19);
                     var11.rotate(var15).rotate(var14).add(var20).sub(var19);
                     db.ja.A(var8.x, var8.y, var8.z).b(0.0, 0.0).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
                     db.ja.A(var9.x, var9.y, var9.z).b(0.0, 1.0).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
                     db.ja.A(var10.x, var10.y, var10.z).b(1.0, 1.0).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
                     db.ja.A(var11.x, var11.y, var11.z).b(1.0, 0.0).B(var4.bqZ(), var4.bra(), var4.brb(), var4.getAlpha()).endVertex();
                     db.ja.RH();
                     db.iW.adY();
                     db.iW.dM(true);
                     db.iW.aet();
                  }
               }
            }
         } else {
            this.byC = -1.0;
            this.byD = -1L;
         }
      }
   }

   public void c(aoz var1) {
      FishingData.Event var2 = ais.bhK.aOg();
      FishingData.a var3 = asf.aRT().aRP().a(var2);
      FishingData.a var4 = asf.aRT().fK(true).a(var2);
      if (var1.getId().equals("YETI") || var1.getId().equals("SEA_EMPEROR") || var1.getId().equals("LORD_JAWBUS")) {
         var3.Q(System.currentTimeMillis());
         var3.fH(0);
         var4.Q(System.currentTimeMillis());
         var4.fH(0);
      }

      var3.b(var1);
      var4.b(var1);
      var3.fD(var3.aNW() + 1);
      if (asf.bas()) {
         var4.fD(var4.aNW() + 1);
      }

      ais.bhq.save();
   }

   @aiG
   private void a(fO var1) {
      if (var1.lH() && var1.lI().bau() == ajX.FISHING && this.byz != null) {
         this.byz.Q(this.byz.aOp() + var1.lJ());
      }
   }

   public boolean a(anO var1) {
      return var1.aQB().e(ajX.FISHING);
   }

   public FishingData.Event aOg() {
      long var1 = asA.baU();
      if (var1 >= 243L && var1 <= 251L) {
         return FishingData.Event.SPOOKY;
      } else {
         if (ais.bhL.a(net.badlion.a.amy.c.FISHING_FESTIVAL)) {
            int var3 = asA.baW();
            if (var3 <= 3) {
               return FishingData.Event.FESTIVAL;
            }
         } else if (ais.bhL.a(net.badlion.a.amy.c.EXTRA_EVENT) && var1 >= 177L && var1 <= 179L) {
            return FishingData.Event.FESTIVAL;
         }

         asw var4 = asw.getCurrentLocation();
         if (var4 == asw.JERRY_POND || var4 == asw.JERRYS_WORKSHOP) {
            return FishingData.Event.WINTER;
         } else if (var4 != null && var4.isInNether()) {
            return FishingData.Event.CRIMSON_ISLE;
         } else if (var4 != null && var4.isCrystalHollows()) {
            return FishingData.Event.CRYSTAL_HOLLOWS;
         } else {
            return var4 == asw.OASIS ? FishingData.Event.OASIS : FishingData.Event.NORMAL;
         }
      }
   }

   public boolean D(UI var1) {
      if (this.byK != null && var1.Wz() && !var1.lb()) {
         boolean var2 = asy.aa(var1);
         if (!var2) {
            return false;
         } else {
            ais var3 = db.getInstance().getActiveModProfile().getSkyblockAddons();
            if (var3.hidePlayersNearFishingBob.isFalse()) {
               return false;
            } else {
               int var4 = var3.hidePlayersNearFishingBobRadius.intValue();
               return var1.f(this.byK) < var4 * var4;
            }
         }
      } else {
         return false;
      }
   }

   public void E(UI var1) {
      this.byK = var1;
   }

   public net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.a aOh() {
      return this.byz;
   }

   public void R(long var1) {
      this.byA = var1;
   }

   public void fB(boolean var1) {
      this.byB = var1;
   }

   public boolean aOi() {
      return this.byB && !ais.bhw.aEm() ? (this.byB = false) : this.byB;
   }

   public long aOj() {
      return this.byA;
   }

   public double aOk() {
      return asf.aRT().aRP().aNV();
   }

   public void fC(boolean var1) {
      this.byH = var1;
   }

   public boolean aOl() {
      return this.byH;
   }

   @aBN
   public static class a {
      private final asw.b locationStartedAt;
      private final long timeStarted;
      private double xpGained;
      private int seaCreaturesCaught;

      public a(asw.b var1) {
         this.locationStartedAt = var1;
         this.timeStarted = System.currentTimeMillis();
      }

      public asw.b aOm() {
         return this.locationStartedAt;
      }

      public int aOn() {
         return this.seaCreaturesCaught;
      }

      public void fI(int var1) {
         this.seaCreaturesCaught = var1;
      }

      public long aOo() {
         return this.timeStarted;
      }

      public double aOp() {
         return this.xpGained;
      }

      public void Q(double var1) {
         this.xpGained = var1;
      }
   }

   private static enum b {
      NONE,
      EITHER,
      ANGLE1,
      ANGLE2;
   }

   public static class cR {
      public int byL = 0;
      public long tL;
      public double byM;
      public double byN;
      public double byO;
      public final Map<Integer, Double> byP = new HashMap<>();

      public cR(long var1, double var3, double var5, double var7) {
         this.tL = var1;
         this.byM = var3;
         this.byN = var5;
         this.byO = var7;
      }
   }

   public static class d {
      private final net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR byQ;
      private final List<Integer> byR;

      public d(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR var1, List<Integer> var2) {
         this.byQ = var1;
         this.byR = var2;
      }

      public net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.cR aOq() {
         return this.byQ;
      }

      public List<Integer> aOr() {
         return this.byR;
      }
   }
}
