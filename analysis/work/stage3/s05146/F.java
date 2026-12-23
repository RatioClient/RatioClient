package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import net.badlion.a.MT;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vk;
import net.badlion.a.Vw;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.aCU;
import net.badlion.a.aEq;
import net.badlion.a.aEr;
import net.badlion.a.aNH;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.akC;
import net.badlion.a.akE;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fe;
import net.badlion.a.gI;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import net.badlion.clientcommon.util.aF;
import net.badlion.clientcommon.util.aV;
import net.badlion.clientcommon.util.bi;
import net.badlion.clientcommon.util.cb;
import net.badlion.clientcommon.util.ci;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL11;

public class F extends aiP {
   private static final WJ bnF = db.jd.n("skyblockaddons", "toxicrainslime.png");
   private static final WJ bnG = db.jd.n("skyblockaddons", "blankenderman.png");
   private static final WJ bnH = db.jd.n("skyblockaddons", "blankenderchest.png");
   private static final WJ bnI = db.jd.n("skyblockaddons", "critical.png");
   private static final WJ bnJ = db.jd.dY("textures/entity/beacon_beam.png");
   private static final aCN bnK = new aCN(-1);
   private static final aCN bnL = new aCN(1744830464);
   private static final aCN bnM = new aCN(WY.DARK_RED.getModColor().Ay());
   public static final aCN bnN = new aCN(0.10980392F, 0.7294118F, 0.25490198F, 1.0F);
   private final Cache<Integer, List<List<Xk>>> bnO = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.SECONDS).build();
   private int bnP = 0;

   public boolean aGr() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && asw.isOnSkyblock()
         && db.minecraft.US() == null
         && var1.greenEnderChests.isTrue()
         && asw.getCurrentLocation() == asw.DRAGONS_NEST;
   }

   public boolean aGs() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock() && var1.changeZealotColor.isTrue() && asw.getCurrentLocation() == asw.DRAGONS_NEST;
   }

   public WJ aGt() {
      return bnG;
   }

   public WJ aGu() {
      return bnF;
   }

   public void aGv() {
      db.minecraft.UM().q(bnH);
   }

   public void aGw() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      U var2 = var1.changeZealotColorColor.Ay();
      db.iW.q(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F);
   }

   public aCN aGx() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.changeZealotColorColor;
   }

   public void aGy() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      U var2 = var1.changeEnderchestColor.Ay();
      db.iW.q(var2.getRed() / 255.0F, var2.getGreen() / 255.0F, var2.getBlue() / 255.0F);
   }

   public U aGz() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.changeEnderchestColor.Ay();
   }

   @aBP
   public boolean shouldOverrideNightVisionBrightness() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock() && var1.avoidBlinkingNightVision.isTrue();
   }

   public boolean aGA() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock() && var1.disableMinionLocationWarning.isTrue();
   }

   @aBP
   public static boolean shouldRenderMountHealth() {
      ais var0 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var0.isEnabled()) {
         return true;
      } else {
         return !asw.isOnSkyblock() ? true : !var0.hidePetHealthBar.getValue();
      }
   }

   @aBP
   public boolean shouldRenderGreenBow(@NotNull Vg var1, aV var2, boolean var3) {
      UP var4 = db.minecraft.UP();
      if (var4 != null && var4.YD().l(var1)) {
         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (!var5.isEnabled() || !asw.isOnSkyblock() || var5.turnBowGreenToxicArrowPoison.isFalse() || !ais.bhb.aFW() || var1.isEmpty() || !var1.kC().aaa()) {
            return false;
         } else if (var3 && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().isTrue()) {
            List var6 = db.getInstance().eY().a(aNH.BOW);
            if (var6 != null && !var6.isEmpty()) {
               aCU var7 = (aCU)var6.get(0);
               aEr var8 = aEq.cxG.get(var7.brK());
               return var8 != null && var7.isActive() && (var2.isFirstPerson() || var2 == aV.GUI);
            } else {
               return false;
            }
         } else {
            return true;
         }
      } else {
         return false;
      }
   }

   public List<Xk> a(Xk var1, Xe var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var3.isEnabled() && asw.isOnSkyblock() && !var3.showBuildersWandOverlay.isFalse()) {
         Vg var4 = db.minecraft.UP().YD();
         String var5 = asp.ad(var4);
         if (var5 != null && var5.equals("BUILDERS_WAND")) {
            XW var6 = db.minecraft.kA().k(var1).alW();
            if (!var6.akK() && !var6.afN()) {
               var1 = var1.M(var2.getVector().x(), var2.getVector().y(), var2.getVector().z());
               if (!db.minecraft.kA().k(var1).alW().akK()) {
                  return Collections.emptyList();
               } else {
                  ArrayList var7 = Lists.newArrayList(new Xk[]{var1});
                  ArrayList var8 = Lists.newArrayList(new Xk[]{var1});
                  ArrayList var9 = Lists.newArrayList(new Xk[]{var1});

                  while (!var8.isEmpty()) {
                     ArrayList var10 = new ArrayList();

                     for (Xk var12 : var8) {
                        for (Xk var15 : this.a(var12, var6, var2, var9)) {
                           var7.add(var15);
                           if (var7.size() > 164) {
                              return Collections.emptyList();
                           }

                           var10.add(var15);
                        }
                     }

                     var8 = var10;
                  }

                  return var7;
               }
            } else {
               return Collections.emptyList();
            }
         } else {
            return Collections.emptyList();
         }
      } else {
         return Collections.emptyList();
      }
   }

   public List<Xk> b(Xk var1, Xe var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var3.isEnabled() && asw.isOnSkyblock() && !var3.showBuildersRulerOverlay.isFalse()) {
         UP var4 = db.minecraft.UP();
         Vg var5 = var4.YD();
         String var6 = asp.ad(var5);
         if (var6 != null && var6.equals("BUILDERS_RULER")) {
            Yc var7 = db.minecraft.kA();
            XX var8 = var7.k(var1);
            XW var9 = var8.alW();
            if (var9.akK() || var9.afN()) {
               return Collections.emptyList();
            } else if (!var8.amo() && !var8.amp()) {
               boolean var10 = var4.lL();
               if (!var10) {
                  var1 = var1.M(0, 1, 0);
                  var8 = var7.k(var1);
                  var9 = var8.alW();
               }

               if (!var8.alW().akK() && !var10) {
                  return Collections.emptyList();
               } else if (var10 || !var8.amo() && !var8.amp()) {
                  ArrayList var11 = Lists.newArrayList(new Xk[]{var1});

                  for (int var12 = 0; var12 < 239; var12++) {
                     Xk var13 = var1.a(var2, var12 + 1);
                     XX var14 = var7.k(var13);
                     XX var15 = var7.k(var13.M(0, 1, 0));
                     XW var16 = var14.alW();
                     if (!var9.equals(var16) || var16.akK() && var10 || var10 && var15.amo() || var10 && (var14.amo() || var14.amp()) || !var16.akK() && !var10
                        )
                      {
                        break;
                     }

                     var11.add(var13);
                  }

                  return var11;
               } else {
                  return Collections.emptyList();
               }
            } else {
               return Collections.emptyList();
            }
         } else {
            return Collections.emptyList();
         }
      } else {
         return Collections.emptyList();
      }
   }

   public List<List<Xk>> b(XX var1, Xk var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var3.isEnabled() && asw.isOnSkyblock() && !var3.jungleAxeTreecapitatorIndicator.isFalse() && var1 != null && var1.alW().akp()) {
         String var4 = asp.ad(db.minecraft.UP().YD());
         byte var5 = 0;
         if ("TREECAPITATOR_AXE".equals(var4)) {
            var5 = 35;
         } else if ("JUNGLE_AXE".equals(var4)) {
            var5 = 10;
         }

         if (var5 == 0) {
            return null;
         } else {
            if (this.bnP != var5) {
               this.bnO.invalidateAll();
               this.bnP = var5;
            }

            List var6 = (List)this.bnO.getIfPresent(var2.ajm());
            if (var6 != null) {
               return var6;
            } else {
               ArrayList var7 = new ArrayList();
               ArrayList var8 = new ArrayList();
               ArrayList var9 = new ArrayList();
               ArrayList var10 = new ArrayList();
               var8.add(var2);
               var7.add(var2);
               ArrayList var11 = Lists.newArrayList(new Xk[]{var2});

               while (var11 != null && !var11.isEmpty()) {
                  ArrayList var12 = new ArrayList();

                  for (Xk var14 : var11) {
                     var12.addAll(this.a(var14, var7));
                  }

                  if (var8.size() + var12.size() <= var5) {
                     var8.addAll(var12);
                     var11 = var12;
                  } else {
                     var9.addAll(var12);
                     var11 = null;
                  }
               }

               var10.add(var8);
               var10.add(var9);
               this.bnO.put(var2.ajm(), var10);
               return var10;
            }
         }
      } else {
         return null;
      }
   }

   public List<Xk> a(Xk var1, List<Xk> var2) {
      ArrayList var3 = new ArrayList();
      int[] var4 = new int[]{-1, 0, 1};

      for (int var8 : var4) {
         for (int var12 : var4) {
            for (int var16 : var4) {
               if (var8 != 0 || var12 != 0 || var16 != 0) {
                  Xk var17 = var1.M(var8, var12, var16);
                  if (!this.a(var2, var17)) {
                     var2.add(var17);
                     XX var18 = db.minecraft.kA().k(var17);
                     if (var18.alW().akp()) {
                        var3.add(var17);
                     }
                  }
               }
            }
         }
      }

      return var3;
   }

   private boolean a(List<Xk> var1, Xk var2) {
      for (Xk var4 : var1) {
         if (var4.ajm() == var2.ajm()) {
            return true;
         }
      }

      return false;
   }

   public List<Xk> a(Xk var1, XW var2, Xe var3, List<Xk> var4) {
      ArrayList var5 = new ArrayList();
      int[] var6 = new int[]{-1, 0, 1};

      for (int var10 : var6) {
         for (int var14 : var6) {
            for (int var18 : var6) {
               if ((var3.getAxis() != Xe.a.X || var10 == 0) && (var3.getAxis() != Xe.a.Y || var14 == 0) && (var3.getAxis() != Xe.a.Z || var18 == 0)) {
                  int var19 = 0;
                  if (var10 == 0) {
                     var19++;
                  }

                  if (var14 == 0) {
                     var19++;
                  }

                  if (var18 == 0) {
                     var19++;
                  }

                  if (var19 == 2) {
                     Xk var20 = var1.M(var10, var14, var18);
                     if (!this.a(var4, var20)) {
                        var4.add(var20);
                        XX var21 = db.minecraft.kA().k(var20);
                        if (var21.alW().akK()) {
                           Xk var22 = var20.M(-var3.getVector().x(), -var3.getVector().y(), -var3.getVector().z());
                           XX var23 = db.minecraft.kA().k(var22);
                           if (var2.equals(var23.alW())) {
                              var5.add(var20);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var5;
   }

   public boolean aGB() {
      int var1 = db.minecraft.getGameSettings().agP().getKeyCode();
      boolean var2 = false;

      try {
         if (var1 < 0) {
            var2 = db.minecraft.cG(var1 + 100);
         } else {
            var2 = db.minecraft.isKeyDown(var1);
         }
      } catch (Throwable var4) {
         var4.printStackTrace();
      }

      return var2;
   }

   public int a(UI var1, int var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      Integer var4 = this.u(var1);
      if (var4 != null) {
         return var4;
      } else {
         if (var1 instanceof UP && var3.isEnabled() && var3.criticalDungeonTeammates.isTrue() && asw.isInDungeon()) {
            akE var5 = ais.bhD.aIQ().get(((UP)var1).getName());
            if (var5 != null) {
               if (var5.isCritical()) {
                  return WY.RED.getColor();
               }

               if (var5.aJE()) {
                  return WY.YELLOW.getColor();
               }
            }
         }

         return var2;
      }
   }

   public void cX(float var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var2.aCQ().cM(var1);
      ais.bhz.db(var1);
      if (asw.isOnSkyblock()) {
         if (var2.radiusShowcase.isTrue()) {
            ais.bhO.aEE();
         }

         if (asw.isInDungeon() && var2.criticalDungeonTeammates.isTrue()) {
            UI var3 = db.minecraft.Vj();
            double var4 = var3.Xu() + (var3.lO() - var3.Xu()) * var1;
            double var6 = var3.Xv() + (var3.lP() - var3.Xv()) * var1;
            double var8 = var3.Xw() + (var3.lQ() - var3.Xw()) * var1;
            byte var10 = 25;

            for (Entry var12 : ais.bhD.aIQ().entrySet()) {
               akE var13 = (akE)var12.getValue();
               UP var14 = db.minecraft.kA().eU((String)var12.getKey());
               if (var14 != null) {
                  double var15 = var14.Xu() + (var14.lO() - var14.Xu()) * var1;
                  double var17 = var14.Xv() + (var14.lP() - var14.Xv()) * var1;
                  double var19 = var14.Xw() + (var14.lQ() - var14.Xw()) * var1;
                  var15 -= var4;
                  var17 -= var6;
                  var19 -= var8;
                  if (var14.lL()) {
                     var17 -= 0.65F;
                  }

                  var17 += var14.getHeight() / 2.0F + 0.25F;
                  float var21 = 1.6F;
                  float var22 = 0.016666668F * var21;
                  db.iW.aes();
                  List var23 = db.getInstance().eY().H(var14.WI());
                  boolean var24 = false;
                  if (var23 != null) {
                     for (aCU var26 : var23) {
                        if (var26.brv() == aNH.INSIDER_NAMETAG_MESSAGE) {
                           var24 = true;
                           break;
                        }
                     }
                  }

                  boolean var71 = true;
                  UP var73 = db.minecraft.UP();
                  double var27 = var14.lO() - var73.lO();
                  double var29 = var14.lP() - var73.lP();
                  double var31 = var14.lQ() - var73.lQ();
                  if (var27 * var27 + var29 * var29 + var31 * var31 > 100.0) {
                     var71 = false;
                  }

                  db.iW.z(var15, var17 + (var24 ? 2.4 : 2.1) + (var71 ? 0.0 : -0.3), var19);
                  if (!db.getInstance().fr().is1_17AndUp()) {
                     GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                  }

                  Vw var33 = db.minecraft.getRenderManager();
                  float var34 = -var33.getPlayerViewY();
                  float var35 = var33.getPlayerViewX();
                  db.iW.A(var34, 0.0F, 1.0F, 0.0F);
                  db.iW.A(var35, 1.0F, 0.0F, 0.0F);
                  db.iW.r(-var22, -var22, var22);
                  db.iW.adW();
                  db.iW.dM(false);
                  db.iW.adX();
                  db.iW.adZ();
                  db.iW.n(770, 771, 1, 0);
                  db.iW.aem();
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  db.iW.adT();
                  if (var2.criticalDungeonTeammates.isTrue() && !var13.aJF() && (var13.isCritical() || var13.aJE())) {
                     Wf var36 = db.ja;
                     db.minecraft.UM().q(bnI);
                     var36.a(7, Wf.a.POSITION_TEX);
                     var36.A(-var10 / 2.0F, -var10 / 2.0F, 0.0).b(0.0, 0.0).endVertex();
                     var36.A(-var10 / 2.0F, var10 / 2.0F, 0.0).b(0.0, 1.0).endVertex();
                     var36.A(var10 / 2.0F, var10 / 2.0F, 0.0).b(1.0, 1.0).endVertex();
                     var36.A(var10 / 2.0F, -var10 / 2.0F, 0.0).b(1.0, 0.0).endVertex();
                     var36.RH();
                     String var37 = "";
                     if (var13.aJE()) {
                        var37 = "LOW";
                     } else if (var13.isCritical()) {
                        var37 = "CRITICAL";
                     }

                     db.minecraft.UO().c(var37, -db.minecraft.UO().cq(var37) / 2.0F, var10 / 2.0F + 2.0F, -1, true);
                  }

                  db.iW.adY();
                  db.iW.dM(true);
                  db.iW.aea();
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  db.iW.aet();
               }
            }
         } else if (asw.isInDungeon() && db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDe()) {
            this.aGC();
         }

         if (asw.isInDungeon() && var2.dungeonTeamNameHighlight.isTrue()) {
            for (Entry var48 : ais.bhD.aIQ().entrySet()) {
               akE var5 = (akE)var48.getValue();
               UP var53 = db.minecraft.kA().eU((String)var48.getKey());
               if (var53 != null) {
                  double var7 = var53.Xu() + (var53.lO() - var53.Xu()) * var1;
                  double var9 = var53.Xv() + (var53.lP() - var53.Xv()) * var1;
                  double var57 = var53.Xw() + (var53.lQ() - var53.Xw()) * var1;
                  if (db.getInstance().getWrapper().getActiveModProfile().getLevelHead().isEnabled()) {
                     var9 += 0.15;
                  }

                  float var59 = 1.0F;
                  if (ais.s(var53)) {
                     var59 = ais.t(var53);
                  }

                  ci.a(
                     var7,
                     var9 + 2.0F * var59 + 1.0,
                     var57,
                     WY.YELLOW + "[" + var5.aJD().getFirstLetter() + "] " + WY.GREEN + var5.getName(),
                     false,
                     true,
                     false,
                     true,
                     var1
                  );
               }
            }
         }

         if (asw.getCurrentLocation() == asw.DWARVEN_MINES && var2.puzzlerSolver.isTrue()) {
            Vector3i var46 = ais.bhl.aFM();
            if (var46 != null) {
               db.iW.aen();
               db.iW.adT();
               db.iW.adZ();
               db.iW.n(770, 771, 1, 0);
               W.a(var2.puzzlerSolverColor.Ay());
               db.iW.aes();
               Vector3d var49 = bi.l(db.ja.afe());
               db.iW.b(var49.negate());
               Wf var51 = db.ja;
               var51.a(7, Wf.a.POSITION);
               var51.A(var46.x + 1.01, var46.y + 1.01, var46.z + 1.01).endVertex();
               var51.A(var46.x + 1.01, var46.y + 1.01, var46.z - 0.01).endVertex();
               var51.A(var46.x - 0.01, var46.y + 1.01, var46.z - 0.01).endVertex();
               var51.A(var46.x - 0.01, var46.y + 1.01, var46.z + 1.01).endVertex();
               var51.RH();
               db.iW.aet();
               GL11.glLineWidth(1.0F);
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.aea();
               db.iW.adT();
               db.iW.aem();
            }
         }

         if (var2.minesOfDivanMetalDetectorHelper.isTrue() && asw.getCurrentLocation() != null && asw.getCurrentLocation() == asw.MINES_OF_DIVAN) {
            Set var47 = ais.bht.aEd();
            if (var47.size() == 1) {
               for (Vector3i var52 : var47) {
                  Vw var54 = db.minecraft.getRenderManager();
                  double var55 = var52.x + 0.5;
                  double var56 = var52.y + 1.5;
                  double var58 = var52.z + 0.5;
                  double var60 = var55 - var54.acs();
                  double var62 = var56 - var54.act();
                  double var65 = var58 - var54.acu();
                  double var67 = Math.sqrt(var60 * var60 + var62 * var62 + var65 * var65);
                  String var68 = (int)var67 + "m§r";
                  double var69 = db.minecraft.getGameSettings().agq() * 12.0;
                  if (var67 > var69) {
                     var60 = var60 / var67 * var69;
                     var62 = var62 / var67 * var69;
                     var65 = var65 / var67 * var69;
                     var67 = var69;
                  }

                  float var70 = ((float)var67 * 0.1F + 1.0F) * 0.0266F;
                  String var72 = "Metal";
                  float var74 = -var54.getPlayerViewY();
                  float var75 = var54.getPlayerViewX();
                  float var28 = 180.0F;
                  Vector3d var30 = db.minecraft.UP().Zm();
                  Vector3d var77 = db.minecraft.UP().WJ().normalize(bi.bBS());
                  Vector3d var32 = bi.Z(var55, var56, var58).sub(var30);
                  Vector3d var78 = var77.mul(var32.dot(var77), bi.bBS());
                  double var79 = var32.length();
                  double var80 = var32.sub(var78, bi.bBS()).lengthSquared();
                  double var38 = XG.sin(10.0) * var79 / XG.cos(10.0);
                  boolean var76 = var80 <= var38;
                  String var40 = (var76 ? var72 + " " : "") + "[" + var68 + "]";
                  aCN var41 = bnK;
                  aCN var42 = bnL;
                  int var43 = (int)(db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 10.0F, var40) / 2.0F);
                  db.iW.aes();
                  db.iW.s((float)var60, (float)var62 + 1.5F, (float)var65);
                  if (!db.getInstance().fr().is1_17AndUp()) {
                     GL11.glNormal3f(0.0F, 1.0F, 0.0F);
                  }

                  db.iW.A(var74, 0.0F, 1.0F, 0.0F);
                  db.iW.A(var75, 1.0F, 0.0F, 0.0F);
                  db.iW.A(var28, 0.0F, 0.0F, 1.0F);
                  db.iW.r(var70, var70, var70);
                  db.iW.adZ();
                  db.iW.n(770, 771, 1, 0);
                  db.iW.aen();
                  db.iW.dM(false);
                  db.iW.adX();
                  db.iW.aek();
                  db.iW.L(1.0F, 3.0F);
                  byte var44 = 0;
                  if (!var76) {
                     var44 += 4;
                  }

                  if (var42.isEnabled()) {
                     db.iY.a(-var43 - 2, -2, var43 + var44, 9, var42);
                  }

                  db.iW.L(1.0F, 1.0F);
                  if (var42.isEnabled()) {
                     db.iY.f(-var43 - 1, -1, var43 + var44 - 1, 8, W.S(38, 0, 0, 0));
                  }

                  db.iW.L(1.0F, 7.0F);
                  if (var42.isEnabled()) {
                     db.iY.f(-var43 - 2, -2, var43 + var44, 9, W.S(40, var42.Ay().getRed(), var42.Ay().getGreen(), var42.Ay().getBlue()));
                  }

                  db.iW.L(1.0F, 5.0F);
                  if (var42.isEnabled()) {
                     db.iY.f(-var43 - 1, -1, var43 + var44 - 1, 8, W.S(38, 0, 0, 0));
                  }

                  db.iW.ael();
                  db.iW.aem();
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  var43 = this.a((var76 ? var72 + " " : "") + "[", var41, -var43) - 1;
                  var43 = this.a(WY.getTextWithoutFormattingCodes(var68), var41, var43) - 1;
                  this.a("]", var41, var43);
                  db.iW.aea();
                  db.iW.adY();
                  db.iW.dM(true);
                  db.iW.aet();
               }
            }
         }
      }
   }

   @aiG
   private void b(fe var1) {
      List var2 = ais.bhb.aFX();
      if (var2.size() > 0) {
         this.V(var2);
      }
   }

   private int a(String var1, aCN var2, int var3) {
      float var4 = 2.0F * cb.bCT();
      aF.glPushMatrix();
      aF.glScalef(1.0F / var4, 1.0F / var4, 1.0F);
      int var5 = (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var3 * var4, -2.0F * var4, 10.0F * var4, var1, var2, false);
      db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var3 * var4, -2.0F * var4, 10.0F * var4, var1, var2, false);
      aF.glPopMatrix();
      return (int)(var5 / var4) + 2;
   }

   public Integer u(UI var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var2.isEnabled()) {
         return null;
      } else {
         if (var1.Wz()) {
            if (!asw.isInDungeon() || var1.lb()) {
               return null;
            }

            if (var2.realLividTracker.isTrue()) {
               int var3 = ais.bhD.aIE();
               if (var3 != -1 && var1.Wy() == var3) {
                  return ais.bhD.aIF();
               }
            }
         }

         return null;
      }
   }

   public void aGC() {
      if (!akC.bsl.isEmpty()) {
         db.iW.aes();
         db.iW.aen();
         db.iW.dM(false);
         db.iW.adT();
         db.iW.adZ();
         db.iW.aW(770, 771);
         Vector3d var1 = bi.l(db.ja.afe());
         db.iW.b(var1.negate());
         db.iW.ci(4.0F);
         Wf var2 = db.ja;
         U var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().tripwireColor.Ay();

         for (Entry var5 : akC.bsl.entrySet()) {
            Xk var6 = db.jd.n((Long)var5.getKey());
            if (var6 != null) {
               XX var7 = (XX)var5.getValue();
               Xe var8 = var7.g(var6);
               if (var8 != null) {
                  var2.a(3, Wf.a.POSITION_COLOR);
                  if (var8.getAxis() == Xe.a.X) {
                     var2.A(var6.getX() - 0.5, var6.getY() + 0.2, var6.getZ() + 0.5)
                        .p(var3.getRed(), var3.getGreen(), var3.getBlue(), var3.getAlpha())
                        .endVertex();
                     var2.A(var6.getX() + 1.5, var6.getY() + 0.2, var6.getZ() + 0.5)
                        .p(var3.getRed(), var3.getGreen(), var3.getBlue(), var3.getAlpha())
                        .endVertex();
                  } else if (var8.getAxis() == Xe.a.Z) {
                     var2.A(var6.getX() + 0.5, var6.getY() + 0.2, var6.getZ() - 0.5)
                        .p(var3.getRed(), var3.getGreen(), var3.getBlue(), var3.getAlpha())
                        .endVertex();
                     var2.A(var6.getX() + 0.5, var6.getY() + 0.2, var6.getZ() + 1.5)
                        .p(var3.getRed(), var3.getGreen(), var3.getBlue(), var3.getAlpha())
                        .endVertex();
                  }

                  var2.RH();
               }
            }
         }

         db.iW.ci(1.0F);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aea();
         db.iW.adT();
         db.iW.aem();
         db.iW.dM(true);
         db.iW.adY();
         db.iW.aet();
      }
   }

   private void V(List<z.a> var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         if (db.minecraft.US() != null && var2.Zb() != null) {
            Iterator var3 = var1.iterator();

            while (var3.hasNext()) {
               z.a var4 = (z.a)var3.next();
               if (System.currentTimeMillis() >= var4.getTime() + 7000L) {
                  var3.remove();
               } else {
                  boolean var5 = false;
                  List var6 = var2.YF().getContents();

                  for (int var7 = 0; var7 < var6.size(); var7++) {
                     Vg var8 = var2.YF().cJ(var7);
                     if (!var8.isEmpty() && var4.sW().getInternalName().startsWith(ais.bhx.K(var8))) {
                        var5 = true;
                        int var9 = var7;
                        if (var7 < 9) {
                           var9 = var7 + 36;
                        }

                        Va var10 = var2.Zb();
                        int var11 = var9;
                        if (var10.ZU() <= 0) {
                           var11 = var9 + Math.abs(var10.ZU());
                        }

                        Vk var12 = var2.Zb().cK(var11);
                        if (var12 != null) {
                           this.b(var12);
                        }
                     }
                  }

                  if (!var5) {
                     var3.remove();
                  }
               }
            }
         } else {
            var1.clear();
         }
      }
   }

   private void b(Vk var1) {
      int var2 = db.minecraft.US().getGuiLeft();
      int var3 = db.minecraft.US().afT();
      db.iW.aes();
      db.iW.adZ();
      db.iW.adT();
      gI.c(var1.getX() + var2, var1.getY() + var3, 16.0F, 16.0F, 1.8F, bnM);
      db.iW.adS();
      db.iW.aea();
      db.iW.aet();
   }

   public Object aGD() {
      return bnH.getResourceLocation();
   }
}
