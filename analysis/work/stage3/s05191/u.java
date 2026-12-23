package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.UP;
import net.badlion.a.UV;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.Vt;
import net.badlion.a.WY;
import net.badlion.a.XW;
import net.badlion.a.XX;
import net.badlion.a.Xl;
import net.badlion.a.Yc;
import net.badlion.a.Yj;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.akB;
import net.badlion.a.akb;
import net.badlion.a.ake;
import net.badlion.a.aoU;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.db;
import net.badlion.a.eL;
import net.badlion.a.eS;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fk;
import net.badlion.a.fq;
import net.badlion.a.fx;
import net.badlion.clientcommon.util.cb;
import org.joml.Vector3d;

public class u extends aiP {
   private static final Pattern blT = Pattern.compile("§cI can't reach any (?<mobName>[A-Za-z]*)(?:s)");
   private static final Pattern blU = Pattern.compile("([0-9])s ([0-9]) hits");
   private static final Object blV = new Object();
   private final Cache<Integer, Object> blW = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
   private u.a blX;
   private long blY;
   private u.b blZ;
   private String bma;
   private String bmb;
   private long bmc;
   private aCN titleColor;
   private aCN bmd;
   private int bme = -1;
   private String bmf = "";
   private long bmg = -1L;
   private long bmh = -1L;
   private boolean bmi = false;
   private String bmj = "";
   @aiG
   private final ajZ.a bmk = new ajZ.a()
      .aHW()
      .a(() -> aiP.getSkyblockAddons().showDungeon3FireFreezeTimer.isTrue())
      .hq("[BOSS] The Professor: Oh? You found my Guardians' one weakness?")
      .aHW()
      .a((var1, var2) -> this.bmg = System.currentTimeMillis() + 5100L);
   @aiG
   private final ajZ.a bml = new ajZ.a().a(() -> aiP.getSkyblockAddons().betterBatphone.isTrue() && this.bmi).a(ake.STARTS_WITH, "§a✆").a((var1, var2) -> {
      for (Xl var4 : var1.qE.ajr()) {
         UV var5 = var4.ajw().ajM();
         if (var5 != null && var5.ZI() && var5.getValue() != null && var5.getValue().startsWith("/cb ") && var5.getValue().contains("-")) {
            this.bmj = var5.getValue();
            this.a(u.b.SLAYER_BOSS_FINISHED_REMINDER, System.currentTimeMillis());
            this.bmi = false;
            return;
         }
      }
   });
   @aiG
   private final ajZ.a bmm = new ajZ.a()
      .aHW()
      .b(Pattern.compile("QUIVER! You have run out of (?<type>\\w+) Arrows!"))
      .a(akb.bqF)
      .a(() -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().noArrowsLeftAlert.isTrue())
      .a((var1, var2) -> {
         db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
         this.fo(-1);
         this.gU(var2.group("type"));
         this.a(u.b.NO_ARROWS_LEFT_ALERT, System.currentTimeMillis());
      });
   @aiG
   private final ajZ.a bmn = new ajZ.a()
      .aHW()
      .b(Pattern.compile("QUIVER! You only have (?<arrows>[0-9]+) (?<type>\\w+) Arrows left!"))
      .a(akb.bqF)
      .a(() -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().noArrowsLeftAlert.isTrue())
      .a((var1, var2) -> {
         int var3 = Integer.parseInt(var2.group("arrows"));
         db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
         this.fo(var3);
         this.gU(var2.group("type"));
         this.a(u.b.NO_ARROWS_LEFT_ALERT, System.currentTimeMillis());
      });
   @aiG
   private ajZ.a bmo = new ajZ.a()
      .aHW()
      .hq("Mining Speed Boost is now available!")
      .a(() -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().showMiningBoostAlert.isTrue())
      .a((var1, var2) -> {
         db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
         this.a(u.b.MINING_SPEED_BOOST, System.currentTimeMillis());
      });
   @aiG
   private final ajZ.a bmp = new ajZ.a()
      .aHW()
      .hq("New day! Your Sky Mall buff changed!")
      .a(() -> aiP.getSkyblockAddons().skyMallBuffWarning.isTrue())
      .a(() -> asw.getCurrentLocation() != null)
      .a(() -> asw.getCurrentLocation().isDwarvenMines() || asw.getCurrentLocation() == asw.GLACITE_MINESHAFT)
      .a((var1, var2) -> {
         this.bmc = System.currentTimeMillis();
         this.blZ = u.b.NEW_SKYBLOCK_DAY;
         db.minecraft.UP().b("random.pop", 1.0F, 1.0F);
      });

   public u() {
      this.blX = null;
      this.blY = -1L;
      this.blZ = null;
      this.bma = null;
      this.bmc = -1L;
      this.bmb = null;
   }

   @aiG
   private void a(fk var1) {
      if (var1.kR() == Yj.PICKUP && var1.kS() != null) {
         Vg var2 = var1.kS().abt().cJ(var1.kS().abs());
         if (db.minecraft.US() != null && db.minecraft.US().afN()) {
            UZ var3 = (UZ)db.minecraft.UP().Zb();
            if (var3.ZQ() != null
               && var3.ZQ().startsWith("Abiphone ")
               && !var2.isEmpty()
               && var2.aaG()
               && WY.getTextWithoutFormattingCodes(var2.getDisplayName()).trim().equals("Maddox the Slayer")) {
               this.bmi = true;
            }
         }
      }
   }

   @aiG
   private void a(eS var1) {
      if (var1.kI() == 1) {
         Vg var2 = db.minecraft.UP().YD();
         if (!var2.isEmpty() && var2.getDisplayName().equals("§aMaddox Batphone") && !this.bmi) {
            this.bmi = true;
         }
      }
   }

   @aiG
   private void a(net.badlion.a.fa var1) {
      if (db.minecraft.UT().aft() != null && var1.kM() == 0 && !this.bmj.isEmpty() && db.minecraft.UP() != null) {
         db.minecraft.UP().dP(this.bmj);
         this.bmj = "";
      }
   }

   @aiG
   private void e(fT var1) {
      ais var2 = aiP.getSkyblockAddons();
      if (this.bmg != -1L) {
         if (this.bmg < System.currentTimeMillis()) {
            this.bmg = -1L;
            this.a(u.b.FIRE_FREEZE_ALERT, System.currentTimeMillis());
            this.gV(WY.GREEN + "NOW!");
         } else {
            this.a(u.b.FIRE_FREEZE_ALERT, System.currentTimeMillis());
            Object var3 = String.format(Locale.ROOT, "%.2f", (this.bmg - System.currentTimeMillis()) / 1000.0);
            this.gV(WY.RED + var3 + "s");
         }
      }

      if (var2.showDungeon4BearSpawnTimer.isTrue() && db.minecraft.kA() != null && asw.isInDungeon() && ais.bhD.aJe() != null && ais.bhD.aJe() == akB.FLOOR_IV) {
         XW var5 = db.minecraft.kA().k(ais.aDt()).alW();
         if (this.bmh == -1L) {
            if (var5.akS()) {
               this.bmh = System.currentTimeMillis() + 3500L;
            }
         } else if (var5.akV()) {
            this.bmh = -1L;
         }

         if (this.bmh > 0L) {
            if (this.bmh < System.currentTimeMillis()) {
               this.a(u.b.SPIRIT_BEAR_SPAWN, System.currentTimeMillis());
               this.gV(WY.GREEN + "NOW!");
               if (System.currentTimeMillis() - this.bmh > 1000L) {
                  this.a(u.b.SPIRIT_BEAR_SPAWN, 0L);
                  this.bmh = 0L;
               }
            } else {
               this.a(u.b.SPIRIT_BEAR_SPAWN, System.currentTimeMillis());
               Object var4 = String.format(Locale.ROOT, "%.2f", (this.bmh - System.currentTimeMillis()) / 1000.0);
               this.gV(WY.RED + var4 + "s");
            }
         }
      }
   }

   @aiK(
      aDT = 5
   )
   private void aFy() {
      long var1 = System.currentTimeMillis();
      int var3 = aiP.getSkyblockAddons().warningCooldown.intValue() * 1000;
      long var4 = var1 - this.blY;
      if (this.blX != null) {
         if (var4 <= var3) {
            return;
         }

         this.blX = null;
      }

      if (var4 >= var3 + 5000) {
         if (aiP.getSkyblockAddons().alertInventoryFull.isTrue() && db.minecraft.US() == null && ais.aCv() && ais.bhb.aFR()) {
            db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
            this.blX = u.a.FULL_INVENTORY_WARNING;
            this.blY = var1;
         }
      }
   }

   @aiG
   private void c(fq var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 != null) {
         ais var3 = aiP.getSkyblockAddons();
         long var4 = System.currentTimeMillis();
         int var6 = var3.warningCooldown.intValue() * 1000;
         long var7 = var4 - this.bmc;
         if (this.blZ != null && var7 > var6) {
            this.blZ = null;
            this.bmb = null;
         }

         boolean var9 = var3.alertFullMinions.isTrue();
         boolean var10 = var3.alertStoppedMinions.isTrue();
         boolean var11 = var3.alertVoidgloomBeacon.isTrue();

         for (UI var13 : var2.getEntities()) {
            if (var13.Wz() && !var13.lb() && var3.hidePlayersNearNPCs.isTrue() && var13.WZ() < 5) {
               float var14 = var13.Xs();
               if (asy.baS().containsKey(var13.WI())) {
                  if (var14 != 20.0F) {
                     asy.baS().remove(var13.WI());
                  }
               } else if (asy.Z(var13)) {
                  asy.baS().put(var13.WI(), new Vector3d(var13.lO(), var13.lP(), var13.lQ()));
               }
            }

            if (this.blZ == null || this.blZ == u.b.FIRE_PILLAR_ALERT || var7 >= var6) {
               if (var13.WL()) {
                  ais.bhr.G(var13);
                  if (var13.WM()) {
                     String var22 = var13.WN();
                     if (var7 >= var6 + 5000 && asw.getCurrentLocation() == asw.ISLAND) {
                        if (var9 && var22.equals("§cMy storage is full! :(")) {
                           this.bmc = var4;
                           db.minecraft.UP().b("random.pop", 1.0F, 1.0F);
                           this.blZ = u.b.MINION_FULL_WARNING;
                        } else if (var10) {
                           Matcher var15 = blT.matcher(var22);
                           if (var15.matches()) {
                              this.bmc = var4;
                              db.minecraft.UP().b("random.pop", 1.0F, 1.0F);
                              this.blZ = u.b.MINION_STOP_WARNING;
                              this.bma = var15.group("mobName");
                           }
                        }
                     }
                  }
               }

               if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd() && var13 instanceof UO && var13.Xk()) {
                  double var23 = var13.f(db.minecraft.UP());
                  if (var23 < 225.0 && (var23 < 90.0 || this.blW.getIfPresent(var13.Wy()) != null)) {
                     XX var16 = ((UO)var13).Yl();
                     if (var16 != null && var16.alW().aax()) {
                        if (var11) {
                           this.bmc = var4;
                           db.minecraft.UP().b("random.pop", 1.0F, 1.0F);
                           this.blZ = u.b.VOIDGLOOM_BEACON;
                        }

                        if (var3.voidgloomBeaconHighlight.isTrue() || var3.voidgloomBeaconRedScreen.isTrue()) {
                           ais.bhF.b(var13, var13.lO(), var13.lP(), var13.lQ());
                        }
                     }
                  }
               }

               if (ais.bhF.aGJ() == aoU.INFERNO_DEMONLORD && asw.getCurrentLocation() != null && asw.getCurrentLocation().isInNether() && var13.WL()) {
                  double var24 = var13.f(db.minecraft.UP());
                  if (var24 < 400.0 && var13.WM()) {
                     String var25 = WY.getTextWithoutFormattingCodes(var13.WN());
                     if (var25 != null) {
                        if (!var25.contains("Inferno Demonlord") && !var25.contains("☠ ⓆⓊⒶⓏⒾⒾ") && !var25.contains("☠ ⓉⓎⓅⒽⓄⒺⓊⓈ")) {
                           Matcher var26 = blU.matcher(var25);
                           if (var26.matches()) {
                              try {
                                 ais.bhF.a(var3, var13, Integer.parseInt(var26.group(1)), Integer.parseInt(var26.group(2)));
                              } catch (NumberFormatException var21) {
                              }
                           }
                        } else {
                           List var17 = var13.kA()
                              .e(var13.lO() - 1.0, var13.lP() - 1.0, var13.lQ() - 1.0, var13.lO() + 1.0, var13.lP() + 1.0, var13.lQ() + 1.0);
                           UI var18 = null;
                           Iterator var19 = var17.iterator();

                           while (true) {
                              if (var19.hasNext()) {
                                 UI var20 = (UI)var19.next();
                                 if (!var20.WQ() && !var20.WR() && !var20.WT()) {
                                    continue;
                                 }

                                 if (var18 == null) {
                                    var18 = var20;
                                    continue;
                                 }

                                 var18 = null;
                              }

                              if (var18 != null) {
                                 ais.bhF.w(var18);
                              }
                              break;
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
   private void a(eL var1) {
      Yc var2 = db.minecraft.kA();
      UP var3 = db.minecraft.UP();
      if (aiP.getSkyblockAddons().enableTitaniumAlert.isTrue()
         && var2 != null
         && var3 != null
         && asw.getCurrentLocation() != asw.MINES_OF_DIVAN
         && !var1.ky().amm()
         && var1.kz().amm()
         && var3.b(var1.kx()) < 100.0
         && (
            !var2.k(var1.kx().M(1, 0, 0)).amn()
               || !var2.k(var1.kx().M(-1, 0, 0)).amn()
               || !var2.k(var1.kx().M(0, 1, 0)).amn()
               || !var2.k(var1.kx().M(0, -1, 0)).amn()
               || !var2.k(var1.kx().M(0, 0, 1)).amn()
               || !var2.k(var1.kx().M(0, 0, -1)).amn()
         )) {
         this.a(u.a.TITANIUM_SPAWNED, System.currentTimeMillis());
      }
   }

   @aiG
   private void b(fx var1) {
      this.blW.put(var1.lu().Wy(), blV);
   }

   @aiG
   private void b(fC var1) {
      u.a var2 = this.blX;
      if (var2 != null) {
         int var3 = cb.bCU();
         int var4 = cb.bCW();
         String var5 = null;
         switch (var2) {
            case FULL_INVENTORY_WARNING:
               var5 = LC.b("Full Inventory!");
               break;
            case MAGMA_BOSS_WARNING:
               var5 = LC.b("Magma Cube Boss!");
               break;
            case SUMMONING_EYE_ALERT:
               var5 = LC.b("Summoning Eye!");
               break;
            case SPECIAL_ZEALOT_ALERT:
               var5 = LC.b("Special Zealot!");
               break;
            case LEGENDARY_SEA_CREATURE_WARNING:
               var5 = LC.b("Legendary Sea Creature Warning");
               break;
            case BOSS_APPROACH_ALERT:
               var5 = LC.b("You are close to spawning a boss!");
               break;
            case GREEN_JERRY_SPAWN:
               var5 = LC.b("Green Jerry spawning!");
               break;
            case BLUE_JERRY_SPAWN:
               var5 = LC.b("Blue Jerry spawning!");
               break;
            case PURPLE_JERRY_SPAWN:
               var5 = LC.b("Purple Jerry spawning!");
               break;
            case GOLDEN_JERRY_SPAWN:
               var5 = LC.b("Golden Jerry spawning!");
               break;
            case DUNGEON_270_REACHED:
               var5 = LC.b("270 Score Reached!");
               break;
            case INQUISITOR_SPAWN:
               var5 = LC.b("Minios Inquisitor Spawned!");
               break;
            case WORM_SPAWNING:
               var5 = LC.b("Worm Spawning...");
               break;
            case WORM_SPAWNED:
               var5 = LC.b("Worm Spawned!");
               break;
            case SCATHA_SPAWNED:
               var5 = LC.b("Scatha Spawned!");
               break;
            case DIMENSIONAL_SLASH:
               var5 = LC.b("Dimensional Slash!");
               break;
            case TITANIUM_SPAWNED:
               var5 = LC.b("Titanium Spawned!");
               break;
            case WATCHER_FINISHED:
               var5 = LC.b("Watcher Finished Spawning!");
               break;
            case STEAK_STAKE:
               var5 = LC.b("Steak Stake!");
               break;
            case DUNGEON_300_REACHED:
               var5 = LC.b("300 Score Reached!");
               break;
            case THUNDER_BOTTLE_FULL:
               var5 = LC.b("Thunder Bottle Full");
               break;
            case TOTEM_OF_CORRUPTION_EXPIRING:
               var5 = LC.b("Totem Of Corruption Expires Soon!");
         }

         db.iW.aes();
         db.iW.s(var3 / 2, var4 / 2, 0.0F);
         Vt var6 = db.minecraft.UO();
         int var7 = var6.cq(var5);
         float var8 = 4.0F;
         if (var7 * var8 > var3 * 0.9F) {
            var8 = var3 * 0.9F / var7;
         }

         db.iW.r(var8, var8, var8);
         int var9 = aiP.getSkyblockAddons().alertsColor.brc();
         if (this.titleColor != null) {
            var9 = this.titleColor.brc();
         }

         var6.c(var5, -var6.cq(var5) / 2, -20.0F, var9, true);
         db.iW.aet();
      }

      u.b var10 = this.blZ;
      String var11 = this.bma;
      if (var10 != null) {
         int var12 = cb.bCU();
         int var13 = cb.bCW();
         db.iW.aes();
         db.iW.s(var12 / 2, var13 / 2, 0.0F);
         db.iW.r(2.0F, 2.0F, 2.0F);
         String var14 = null;
         switch (var10) {
            case MINION_STOP_WARNING:
               var14 = LC.b("A {0} minion cannot reach and has stopped spawning!", var11);
               break;
            case MINION_FULL_WARNING:
               var14 = LC.b("A minion on your island is full!");
               break;
            case NO_ARROWS_LEFT_ALERT:
               if (this.bme == -1) {
                  var14 = LC.b("No {0} Arrows Left!", this.bmf);
               } else {
                  var14 = LC.b("Only {0} {1} arrows left!", this.bme, this.bmf);
               }
               break;
            case SLAYER_BOSS_FINISHED_REMINDER:
               var14 = LC.b("Click on screen to open Batphone", this.bme);
               break;
            case VOIDGLOOM_BEACON:
               var14 = LC.b("The boss is holding a beacon!");
               break;
            case VOIDGLOOM_BEACON_BEHIND:
               var14 = LC.b("The beacon is behind you!");
               break;
            case VOIDGLOOM_SKULL:
               var14 = LC.b("The boss threw a skull!");
               break;
            case NEW_SKYBLOCK_DAY:
               var14 = LC.b("SkyMall buff has changed!");
               break;
            case FIRE_PILLAR_ALERT:
               var14 = LC.b("A fire pillar has spawned!");
               break;
            case FIRE_PIT_ALERT:
               var14 = LC.b("A fire pit has spawned!");
               break;
            case HYPERION_BROKEN_ALERT:
               var14 = LC.b("Necron's blade broken!");
               break;
            case DROPSHIP_ALERT:
               var14 = LC.b("A dropship is exploding!");
               break;
            case FIRE_FREEZE_ALERT:
               var14 = LC.b("Use fire freeze staff in:");
               break;
            case SPIRIT_BEAR_SPAWN:
               var14 = LC.b("Spirit Bear Spawning In:");
               break;
            case ITEM_FATIGUE:
               var14 = LC.b("Block Removing Item Fatigued!");
               break;
            case ITEM_NO_FATIGUE:
               var14 = LC.b("Block Removing Item No Longer Fatigued!");
               break;
            case POTION_RUNNING_OUT_SOON:
               var14 = LC.b("Potion about to run out!");
               break;
            case POTION_RAN_OUT:
               var14 = LC.b("Potion ran out!");
               break;
            case MINIBOSS_SPAWN:
               var14 = LC.b("Miniboss Spawned!");
               break;
            case DRAGON_SPAWNING:
               var14 = LC.b("Dragon Spawning!");
               break;
            case DRAGON_NEAR:
               var14 = LC.b("Dragon Near!");
               break;
            case TWINCLAWS:
               var14 = LC.b("Twinclaws!");
               break;
            case DIVANS_ALL_TOOLS:
               var14 = LC.b("All tools in inventory!");
               break;
            case MINING_SPEED_BOOST:
               var14 = LC.b("Mining Speed Boost is now available!");
         }

         int var15 = aiP.getSkyblockAddons().minionWarningsColor.brc();
         if (this.bmd != null) {
            var15 = this.bmd.brc();
         }

         Vt var16 = db.minecraft.UO();
         var16.c(var14, -var16.cq(var14) / 2, -23.0F, var15, true);
         db.iW.aet();
         db.iW.aes();
         db.iW.s(var12 / 2, var13 / 2, 0.0F);
         db.iW.r(1.5F, 1.5F, 1.5F);
         if (this.bmb != null) {
            var16.c(this.bmb, -var16.cq(this.bmb) / 2, -15.0F, var15, true);
         }

         db.iW.aet();
      }
   }

   u.a aFz() {
      return this.blX;
   }

   u.b aFA() {
      return this.blZ;
   }

   public void a(u.a var1, long var2) {
      this.E(null);
      this.blX = var1;
      this.blY = var2;
   }

   public void a(u.b var1, long var2) {
      this.F(null);
      this.blZ = var1;
      this.bmc = var2;
      this.gV(null);
   }

   long aFB() {
      return this.blY;
   }

   private void fo(int var1) {
      this.bme = var1;
   }

   private void gU(String var1) {
      this.bmf = var1;
   }

   public void gV(String var1) {
      this.bmb = var1;
   }

   public void E(aCN var1) {
      this.titleColor = var1;
   }

   public void F(aCN var1) {
      this.bmd = var1;
   }

   public static enum a {
      FULL_INVENTORY_WARNING,
      MAGMA_BOSS_WARNING,
      SUMMONING_EYE_ALERT,
      SPECIAL_ZEALOT_ALERT,
      LEGENDARY_SEA_CREATURE_WARNING,
      BOSS_APPROACH_ALERT,
      GREEN_JERRY_SPAWN,
      BLUE_JERRY_SPAWN,
      PURPLE_JERRY_SPAWN,
      GOLDEN_JERRY_SPAWN,
      DUNGEON_270_REACHED,
      INQUISITOR_SPAWN,
      WORM_SPAWNING,
      WORM_SPAWNED,
      SCATHA_SPAWNED,
      DIMENSIONAL_SLASH,
      TITANIUM_SPAWNED,
      TOTEM_OF_CORRUPTION_EXPIRING,
      WATCHER_FINISHED,
      STEAK_STAKE,
      THUNDER_BOTTLE_FULL,
      DUNGEON_300_REACHED;
   }

   public static enum b {
      MINION_FULL_WARNING,
      MINION_STOP_WARNING,
      NO_ARROWS_LEFT_ALERT,
      SLAYER_BOSS_FINISHED_REMINDER,
      VOIDGLOOM_BEACON,
      VOIDGLOOM_SKULL,
      NEW_SKYBLOCK_DAY,
      VOIDGLOOM_BEACON_BEHIND,
      FIRE_PILLAR_ALERT,
      FIRE_PIT_ALERT,
      HYPERION_BROKEN_ALERT,
      DROPSHIP_ALERT,
      FIRE_FREEZE_ALERT,
      SPIRIT_BEAR_SPAWN,
      ITEM_NO_FATIGUE,
      ITEM_FATIGUE,
      POTION_RUNNING_OUT_SOON,
      POTION_RAN_OUT,
      MINIBOSS_SPAWN,
      DRAGON_SPAWNING,
      DRAGON_NEAR,
      TWINCLAWS,
      DIVANS_ALL_TOOLS,
      MINING_SPEED_BOOST;
   }
}
