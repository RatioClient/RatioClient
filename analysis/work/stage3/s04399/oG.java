package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Joiner;
import com.google.common.collect.HashBiMap;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.DwarvenMinesScoreboard;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.text.WordUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class oG extends yM {
   private static final Logger LOGGER = LogManager.getLogger(oG.class);
   private static final Map<String, Object> Ih = new oH();
   private static final String[] Ii = new String[]{
      LC.cW("January"),
      LC.cW("February"),
      LC.cW("March"),
      LC.cW("April"),
      LC.cW("May"),
      LC.cW("June"),
      LC.cW("July"),
      LC.cW("August"),
      LC.cW("September"),
      LC.cW("October"),
      LC.cW("November"),
      LC.cW("December")
   };
   private static final String Ij = "blc/skyblock/museum-categories.json";
   private static final ajG Ik = tR();
   private static final aRe Il = new aRe();
   private static final Cache<UUID, aiA> Im = Caffeine.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
   private final Cache<UUID, Boolean> In = Caffeine.newBuilder().expireAfterWrite(10L, TimeUnit.MINUTES).build();
   private final zu<?> Io;
   private final zu<?> Ip;
   private final zu<?> AP;
   private Dz<String> Iq;
   private final zu<?> Ir;
   private oG.c Is = oG.c.LOADING;
   private String It = "";
   private oG.b Iu = oG.b.WEAPONS;
   private int Iv = 0;
   private List<aIR> profiles;
   private aIR Iw;
   private aIZ.a bingoStats;
   private String Ix;
   private UUID Iy;
   private String Iz;
   private long IA = -1L;
   private List<Pair<String, Im>> IB;
   private List<Pair<String, Im>> IC;
   private String ID = null;
   private long IE = -1L;
   private EJ IF;
   private EJ IG;
   private EJ IH;
   private EJ IJ;
   private EJ IK;
   private EJ IL;
   private aIR.l IM;
   private List<aIR.l> IN;
   private zu<?> IO;
   private zu<?> IP;
   private zu<?> IQ;
   private zu<?> IR;

   public oG() {
      this(db.minecraft.lT().getPlayerUUID(), db.minecraft.lT().getUsername());
   }

   public oG(UUID var1, String var2) {
      this.aO(false);
      if (db.minecraft.kA() == null) {
         this.aN(true);
         this.g(yQ.Aj());
      } else {
         this.aM(true);
      }

      this.Io = new zt()
         .bT("sba-profile-viewer-main-container")
         .d(
            new zu[]{
               this.Ip = new zt()
                  .bT("sba-profile-viewer-header")
                  .d(
                     new zu[]{
                        new Io(Vl.PAPER, "-header")
                           .bT("sba-profile-viewer-item-button-left")
                           .f(() -> this.a(oG.c.PLAYER_STATS, false))
                           .d(new zu[]{new II(LC.b("Player Stats & Skills")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.PLAYER_STATS),
                        new Io(Vl.ENCHANTED_BOOK, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.LEVEL_STATS, false))
                           .d(new zu[]{new II(LC.b("Skyblock Level Stats")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.LEVEL_STATS),
                        new Io(Vl.IRON_SWORD, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.SLAYER_STATS, false))
                           .d(new zu[]{new II(LC.b("Slayer Stats")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.SLAYER_STATS),
                        new Io(Vl.GLOWSTONE_DUST, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.HOTM_STATS, false))
                           .d(new zu[]{new II(LC.b("HOTM Stats")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.HOTM_STATS),
                        new Io(db.getInstance().fr().is1_14AndUp() ? UX.DEAD_BUSH : UX.DEADBUSH, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.DUNGEON_STATS, false))
                           .d(new zu[]{new II(LC.b("Catacombs Stats")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.DUNGEON_STATS),
                        new Io(Vl.BOOK, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.OVERALL_STATS, false))
                           .d(new zu[]{new II(LC.b("Overall Stats")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.OVERALL_STATS),
                        new Io(UX.ENDER_CHEST, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.INVENTORY_VIEW, false))
                           .d(new zu[]{new II(LC.b("Inventory View")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.INVENTORY_VIEW),
                        new Io(Vl.PAINTING, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.COLLECTION_INFO, false))
                           .d(new zu[]{new II(LC.b("Collections & Minions")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.COLLECTION_INFO),
                        new Io(Vl.BONE, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.PETS, false))
                           .d(new zu[]{new II(LC.b("Pets")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.PETS),
                        new Io(Vl.GOLDEN_APPLE, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.BINGO, false))
                           .d(new zu[]{new II(LC.b("Bingo")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.BINGO),
                        new Io(Vl.ARMOR_STAND, "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.MUSEUM, false))
                           .d(new zu[]{new II(LC.b("Museum")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.MUSEUM),
                        new Io(asp.i("", UUID.randomUUID().toString(), "c3687e25c632bce8aa61e0d64c24e694c3eea629ea944f4cf30dcfb4fbce071"), "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.CRIMSON_ISLE, false))
                           .d(new zu[]{new II(LC.b("Crimson Isle")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.CRIMSON_ISLE),
                        new Io(asp.i("", "c7c2dffa-ec33-40eb-8f93-784ed14462d1", "961a918c0c49ba8d053e522cb91abc74689367b4d8aa06bfc1ba9154730985ff"), "-header")
                           .bT("sba-profile-viewer-item-button-middle")
                           .f(() -> this.a(oG.c.THAUMATURGY, false))
                           .d(new zu[]{new II(LC.b("Thaumaturgy")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.THAUMATURGY),
                        new Io(Vl.LEATHER, "-header")
                           .bT("sba-profile-viewer-item-button-right")
                           .f(() -> this.a(oG.c.BESTIARY, false))
                           .d(new zu[]{new II(LC.b("Bestiary")).a(IJ.a.DOWN)})
                           .r(() -> this.Is == oG.c.BESTIARY),
                        this.Ir = new Io(UX.REDSTONE_TORCH, "-header")
                           .bT("sba-profile-viewer-item-button-notice")
                           .bj(true)
                           .d(new zu[]{new II("", "sba-profile-viewer").a(IJ.a.UP)}),
                        new AB("sba-profile-viewer").f(this::close)
                     }
                  ),
               this.AP = ((Ab)new Ab().bT("sba-profile-viewer-container")).l(oG.c.LOADING.elementProvider.getElements(this))
            }
         );
      this.p(this.Io);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.Iy = var1;
      this.a(var1, this.Ix = var2, this.Io);
   }

   private void a(UUID var1, String var2, zu<?> var3) {
      db.jp.l(() -> {
         LOGGER.debug("Checking Skyblock profile for player: " + var1);
         aIY var4 = new aIY();
         var4.uuid = var1;
         String var5 = db.iR.toJson(var4);
         LOGGER.debug("Checking Skyblock profile request : '" + var5 + "'");
         String var6 = db.getInstance().getWrapper().getHypixelData(var5);
         LOGGER.debug("Checking Skyblock profile response : '" + var6 + "'");
         aIZ var7 = (aIZ)db.iR.fromJson(var6, aIZ.class);
         List var8;
         if (var7.success) {
            var8 = var7.data.profiles;
         } else {
            var8 = Collections.emptyList();
            LOGGER.warn("Failed to fetch Skyblock profile info: " + var6);
         }

         db.minecraft.q(() -> {
            this.profiles = var8;
            this.bingoStats = var7.data.bingoStats;
            if (var8.isEmpty()) {
               this.a(oG.c.NO_DATA, true);
            } else {
               this.Iw = (aIR)var8.get(0);
               String[] var6x = new String[var8.size()];
               int var7x = 0;

               for (int var8x = var8.size(); var7x < var8x; var7x++) {
                  aIR var9 = (aIR)var8.get(var7x);
                  var9.uuid = var1;
                  var6x[var7x] = var9.name;
               }

               if (this.Iq == null) {
                  zt var10;
                  var3.d(var10 = new zt().bT("sba-profile-viewer-profile-wrapper").d(new zu[]{this.Iq = new Dz<>(this.Iw.name, var6x, var1xxx -> {
                     if (this.Iw != null) {
                        if (!var1xxx.equals(this.Iw.name)) {
                           for (aIR var3xxx : this.profiles) {
                              if (var1xxx.equals(var3xxx.name)) {
                                 this.Iw = var3xxx;
                                 this.tP();
                                 this.a(this.Is, true);
                                 return;
                              }
                           }
                        }
                     }
                  }).bT("sba-profile-viewer-profile-dropdown"), new EI(var2, var1xxx -> {
                     this.Iz = var1xxx;
                     this.IA = System.currentTimeMillis();
                  }).bT("sba-profile-viewer-profile-input")}));
                  var10.k(this);
               } else {
                  this.Iq.b(var6x);
                  this.Iq.i(this.Iw.name);
               }

               this.tP();
               this.a(oG.c.PLAYER_STATS, true);
            }
         });
      });
   }

   private List<? extends zu<?>> tz() {
      return Collections.singletonList(new Ah(LC.b("Loading...")).bT("sba-profile-viewer-loading-text"));
   }

   private List<? extends zu<?>> tA() {
      return Collections.singletonList(new Ah(LC.b("No Data found.")).bT("sba-profile-viewer-loading-text"));
   }

   private List<? extends zu<?>> tB() {
      Vg[] var1 = Vm.cT(4);
      if (this.Iw.inventoryStats.armor != null && this.Iw.inventoryStats.armor.bzC() != null && this.Iw.inventoryStats.armor.bzC().ej("i")) {
         VO var2 = this.Iw.inventoryStats.armor.bzC().n("i", 10);
         int var3 = 0;

         for (int var4 = var2.adA(); var3 < var4 && var3 <= 3; var3++) {
            VN var5 = var2.cY(var3);
            var1[3 - var3] = a(var5);
         }
      }

      boolean var19 = this.Iw.generalStats.online;
      long var20 = System.currentTimeMillis();
      long var6 = this.Iw.generalStats.lastLogin;
      long var8 = this.Iw.generalStats.lastLogout;
      boolean var10 = var19 && var6 != 0L || !var19 && var8 != 0L;
      Object var18;
      if (var19) {
         if (this.Iw.generalStats.location != null) {
            var18 = WY.GREEN + this.Iw.generalStats.location;
         } else {
            var18 = WY.GREEN + LC.b("On Hypixel");
         }

         long var11 = var20 - var6;
         if (var20 > var11) {
            var18 = var18 + WY.GRAY + LC.b("{0}Online For {1}", "\n", net.badlion.clientcommon.util.ct.aO(var11));
         }
      } else {
         var18 = WY.RED + LC.b("Offline");
         long var21 = var20 - var8;
         if (var20 > var21) {
            var18 = var18 + WY.GRAY + LC.b("{0}Offline For {1}", "\n", net.badlion.clientcommon.util.ct.aO(var21));
         }
      }

      double var22 = 0.0;
      double var13 = 0.0;
      double var15 = 0.0;
      if (this.Iw.profileId != null) {
         Optional var17 = this.a(UUID.fromString(this.Iw.profileId), this.Iy);
         if (var17.isPresent()) {
            var22 = ((aiA.b)var17.get()).skyhelperMuseumNw;
            var13 = ((aiA.b)var17.get()).averageMuseumNw;
            var15 = ((aiA.b)var17.get()).binMuseumNw;
         }
      }

      return Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-25"))
            .d(
               new zu[]{
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           ((Ah)new Ah(
                                    WY.GREEN
                                       + LC.b("Net Worth:")
                                       + " "
                                       + WY.GOLD
                                       + net.badlion.clientcommon.util.bv.ax(this.Iw.generalStats.skyhelperSkyhelperNetworth + var22)
                                 )
                                 .bT("sba-profile-viewer-subtitle"))
                              .d(
                                 new zu[]{
                                    new II(
                                       LC.b(
                                             "Using Skyhelper Prices: {0}",
                                             net.badlion.clientcommon.util.bv.ax(this.Iw.generalStats.skyhelperSkyhelperNetworth + var22)
                                          )
                                          + "\n"
                                          + LC.b(
                                             "Using Average Prices: {0}",
                                             net.badlion.clientcommon.util.bv.ax(this.Iw.generalStats.skyhelperAverageNetworth + var13)
                                          )
                                          + "\n"
                                          + LC.b(
                                             "Using Lowest Bin: {0}",
                                             net.badlion.clientcommon.util.bv.ax(this.Iw.generalStats.skyhelperLowestBinNetworth + var15)
                                          ),
                                       "sba-profile-viewer"
                                    )
                                 }
                              )
                        }
                     ),
                  ((Ae)new Ae(gP.xR).bT("sba-profile-viewer-pet-3d-wrapper"))
                     .d(new zu[]{new In(var1, this.Iw.uuid, this.Iw.name).bT("sba-profile-viewer-pet-3d-item")}),
                  new zt()
                     .bT("sba-profile-viewer-online-status-text-wrapper")
                     .d(
                        new zu[]{
                           ((Ah)new Ah((String)var18).bT("sba-profile-viewer-subtitle"))
                              .d(
                                 new zu[]{
                                    var10
                                       ? new II(
                                          var19
                                             ? LC.b("Last Login: {0}", net.badlion.clientcommon.util.ct.aP(var6))
                                             : LC.b("Last Logout: {0}", net.badlion.clientcommon.util.ct.aP(var8)),
                                          "sba-profile-viewer"
                                       )
                                       : null
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-25")).l(pf.b(this.Iw, false)),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-50")).l(pf.a(this.Iw, false))
      );
   }

   private List<? extends zu<?>> tC() {
      double var1 = Math.max(0.0, this.Iw.playerSkills.catacombs.requiredExperience - this.Iw.playerSkills.catacombs.currentExperience);
      zt var6 = new zt().bT("sba-profile-viewer-text-wrapper");
      zt var7 = new zt().bT("sba-profile-viewer-text-wrapper");
      zt var8 = new zt().bT("sba-profile-viewer-text-wrapper");
      Ah var3;
      Ah var4;
      II var5;
      List var9 = Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33-wrapper-between"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-container-vert-33"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.RED + LC.b("Catacombs")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString(this.Iw.playerSkills.catacombs.level)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(new zu[]{new Ig(this.Iw.playerSkills.catacombs).bT("sba-profile-viewer-exp-bar")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    var3 = (Ah)new Ah(WY.YELLOW + LC.b("Until Cata {0}", Math.min(this.Iw.playerSkills.catacombs.level + 1, 50)))
                                       .bT("sba-profile-viewer-text"),
                                    var4 = (Ah)new Ah(net.badlion.clientcommon.util.bv.ax(var1)).bT("sba-profile-viewer-text-right"),
                                    var5 = new II("", "sba-profile-viewer")
                                 }
                              ),
                           new zt().bT("sba-profile-viewer-text-wrapper-big-cata").d(new zu[]{this.IF = new EJ(null, "sba-player-viewer-calculator", var4x -> {
                              List var5x = this.Iw.dungeonStats.catacombsExperienceTable;

                              int var6x;
                              try {
                                 var6x = this.IF.getValue();
                              } catch (NumberFormatException var12) {
                                 return;
                              }

                              int var7x = this.Iw.playerSkills.catacombs.level;
                              if (var6x >= 0 && !var5x.isEmpty() && var5x.size() > var7x) {
                                 if (var6x >= var5x.size()) {
                                    var6x = var5x.size() - 1;
                                    this.IF.cl(Integer.toString(var6x));
                                 }

                                 int var8x = (Integer)var5x.get(var6x);
                                 int var9x = (Integer)var5x.get(var7x);
                                 double var10 = Math.max(0.0, var8x - var9x - this.Iw.playerSkills.catacombs.currentExperience);
                                 var3.ca(WY.YELLOW + LC.b("Until Cata {0}", var6x));
                                 var4.ca(net.badlion.clientcommon.util.bv.ax(var10));
                                 this.a(var5, var10);
                                 this.AP.Bl();
                              }
                           }).cl(Integer.toString(Math.min(this.Iw.playerSkills.catacombs.level + 1, 50))).bT("sba-profile-viewer-calculator-input")})
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-container-vert-33"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Total Runs")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.dungeonStats.totalRuns)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Total Runs (F5-7)")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.dungeonStats.totalHighRuns)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Secrets (Total)")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.dungeonStats.totalSecrets)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Secrets (/Run)")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.af(this.Iw.dungeonStats.secretsPerRun)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Mob Kills (Total)")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.dungeonStats.totalMobKills)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-container-vert-33"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-navigator-wrapper")
                              .d(
                                 new zu[]{
                                    new Ik(
                                          Arrays.asList(
                                             Arrays.asList(
                                                ((AO)new AO("1").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 1, true)),
                                                ((AO)new AO("2").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 2, true)),
                                                ((AO)new AO("3").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 3, true)),
                                                ((AO)new AO("4").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 4, true)),
                                                ((AO)new AO("5").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 5, true)),
                                                ((AO)new AO("6").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 6, true)),
                                                ((AO)new AO("7").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 7, true))
                                             ),
                                             Arrays.asList(
                                                ((AO)new AO(WY.RED + "1").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 8, true)),
                                                ((AO)new AO(WY.RED + "2").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 9, true)),
                                                ((AO)new AO(WY.RED + "3").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 10, true)),
                                                ((AO)new AO(WY.RED + "4").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 11, true)),
                                                ((AO)new AO(WY.RED + "5").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 12, true)),
                                                ((AO)new AO(WY.RED + "6").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 13, true)),
                                                ((AO)new AO(WY.RED + "7").bT("sba-profile-viewer-dungeon-button")).f(() -> this.a(var6, var7, var8, 14, true))
                                             )
                                          ),
                                          var4x -> {
                                             byte var5x;
                                             switch (var4x) {
                                                case 0:
                                                   var5x = 1;
                                                   break;
                                                case 1:
                                                   var5x = 8;
                                                   break;
                                                default:
                                                   return;
                                             }

                                             this.a(var6, var7, var8, var5x, true);
                                          }
                                       )
                                       .bT("sba-profile-viewer-page-navigator")
                                 }
                              ),
                           var6,
                           var7,
                           var8
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33"))
            .d(
               new zu[]{
                  new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Boss Collections")).bT("sba-profile-viewer-title")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Bonzo (F1)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.bonzoKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Scarf (F2)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.scarfKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Professor (F3)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.professorKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Thorn (F4)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.thornKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Livid (F5)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.lividKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Sadan (F6)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.sadanKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Necron (F7)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.necronKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Bonzo (M1)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.bonzoMKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Scarf (M2)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.scarfMKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Professor (M3)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.professorMKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Thorn (M4)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.thornMKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Livid (M5)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.lividMKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Sadan (M6)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.sadanMKills)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Necron (M7)")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.necronMKills)).bT("sba-profile-viewer-text-right")
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33"))
            .d(
               new zu[]{
                  new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Class Levels")).bT("sba-profile-viewer-title")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah((this.Iw.dungeonStats.healer.selected ? WY.GREEN : WY.WHITE) + LC.b("Healer")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.healer.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(this.Iw.dungeonStats.healer).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah((this.Iw.dungeonStats.mage.selected ? WY.GREEN : WY.WHITE) + LC.b("Mage")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.mage.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(this.Iw.dungeonStats.mage).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah((this.Iw.dungeonStats.berserk.selected ? WY.GREEN : WY.WHITE) + LC.b("Berserk")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.berserk.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(this.Iw.dungeonStats.berserk).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah((this.Iw.dungeonStats.archer.selected ? WY.GREEN : WY.WHITE) + LC.b("Archer")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.archer.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(this.Iw.dungeonStats.archer).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah((this.Iw.dungeonStats.tank.selected ? WY.GREEN : WY.WHITE) + LC.b("Tank")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.dungeonStats.tank.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(this.Iw.dungeonStats.tank).bT("sba-profile-viewer-exp-bar")})
               }
            )
      );
      this.a(var5, var1);
      this.a(var6, var7, var8, 9, false);
      return var9;
   }

   private void a(II var1, double var2) {
      double var4 = 2000.0;
      double var6 = 4000.0;
      double var8 = 40000.0;
      long var10 = XG.ceil(var2 / var4);
      long var12 = XG.ceil(var2 / var6);
      long var14 = XG.ceil(var2 / var8);
      int var16 = this.Iw.dungeonStats.floorStats[4].bestSSTime;
      int var17 = this.Iw.dungeonStats.floorStats[5].bestSSTime;
      int var18 = this.Iw.dungeonStats.floorStats[6].bestSSTime;
      if (var18 != 0) {
         var18 = Math.max(var18, 570000);
      }

      StringBuilder var19 = new StringBuilder()
         .append(LC.b("Floor 5 runs ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var4), Long.toString(var10)))
         .append("\n")
         .append(LC.b("Floor 6 runs ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var6), Long.toString(var12)))
         .append("\n")
         .append(LC.b("Floor 7 runs ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var8), Long.toString(var14)));
      if (var16 != 0 || var17 != 0 || var18 != 0) {
         var19.append("\n");
      }

      if (var16 != 0) {
         var19.append("\n").append(LC.b("Expected Time (F5): {0}", net.badlion.clientcommon.util.ct.formatTime((long)(var10 * (var16 * 1.2))), false));
      }

      if (var17 != 0) {
         var19.append("\n").append(LC.b("Expected Time (F6): {0}", net.badlion.clientcommon.util.ct.formatTime((long)(var12 * (var17 * 1.2))), false));
      }

      if (var18 != 0) {
         var19.append("\n").append(LC.b("Expected Time (F7): {0}", net.badlion.clientcommon.util.ct.formatTime((long)(var14 * (var18 * 1.2))), false));
      }

      var1.cA(var19.toString());
   }

   private void a(zu<?> var1, zu<?> var2, zu<?> var3, int var4, boolean var5) {
      if (var5) {
         for (zu var7 : var1.getChildren()) {
            var7.rE();
         }

         for (zu var13 : var2.getChildren()) {
            var13.rE();
         }

         for (zu var14 : var3.getChildren()) {
            var14.rE();
         }

         var1.getChildren().clear();
         var2.getChildren().clear();
         var3.getChildren().clear();
      }

      aIR.j var12 = this.Iw.dungeonStats.floorStats[var4 - 1];
      String var15 = var4 > 7 ? "M" + (var4 - 7) : Integer.toString(var4);
      var1.d(
         new Ah(WY.YELLOW + LC.b("Floor {0}", var15)).bT("sba-profile-viewer-text"),
         new Ah(net.badlion.clientcommon.util.ct.formatTime(var12.bestTime)).bT("sba-profile-viewer-text-right")
      );
      var2.d(
         new Ah(WY.YELLOW + LC.b("Floor {0} S", var15)).bT("sba-profile-viewer-text"),
         new Ah(net.badlion.clientcommon.util.ct.formatTime(var12.bestSTime)).bT("sba-profile-viewer-text-right")
      );
      var3.d(
         new Ah(WY.YELLOW + LC.b("Floor {0} S+", var15)).bT("sba-profile-viewer-text"),
         new Ah(net.badlion.clientcommon.util.ct.formatTime(var12.bestSSTime)).bT("sba-profile-viewer-text-right")
      );
      if (var5) {
         for (zu var9 : var1.getChildren()) {
            var9.k(this);
         }

         for (zu var18 : var2.getChildren()) {
            var18.k(this);
         }

         for (zu var19 : var3.getChildren()) {
            var19.k(this);
         }

         this.AP.Bl();
      }
   }

   private List<? extends zu<?>> tD() {
      double var1 = Math.max(0.0, this.Iw.playerSkills.zombieSlayer.requiredExperience - this.Iw.playerSkills.zombieSlayer.currentExperience);
      double var3 = Math.max(0.0, this.Iw.playerSkills.spiderSlayer.requiredExperience - this.Iw.playerSkills.spiderSlayer.currentExperience);
      double var5 = Math.max(0.0, this.Iw.playerSkills.wolfSlayer.requiredExperience - this.Iw.playerSkills.wolfSlayer.currentExperience);
      double var7 = Math.max(0.0, this.Iw.playerSkills.endermanSlayer.requiredExperience - this.Iw.playerSkills.endermanSlayer.currentExperience);
      double var9 = Math.max(0.0, this.Iw.playerSkills.blazeSlayer.requiredExperience - this.Iw.playerSkills.blazeSlayer.currentExperience);
      Ah var11;
      Ah var12;
      Ah var13;
      Ah var14;
      Ah var15;
      Ah var16;
      Ah var17;
      Ah var18;
      Ah var19;
      Ah var20;
      II var21;
      II var22;
      II var23;
      II var24;
      II var25;
      List var26 = Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-slayer-container"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Revenant Slayer")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString(this.Iw.playerSkills.zombieSlayer.level)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(new zu[]{new Ig(this.Iw.playerSkills.zombieSlayer).bT("sba-profile-viewer-exp-bar")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 1")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.zombieKilled1)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 2")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.zombieKilled2)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 3")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.zombieKilled3)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 4")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.zombieKilled4)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-small")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 5")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.zombieKilled5)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Tarantula Slayer")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString(this.Iw.playerSkills.spiderSlayer.level)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(new zu[]{new Ig(this.Iw.playerSkills.spiderSlayer).bT("sba-profile-viewer-exp-bar")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 1")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.spiderKilled1)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 2")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.spiderKilled2)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 3")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.spiderKilled3)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Tier 4")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.spiderKilled4)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-slayer-container"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Sven Slayer")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString(this.Iw.playerSkills.wolfSlayer.level)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(new zu[]{new Ig(this.Iw.playerSkills.wolfSlayer).bT("sba-profile-viewer-exp-bar")}),
                           new zt()
                              .bT("sba-profile-viewer-slayer-half-container")
                              .d(
                                 new zu[]{
                                    new zt()
                                       .bT("sba-profile-viewer-slayer-half")
                                       .d(
                                          new zu[]{
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 1")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.wolfKilled1))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                ),
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 2")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.wolfKilled2))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                )
                                          }
                                       ),
                                    new zt()
                                       .bT("sba-profile-viewer-slayer-half")
                                       .d(
                                          new zu[]{
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 3")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.wolfKilled3))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                ),
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 4")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.wolfKilled4))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                )
                                          }
                                       )
                                 }
                              )
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Enderman Slayer")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString(this.Iw.playerSkills.endermanSlayer.level)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(new zu[]{new Ig(this.Iw.playerSkills.endermanSlayer).bT("sba-profile-viewer-exp-bar")}),
                           new zt()
                              .bT("sba-profile-viewer-slayer-half-container")
                              .d(
                                 new zu[]{
                                    new zt()
                                       .bT("sba-profile-viewer-slayer-half")
                                       .d(
                                          new zu[]{
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 1")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.endermanKilled1))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                ),
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 2")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.endermanKilled2))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                )
                                          }
                                       ),
                                    new zt()
                                       .bT("sba-profile-viewer-slayer-half")
                                       .d(
                                          new zu[]{
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 3")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.endermanKilled3))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                ),
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 4")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.endermanKilled4))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                )
                                          }
                                       )
                                 }
                              )
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Blaze Slayer")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString(this.Iw.playerSkills.blazeSlayer.level)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(new zu[]{new Ig(this.Iw.playerSkills.blazeSlayer).bT("sba-profile-viewer-exp-bar")}),
                           new zt()
                              .bT("sba-profile-viewer-slayer-half-container")
                              .d(
                                 new zu[]{
                                    new zt()
                                       .bT("sba-profile-viewer-slayer-half")
                                       .d(
                                          new zu[]{
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 1")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.blazeKilled1))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                ),
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 2")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.blazeKilled2))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                )
                                          }
                                       ),
                                    new zt()
                                       .bT("sba-profile-viewer-slayer-half")
                                       .d(
                                          new zu[]{
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 3")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.blazeKilled3))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                ),
                                             new zt()
                                                .bT("sba-profile-viewer-text-wrapper")
                                                .d(
                                                   new zu[]{
                                                      new Ah(WY.YELLOW + LC.b("Tier 4")).bT("sba-profile-viewer-text"),
                                                      new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.slayerStats.blazeKilled4))
                                                         .bT("sba-profile-viewer-text-right")
                                                   }
                                                )
                                          }
                                       )
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33-wrapper"))
            .d(
               new zu[]{
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           var11 = (Ah)new Ah(WY.YELLOW + LC.b("Until Revenant {0}", this.Iw.playerSkills.zombieSlayer.level + 1))
                              .bT("sba-profile-viewer-text"),
                           var16 = (Ah)new Ah(net.badlion.clientcommon.util.bv.ax(var1)).bT("sba-profile-viewer-text-right"),
                           var21 = new II("", "sba-profile-viewer")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper-big")
                     .d(
                        new zu[]{
                           this.IG = new EJ(null, "sba-player-viewer-calculator", var4 -> {
                                 List var5x = this.Iw.slayerStats.zombieSlayerExperienceTable;
                                 var11.ca(WY.YELLOW + LC.b("Until Revenant {0}", var4));
                                 int var6 = this.Iw.playerSkills.zombieSlayer.level;
                                 if (var4 >= 0 && !var5x.isEmpty() && var5x.size() > var6) {
                                    if (var4 >= var5x.size()) {
                                       var4 = var5x.size() - 1;
                                       this.IG.cl(Integer.toString(var4));
                                    }

                                    int var7x = (Integer)var5x.get(var4);
                                    int var8 = (Integer)var5x.get(var6);
                                    double var9x = Math.max(0.0, var7x - var8 - this.Iw.playerSkills.zombieSlayer.currentExperience);
                                    var16.ca(net.badlion.clientcommon.util.bv.ax(var9x));
                                    a(var21, var9x, true);
                                    this.AP.Bl();
                                 }
                              })
                              .cl(Integer.toString(Math.min(this.Iw.playerSkills.zombieSlayer.level + 1, 9)))
                              .g(this.Iw.playerSkills.zombieSlayer.level)
                              .h(9)
                              .bT("sba-profile-viewer-calculator-input-extra-space")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           var12 = (Ah)new Ah(WY.YELLOW + LC.b("Until Tarantula {0}", this.Iw.playerSkills.spiderSlayer.level + 1))
                              .bT("sba-profile-viewer-text"),
                           var17 = (Ah)new Ah(net.badlion.clientcommon.util.bv.ax(var3)).bT("sba-profile-viewer-text-right"),
                           var22 = new II("", "sba-profile-viewer")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper-big")
                     .d(
                        new zu[]{
                           this.IH = new EJ(null, "sba-player-viewer-calculator", var4 -> {
                                 List var5x = this.Iw.slayerStats.spiderSlayerExperienceTable;
                                 var12.ca(WY.YELLOW + LC.b("Until Tarantula {0}", var4));
                                 int var6 = this.Iw.playerSkills.spiderSlayer.level;
                                 if (var4 >= 0 && !var5x.isEmpty() && var5x.size() > var6) {
                                    if (var4 >= var5x.size()) {
                                       var4 = var5x.size() - 1;
                                       this.IH.cl(Integer.toString(var4));
                                    }

                                    int var7x = (Integer)var5x.get(var4);
                                    int var8 = (Integer)var5x.get(var6);
                                    double var9x = Math.max(0.0, var7x - var8 - this.Iw.playerSkills.spiderSlayer.currentExperience);
                                    var17.ca(net.badlion.clientcommon.util.bv.ax(var9x));
                                    a(var22, var9x, false);
                                    this.AP.Bl();
                                 }
                              })
                              .cl(Integer.toString(Math.min(this.Iw.playerSkills.spiderSlayer.level + 1, 9)))
                              .g(this.Iw.playerSkills.spiderSlayer.level)
                              .h(9)
                              .bT("sba-profile-viewer-calculator-input-extra-space")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           var13 = (Ah)new Ah(WY.YELLOW + LC.b("Until Sven {0}", this.Iw.playerSkills.wolfSlayer.level + 1, 9)).bT("sba-profile-viewer-text"),
                           var18 = (Ah)new Ah(net.badlion.clientcommon.util.bv.ax(var5)).bT("sba-profile-viewer-text-right"),
                           var23 = new II("", "sba-profile-viewer")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper-big")
                     .d(
                        new zu[]{
                           this.IJ = new EJ(null, "sba-player-viewer-calculator", var4 -> {
                                 List var5x = this.Iw.slayerStats.svenSlayerExperienceTable;
                                 var13.ca(WY.YELLOW + LC.b("Until Sven {0}", var4));
                                 int var6 = this.Iw.playerSkills.wolfSlayer.level;
                                 if (var4 >= 0 && !var5x.isEmpty() && var5x.size() > var6) {
                                    if (var4 >= var5x.size()) {
                                       var4 = var5x.size() - 1;
                                       this.IJ.cl(Integer.toString(var4));
                                    }

                                    int var7x = (Integer)var5x.get(var4);
                                    int var8 = (Integer)var5x.get(var6);
                                    double var9x = Math.max(0.0, var7x - var8 - this.Iw.playerSkills.wolfSlayer.currentExperience);
                                    var18.ca(net.badlion.clientcommon.util.bv.ax(var9x));
                                    a(var23, var9x, false);
                                    this.AP.Bl();
                                 }
                              })
                              .cl(Integer.toString(Math.min(this.Iw.playerSkills.wolfSlayer.level + 1, 9)))
                              .g(this.Iw.playerSkills.wolfSlayer.level)
                              .h(9)
                              .bT("sba-profile-viewer-calculator-input-extra-space")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           var14 = (Ah)new Ah(WY.YELLOW + LC.b("Until Enderman {0}", this.Iw.playerSkills.endermanSlayer.level + 1, 9))
                              .bT("sba-profile-viewer-text"),
                           var19 = (Ah)new Ah(net.badlion.clientcommon.util.bv.ax(var7)).bT("sba-profile-viewer-text-right"),
                           var24 = new II("", "sba-profile-viewer")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper-big")
                     .d(
                        new zu[]{
                           this.IK = new EJ(null, "sba-player-viewer-calculator", var4 -> {
                                 List var5x = this.Iw.slayerStats.svenSlayerExperienceTable;
                                 var14.ca(WY.YELLOW + LC.b("Until Enderman {0}", var4));
                                 int var6 = this.Iw.playerSkills.endermanSlayer.level;
                                 if (var4 >= 0 && !var5x.isEmpty() && var5x.size() > var6) {
                                    if (var4 >= var5x.size()) {
                                       var4 = var5x.size() - 1;
                                       this.IK.cl(Integer.toString(var4));
                                    }

                                    int var7x = (Integer)var5x.get(var4);
                                    int var8 = (Integer)var5x.get(var6);
                                    double var9x = Math.max(0.0, var7x - var8 - this.Iw.playerSkills.endermanSlayer.currentExperience);
                                    var19.ca(net.badlion.clientcommon.util.bv.ax(var9x));
                                    a(var24, var9x, false);
                                    this.AP.Bl();
                                 }
                              })
                              .cl(Integer.toString(Math.min(this.Iw.playerSkills.endermanSlayer.level + 1, 9)))
                              .g(this.Iw.playerSkills.endermanSlayer.level)
                              .h(9)
                              .bT("sba-profile-viewer-calculator-input-extra-space")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           var15 = (Ah)new Ah(WY.YELLOW + LC.b("Until Blaze {0}", this.Iw.playerSkills.blazeSlayer.level + 1, 9)).bT("sba-profile-viewer-text"),
                           var20 = (Ah)new Ah(net.badlion.clientcommon.util.bv.ax(var9)).bT("sba-profile-viewer-text-right"),
                           var25 = new II("", "sba-profile-viewer")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper-big")
                     .d(
                        new zu[]{
                           this.IL = new EJ(null, "sba-player-viewer-calculator", var4 -> {
                                 List var5x = this.Iw.slayerStats.svenSlayerExperienceTable;
                                 var15.ca(WY.YELLOW + LC.b("Until Blaze {0}", var4));
                                 int var6 = this.Iw.playerSkills.blazeSlayer.level;
                                 if (var4 >= 0 && !var5x.isEmpty() && var5x.size() > var6) {
                                    if (var4 >= var5x.size()) {
                                       var4 = var5x.size() - 1;
                                       this.IL.cl(Integer.toString(var4));
                                    }

                                    int var7x = (Integer)var5x.get(var4);
                                    int var8 = (Integer)var5x.get(var6);
                                    double var9x = Math.max(0.0, var7x - var8 - this.Iw.playerSkills.blazeSlayer.currentExperience);
                                    var20.ca(net.badlion.clientcommon.util.bv.ax(var9x));
                                    a(var25, var9x, false);
                                    this.AP.Bl();
                                 }
                              })
                              .cl(Integer.toString(Math.min(this.Iw.playerSkills.blazeSlayer.level + 1, 9)))
                              .g(this.Iw.playerSkills.blazeSlayer.level)
                              .h(9)
                              .bT("sba-profile-viewer-calculator-input-extra-space")
                        }
                     )
               }
            )
      );
      a(var21, var1, true);
      a(var22, var3, false);
      a(var23, var5, false);
      a(var24, var7, false);
      a(var25, var9, false);
      return var26;
   }

   private List<? extends zu<?>> tE() {
      Ab var1 = (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33-wrapper"))
         .d(
            new zu[]{
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Level")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.miningStats.heartOfTheMountain.level)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(this.Iw.miningStats.heartOfTheMountain).bT("sba-profile-viewer-exp-bar")})
            }
         );
      if (this.Iw.miningStats.treePerks != null) {
         int var2 = 0;

         for (net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.c var6 : net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.c.values()) {
            Object var7 = this.Iw.miningStats.treePerks.get(var6.getId());
            if (var7 != null) {
               var1.d(
                  new zu[]{
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(
                           new zu[]{
                              new Ah(WY.YELLOW + LC.translate(var6.getName())).bT("sba-profile-viewer-text"),
                              new Ah(net.badlion.clientcommon.util.bv.aJ((int)((Double)var7).doubleValue())).bT("sba-profile-viewer-text-right")
                           }
                        )
                  }
               );
               if (var2++ >= 15) {
                  break;
               }
            }
         }
      }

      Ab var11 = (Ab)((Ab)new Ab().bT("sba-profile-viewer-hotm-50"))
         .d(
            new zu[]{
               new zt().bT("sba-profile-viewer-text-wrapper").d(new zu[]{new Ah(WY.LIGHT_PURPLE + LC.b("Crystal Collection")).bT("sba-profile-viewer-text")})
            }
         );

      for (net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.a var16 : net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.a.values()) {
         JsonElement var17 = this.Iw.miningStats.crystals.get(var16.toString().toLowerCase());
         if (var17 != null) {
            JsonObject var8 = var17.getAsJsonObject();
            Vg var9 = asp.i(var16.getSkinName(), var16.getSkullID(), var16.getTextureURL());
            String var10 = WY.RED + "X";
            if (var8 != null && var8.has("state") && "FOUND".equals(var8.get("state").getAsString())) {
               var10 = WY.GREEN + LC.b("Found");
            }

            var11.d(
               new zu[]{
                  new zt()
                     .bT("sba-profile-viewer-inventory-item-row")
                     .d(
                        new zu[]{
                           new zI(var9).bT("sba-profile-viewer-inventory-item-category"),
                           new Ah(var16.getColor() + LC.translate(var16.getName())).bT("sba-profile-viewer-inventory-category-label"),
                           ((Ah)new Ah(var10).bT("sba-profile-viewer-inventory-category-label-right"))
                              .d(
                                 new zu[]{
                                    var8 != null
                                          && var16 != net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.a.JADE_CRYSTAL
                                          && var16 != net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.a.RUBY_CRYSTAL
                                       ? new II(LC.b("Placed {0} times", var8.has("totalPlaced") ? var8.get("totalPlaced").getAsInt() : 0))
                                       : null
                                 }
                              )
                        }
                     )
               }
            );
         }
      }

      Ab var13 = (Ab)((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
         .d(
            new zu[]{
               new zt().bT("sba-profile-viewer-text-wrapper").d(new zu[]{new Ah(WY.GREEN + LC.b("Powder Collection")).bT("sba-profile-viewer-text")}),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.DARK_GREEN + LC.b("Mithril")).bT("sba-profile-viewer-text"),
                        new Ah(
                              net.badlion.clientcommon.util.bv.ax(this.Iw.miningStats.mithrilPowder)
                                 + " / "
                                 + net.badlion.clientcommon.util.bv.ax(this.Iw.miningStats.totalMithrilPowder)
                           )
                           .bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-exp")
                  .d(
                     new zu[]{
                        new Ig(
                              this.Iw.miningStats.mithrilPowder / Math.max(1.0, this.Iw.miningStats.totalMithrilPowder),
                              this.Iw.miningStats.mithrilPowder,
                              this.Iw.miningStats.totalMithrilPowder,
                              false
                           )
                           .bT("sba-profile-viewer-exp-bar")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.LIGHT_PURPLE + LC.b("Gemstone")).bT("sba-profile-viewer-text"),
                        new Ah(
                              net.badlion.clientcommon.util.bv.ax(this.Iw.miningStats.gemstonePowder)
                                 + " / "
                                 + net.badlion.clientcommon.util.bv.ax(this.Iw.miningStats.totalGemstonePowder)
                           )
                           .bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-exp")
                  .d(
                     new zu[]{
                        new Ig(
                              this.Iw.miningStats.gemstonePowder / Math.max(1.0, this.Iw.miningStats.totalGemstonePowder),
                              this.Iw.miningStats.gemstonePowder,
                              this.Iw.miningStats.totalGemstonePowder,
                              false
                           )
                           .bT("sba-profile-viewer-exp-bar")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.BLUE + LC.b("Glacite")).bT("sba-profile-viewer-text"),
                        new Ah(
                              net.badlion.clientcommon.util.bv.ax(this.Iw.miningStats.glacitePowder)
                                 + " / "
                                 + net.badlion.clientcommon.util.bv.ax(this.Iw.miningStats.totalGlacitePowder)
                           )
                           .bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-exp")
                  .d(
                     new zu[]{
                        new Ig(
                              this.Iw.miningStats.glacitePowder / Math.max(1.0, this.Iw.miningStats.totalGlacitePowder),
                              this.Iw.miningStats.glacitePowder,
                              this.Iw.miningStats.totalGlacitePowder,
                              false
                           )
                           .bT("sba-profile-viewer-exp-bar")
                     }
                  )
            }
         );
      return Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-slayer-container")).d(new zu[]{var1}),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-slayer-container")).d(new zu[]{var11}),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-slayer-container")).d(new zu[]{var13})
      );
   }

   public static void a(II var0, double var1, boolean var3) {
      double var4 = 5.0;
      double var6 = 25.0;
      double var8 = 100.0;
      double var10 = 500.0;
      double var12 = 1500.0;
      long var14 = XG.ceil(var1 / var4);
      long var16 = XG.ceil(var1 / var6);
      long var18 = XG.ceil(var1 / var8);
      long var20 = XG.ceil(var1 / var10);
      long var22 = XG.ceil(var1 / var12);
      double var24 = 360000.0;
      StringBuilder var26 = new StringBuilder()
         .append(LC.b("Tier 1 kills ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var4), Long.toString(var14)))
         .append("\n")
         .append(LC.b("Tier 2 kills ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var6), Long.toString(var16)))
         .append("\n")
         .append(LC.b("Tier 3 kills ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var8), Long.toString(var18)))
         .append("\n")
         .append(LC.b("Tier 4 kills ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var10), Long.toString(var20)))
         .append("\n");
      if (var3) {
         var26.append(LC.b("Tier 5 kills ({0} xp): {1}", net.badlion.clientcommon.util.bv.ax(var12), var22)).append("\n");
      }

      var26.append("\n")
         .append(LC.b("Expected Time (T1): {0}", net.badlion.clientcommon.util.ct.a((long)(var14 * var24), false)))
         .append("\n")
         .append(LC.b("Expected Time (T2): {0}", net.badlion.clientcommon.util.ct.a((long)(var16 * var24), false)))
         .append("\n")
         .append(LC.b("Expected Time (T3): {0}", net.badlion.clientcommon.util.ct.a((long)(var18 * var24), false)))
         .append("\n")
         .append(LC.b("Expected Time (T4): {0}", net.badlion.clientcommon.util.ct.a((long)(var20 * var24), false)))
         .append("\n");
      if (var3) {
         var26.append(LC.b("Expected Time (T5): {0}", net.badlion.clientcommon.util.ct.formatTime((long)(var22 * var24)))).append("\n");
      }

      var26.append("\n")
         .append(LC.b("Expected Price (T1): {0}", net.badlion.clientcommon.util.bv.aJ(var14 * 2000L)))
         .append("\n")
         .append(LC.b("Expected Price (T2): {0}", net.badlion.clientcommon.util.bv.aJ(var16 * 7500L)))
         .append("\n")
         .append(LC.b("Expected Price (T3): {0}", net.badlion.clientcommon.util.bv.aJ(var18 * 20000L)))
         .append("\n")
         .append(LC.b("Expected Price (T4): {0}", net.badlion.clientcommon.util.bv.aJ(var20 * 50000L)));
      if (var3) {
         var26.append("\n").append(LC.b("Expected Price (T5): {0}", net.badlion.clientcommon.util.bv.aJ(var22 * 100000L)));
      }

      var0.cA(var26.toString());
   }

   private List<? extends zu<?>> tF() {
      zu var1;
      zu var2;
      zu var3;
      zu var4;
      zu var5;
      List var6 = Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Banking")).bT("sba-profile-viewer-title")}),
                           var4 = new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Bank Balance")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(this.Iw.overallStats.bankBalance)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Purse")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(this.Iw.overallStats.coinPurse)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     ),
                  var3 = ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Top Crops")).bT("sba-profile-viewer-title")})
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Auctions")).bT("sba-profile-viewer-title")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Auction Bids")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.auctionBids)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Highest Bid")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(this.Iw.overallStats.highestBid)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Auctions Won")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.auctionsWon)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Auctions Made")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.auctionsCreated)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Gold Spent")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(this.Iw.overallStats.goldSpent)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Gold Earned")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(this.Iw.overallStats.goldEarned)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-title-wrapper")
                              .d(new zu[]{new Ah(WY.AQUA + LC.b("Mining & Fishing")).bT("sba-profile-viewer-title")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Ores Mined")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.oresMined)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Sea Creatures")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.seaCreaturesKilled)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Items Fished")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.itemsFished)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Treasures")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.treasureFished)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Large Treasures")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.largeTreasures)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column"))
            .d(
               new zu[]{
                  var1 = ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Top Kills")).bT("sba-profile-viewer-title")})
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Jacob")).bT("sba-profile-viewer-title")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Jacob's Contests")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.jacobContests)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Unique Golds")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.uniqueGoldMedals)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Current Gold")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.currentGold)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Current Silver")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.currentSilver)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Current Bronze")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.currentBronze)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column"))
            .d(
               new zu[]{
                  var2 = ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Top Deaths")).bT("sba-profile-viewer-title")})
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
                     .d(
                        new zu[]{
                           new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Other")).bT("sba-profile-viewer-title")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("Fairy Souls")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.aJ(this.Iw.overallStats.fairySouls)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           var5 = new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("AVG Skill Level")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(this.Iw.overallStats.averageSkillLevel)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.YELLOW + LC.b("AVG Slayer Level")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(this.Iw.overallStats.averageSlayerLevel)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     )
               }
            )
      );
      if (this.Iw.missingData.contains("BANKING")) {
         var4.y(new II(WY.RED + LC.b("Missing data."), "sba-profile-viewer"));
      }

      if (this.Iw.missingData.contains("SKILLS")) {
         var5.y(new II(WY.RED + LC.b("Missing data."), "sba-profile-viewer"));
      }

      for (Entry var8 : this.Iw.overallStats.topKills.entrySet()) {
         var1.d(
            new zt()
               .bT("sba-profile-viewer-text-wrapper")
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + (String)var8.getKey()).bT("sba-profile-viewer-text"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(((Double)var8.getValue()).longValue())).bT("sba-profile-viewer-text-right")
                  }
               )
         );
      }

      for (Entry var11 : this.Iw.overallStats.topDeaths.entrySet()) {
         var2.d(
            new zt()
               .bT("sba-profile-viewer-text-wrapper")
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + (String)var11.getKey()).bT("sba-profile-viewer-text"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(((Double)var11.getValue()).longValue())).bT("sba-profile-viewer-text-right")
                  }
               )
         );
      }

      for (Entry var12 : this.Iw.overallStats.topCrops.entrySet()) {
         var3.d(
            new zt()
               .bT("sba-profile-viewer-text-wrapper")
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + (String)var12.getKey()).bT("sba-profile-viewer-text"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(((Integer)var12.getValue()).longValue())).bT("sba-profile-viewer-text-right")
                  }
               )
         );
      }

      return var6;
   }

   private List<? extends zu<?>> tG() {
      this.ID = null;
      this.IE = -1L;
      zu var1;
      Io var2;
      Io var3;
      Io var4;
      Io var5;
      Io var6;
      Io var7;
      Io var8;
      zu var10;
      zu var11;
      zu var12;
      zu var13;
      zu var14;
      List var15 = Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-25-wrapper"))
            .d(
               new zu[]{
                  new zt()
                     .bT("sba-profile-viewer-inventory-small-label-container")
                     .d(new zu[]{new Ah(WY.AQUA + LC.b("Weapons")).bT("sba-profile-viewer-inventory-small-label")}),
                  var10 = new Ab().bT("sba-profile-viewer-inventory-small"),
                  new zt()
                     .bT("sba-profile-viewer-inventory-small-label-container")
                     .d(new zu[]{new Ah(WY.AQUA + LC.b("Armor")).bT("sba-profile-viewer-inventory-small-label")}),
                  var12 = new Ab().bT("sba-profile-viewer-inventory-small"),
                  new zt()
                     .bT("sba-profile-viewer-inventory-small-label-container")
                     .d(new zu[]{new Ah(WY.AQUA + LC.b("Equipment")).bT("sba-profile-viewer-inventory-small-label")}),
                  var13 = new Ab().bT("sba-profile-viewer-inventory-small"),
                  new zt()
                     .bT("sba-profile-viewer-inventory-small-label-container")
                     .d(new zu[]{new Ah(WY.AQUA + LC.b("Rods")).bT("sba-profile-viewer-inventory-small-label")}),
                  var11 = new Ab().bT("sba-profile-viewer-inventory-small"),
                  new zt()
                     .bT("sba-profile-viewer-inventory-small-label-container")
                     .d(new zu[]{new Ah(WY.AQUA + LC.b("Misc")).bT("sba-profile-viewer-inventory-small-label")}),
                  var14 = new Ab().bT("sba-profile-viewer-inventory-small")
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-categories"))
            .d(
               new zu[]{
                  new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Storage")).bT("sba-profile-viewer-title")}),
                  new zt()
                     .bT("sba-profile-viewer-container-vert-50")
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-inventory-item-row")
                              .d(
                                 new zu[]{
                                    var2 = new Io(UX.CHEST)
                                       .bT("sba-profile-viewer-inventory-item-category")
                                       .r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.inventory)),
                                    new Ah(LC.b("Inventory")).bT("sba-profile-viewer-inventory-category-label")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-inventory-item-row")
                              .d(
                                 new zu[]{
                                    var3 = new Io(UX.ENDER_CHEST)
                                       .bT("sba-profile-viewer-inventory-item-category")
                                       .r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.enderChest)),
                                    new Ah(LC.b("Ender Chest")).bT("sba-profile-viewer-inventory-category-label")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-inventory-item-row")
                              .d(
                                 new zu[]{
                                    var8 = new Io(asp.i(null, UUID.randomUUID().toString(), "62f3b3a05481cde77240005c0ddcee1c069e5504a62ce0977879f55a39396146"))
                                       .bT("sba-profile-viewer-inventory-item-category")
                                       .r(() -> this.IN != null && this.IN.equals(this.Iw.inventoryStats.backpacks)),
                                    new Ah(LC.b("Backpacks")).bT("sba-profile-viewer-inventory-category-label")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-inventory-item-row")
                              .d(
                                 new zu[]{
                                    var4 = new Io(Vl.GOLDEN_APPLE)
                                       .bT("sba-profile-viewer-inventory-item-category")
                                       .r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.accessory)),
                                    new Ah(LC.b("Accessory Bag")).bT("sba-profile-viewer-inventory-category-label")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-inventory-item-row")
                              .d(
                                 new zu[]{
                                    var5 = new Io(Vl.LEATHER_CHESTPLATE)
                                       .bT("sba-profile-viewer-inventory-item-category")
                                       .r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.wardrobe)),
                                    new Ah(LC.b("Wardrobe")).bT("sba-profile-viewer-inventory-category-label")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-inventory-item-row")
                              .d(
                                 new zu[]{
                                    var6 = new Io(db.getInstance().fr().is1_14AndUp() ? Vl.COD : Vl.FISH)
                                       .bT("sba-profile-viewer-inventory-item-category")
                                       .r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.fishingBag)),
                                    new Ah(LC.b("Fishing Bag")).bT("sba-profile-viewer-inventory-category-label")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-inventory-item-row")
                              .d(
                                 new zu[]{
                                    var7 = new Io(Vl.POTION)
                                       .bT("sba-profile-viewer-inventory-item-category")
                                       .r(() -> this.IM != null && this.IM.equals(this.Iw.inventoryStats.potionBag)),
                                    new Ah(LC.b("Potion Bag")).bT("sba-profile-viewer-inventory-category-label")
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-50-row-offset"))
            .d(
               new zu[]{
                  new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Player's Inventory")).bT("sba-profile-viewer-title")}),
                  var1 = new Ab().bT("sba-profile-viewer-container-wrapper"),
                  ((Ab)new Ab().bT("sba-profile-viewer-storageoverlay-bottom-container"))
                     .d(
                        new zu[]{
                           ((AO)new AO("Open In Storage Overlay").bT("sba-profile-viewer-storageoverlay-button"))
                              .f(() -> aqc.bNj.a(this.Iw.inventoryStats.backpacks, this.Iw.inventoryStats.inventory, this.Iw.inventoryStats.enderChest)),
                           ((EN)new EN().bT("sba-profile-viewer-inputfield")).B(var1x -> {
                              this.ID = var1x;
                              this.IE = System.currentTimeMillis();
                           })
                        }
                     )
               }
            )
      );
      if (this.Iw.missingData.contains("INVENTORY")) {
         var1.y(new Ah(WY.RED + LC.b("Missing data.")).bT("sba-profile-viewer-collection-title"));
      } else {
         var2.f(() -> this.a(this.Iw.inventoryStats.inventory, var1, 36, true));
         var3.f(() -> this.a(this.Iw.inventoryStats.enderChest, var1, 45, true));
         var4.f(() -> this.a(this.Iw.inventoryStats.accessory, var1, 45, true));
         var5.f(() -> this.a(this.Iw.inventoryStats.wardrobe, var1, 36, true));
         var6.f(() -> this.a(this.Iw.inventoryStats.fishingBag, var1, 45, true));
         var7.f(() -> this.a(this.Iw.inventoryStats.potionBag, var1, 45, true));
         var8.f(() -> this.a(this.Iw.inventoryStats.backpacks, var1));
         this.a(this.Iw.inventoryStats.inventory, var1, 36, false);
      }

      oI var16 = new oI(this, var10, var11, var12, var13);
      this.IC = new ArrayList<>();

      for (Entry var18 : var16.entrySet()) {
         zu var19 = (zu)var18.getKey();
         int var20 = (Integer)((Pair)var18.getValue()).getA();
         aIR.l var21 = (aIR.l)((Pair)var18.getValue()).getB();
         if (var21 != null && var21.bzC() != null && var21.bzC().ej("i")) {
            VO var22 = var21.bzC().n("i", 10);
            int var23 = 0;

            for (int var24 = var22.adA(); var23 < var24 && var23 < var20; var23++) {
               int var25 = var23;
               if (var21 == this.Iw.inventoryStats.armor) {
                  var25 = 3 - var23;
               }

               VN var26 = var22.cY(var25);
               Vg var27 = a(var26);
               if (var27.isEmpty()) {
                  Im var28 = new Im(Vm.aLl);
                  var28.bT("sba-profile-viewer-inventory-item");
                  var19.d(var28);
                  this.IC.add(Pair.of("", var28));
               } else {
                  Im var39 = new Im(var27);
                  var39.bT("sba-profile-viewer-inventory-item");
                  zI var29 = var39.BC();
                  if (var29 != null) {
                     var29.<zI>bq(true).br(true);
                  }

                  var19.d(var39);
                  this.IC.add(Pair.of(var27.getDisplayName(), var39));
               }
            }

            for (int var36 = var22.adA(); var36 < var20; var36++) {
               Im var37 = new Im(Vm.aLl);
               var37.bT("sba-profile-viewer-inventory-item");
               zI var38 = var37.BC();
               if (var38 != null) {
                  var38.<zI>bq(true).br(true);
               }

               var19.d(var37);
               this.IC.add(Pair.of("", var37));
            }
         }
      }

      Vg var30 = db.minecraft.UW().a(Vl.ARROW, Math.max(1, this.Iw.inventoryStats.arrows));
      Vg var31 = asp.i("Green Candy", UUID.randomUUID().toString(), "ce0622d01cfdae386cc7dd83427674b422f46d0a57e67a20607e6ca4b9af3b01");
      Vg var32 = asp.i("Purple Candy", UUID.randomUUID().toString(), "95d7aee4e97ad84095f55405ee1305d1fc8554c309edb12a1db863cde9c1ec80");
      var31.cQ(Math.max(1, this.Iw.inventoryStats.greenCandies));
      var32.cQ(Math.max(1, this.Iw.inventoryStats.purpleCandies));
      Im var33 = new Im(var30);
      var33.bT("sba-profile-viewer-inventory-item").q(() -> {
         StringBuilder var1x = new StringBuilder();

         for (Entry var3x : this.Iw.inventoryStats.arrowTypes.entrySet()) {
            if (var1x.length() != 0) {
               var1x.append('\n');
            }

            var1x.append((String)var3x.getKey()).append(" x").append(var3x.getValue());
         }

         return var1x.length() == 0 ? LC.b("Arrows") + WY.GRAY + " x0" : var1x.toString();
      });
      var14.d(var33);
      this.IC.add(Pair.of("Arrow", var33));
      var33 = new Im(var31);
      var33.bT("sba-profile-viewer-inventory-item").q(() -> WY.GREEN + LC.b("Green Candy") + WY.GRAY + " x" + this.Iw.inventoryStats.greenCandies);
      var14.d(var33);
      this.IC.add(Pair.of("Green Candy", var33));
      var33 = new Im(var32);
      var33.bT("sba-profile-viewer-inventory-item").q(() -> WY.DARK_PURPLE + LC.b("Purple Candy") + WY.GRAY + " x" + this.Iw.inventoryStats.purpleCandies);
      var14.d(var33);
      this.IC.add(Pair.of("Purple Candy", var33));
      return var15;
   }

   private void a(aIR.l var1, zu<?> var2, int var3, boolean var4) {
      this.IM = var1;
      this.IN = null;
      if (var4) {
         for (zu var6 : var2.getChildren()) {
            var6.rE();
         }

         var2.getChildren().clear();
      }

      VO var12 = null;
      Ii var13 = null;
      if (var1 != null && var1.bzC() != null && var1.bzC().ej("i")) {
         var12 = var1.bzC().n("i", 10);
         if (var12.adA() > var3) {
            var13 = new Ii(Ii.a.BELOW, null, var3, "-inventory").bT("sba-profile-viewer-page-inventory");
            var3 = var12.adA();
         } else {
            var3 = Math.min(var3, var12.adA());
         }
      }

      this.IB = new ArrayList<>();

      for (int var7 = 0; var7 < var3; var7++) {
         Vg var8 = Vm.aLl;
         int var9 = var7;
         if (var1 == this.Iw.inventoryStats.inventory) {
            if (var7 < 27) {
               var9 = var7 + 9;
            } else {
               var9 = var7 - 27;
            }
         }

         if (var12 != null && var9 < var12.adA()) {
            VN var10 = var12.cY(var9);
            var8 = a(var10);
         }

         if (var8.isEmpty()) {
            Im var16 = new Im(Vm.aLl);
            var16.bT("sba-profile-viewer-inventory-item");
            if (var13 == null) {
               var2.d(var16);
            } else {
               var13.p(var16);
            }

            this.IB.add(Pair.of("", var16));
         } else {
            Im var17 = new Im(var8);
            var17.bT("sba-profile-viewer-inventory-item");
            zI var11 = var17.BC();
            if (var11 != null) {
               var11.<zI>bq(true).br(true);
            }

            if (var13 == null) {
               var2.d(var17);
            } else {
               var13.p(var17);
            }

            this.IB.add(Pair.of(var8.getDisplayName(), var17));
         }
      }

      if (var13 != null) {
         var2.d(var13);
      }

      if (var4) {
         for (zu var15 : var2.getChildren()) {
            var15.k(this);
         }

         this.AP.Bl();
      }

      this.tQ();
   }

   private void a(List<aIR.l> var1, zu<?> var2) {
      this.IM = null;
      this.IN = var1;

      for (zu var4 : var2.getChildren()) {
         var4.rE();
      }

      var2.getChildren().clear();
      Ii var13 = new Ii(Ii.a.BELOW, null, 45, "-inventory").bT("sba-profile-viewer-page-inventory");
      this.IB = new ArrayList<>();

      for (aIR.l var5 : var1) {
         VO var6 = null;
         int var7 = 45;
         if (var5 != null && var5.bzC() != null && var5.bzC().ej("i")) {
            var6 = var5.bzC().n("i", 10);
            if (var6.adA() > var7) {
               var7 = var6.adA();
            } else {
               var7 = Math.min(var7, var6.adA());
            }
         }

         ArrayList var8 = new ArrayList();

         for (int var9 = 0; var9 < var7; var9++) {
            Vg var10 = null;
            if (var6 != null && var9 < var6.adA()) {
               VN var11 = var6.cY(var9);
               var10 = a(var11);
            }

            if (var10 != null && !var10.isEmpty()) {
               Im var18 = new Im(var10);
               var18.bT("sba-profile-viewer-inventory-item");
               zI var12 = var18.BC();
               if (var12 != null) {
                  var12.<zI>bq(true).br(true);
               }

               var8.add(var18);
               this.IB.add(Pair.of(var10.getDisplayName(), var18));
            } else {
               Im var17 = new Im(Vm.aLl);
               var17.bT("sba-profile-viewer-inventory-item");
               var8.add(var17);
               this.IB.add(Pair.of("", var17));
            }
         }

         var13.r(var8);
      }

      var2.d(var13);

      for (zu var16 : var2.getChildren()) {
         var16.k(this);
      }

      this.AP.Bl();
      this.tQ();
   }

   private List<? extends zu<?>> tH() {
      if (this.Iw.missingData.contains("COLLECTIONS")) {
         return oG.c.NO_DATA.elementProvider.getElements(this);
      } else {
         String var1 = db.eX() ? "lite-" : "";
         zu var2;
         zu var3;
         zu var4;
         List var5 = Arrays.asList(
            var2 = new Ab().bT("sba-profile-viewer-container-10"),
            var3 = new Ab().bT(var1 + "sba-profile-viewer-container-50-row"),
            var4 = new Ab().bT("sba-profile-viewer-container-50-row")
         );
         if (!this.Iw.collectionStats.categories.isEmpty()) {
            this.a(this.Iw.collectionStats.categories.get(0), var3, var4);

            for (aIR.d var7 : this.Iw.collectionStats.categories) {
               Object var8 = Ih.get(var7.item);
               Vg var9 = Vm.aLl;
               if (var8 instanceof Vl) {
                  var9 = db.minecraft.UW().b((Vl)var8);
               } else if (var8 instanceof UX) {
                  UX var10 = (UX)var8;
                  if (db.getInstance().fr().ordinal() < aBS.v1_14_4.ordinal() && var10 == UX.OAK_SAPLING) {
                     var9 = db.minecraft.UW().b(UX.SAPLING);
                  } else {
                     var9 = db.minecraft.UW().b((UX)var8);
                  }
               }

               if (var9.isEmpty()) {
                  var9 = db.minecraft.UW().b(UX.STONE);
               }

               var2.d(new Io(var9, "-category").bT("sba-profile-viewer-collection-category-item").f(() -> {
                  this.a(var7, var3, var4);

                  for (zu var6 : Arrays.asList(var2, var3, var4)) {
                     for (zu var8x : var6.getChildren()) {
                        var8x.k(this);
                     }
                  }

                  this.AP.Bl();
               }).d(new zu[]{new II(LC.translate(var7.name)).a(IJ.a.DOWN)}).r(() -> this.It.equals(var7.name)));
            }
         }

         return var5;
      }
   }

   private void a(aIR.d var1, zu<?> var2, zu<?> var3) {
      this.It = var1.name;

      for (zu var5 : var2.getChildren()) {
         var5.rE();
      }

      var2.Bi();

      for (zu var14 : var3.getChildren()) {
         var14.rE();
      }

      var3.Bi();
      var2.d(new Ah(WY.YELLOW + LC.b("{0} Collections", LC.translate(var1.name))).bT("sba-profile-viewer-collection-title"));
      var3.d(new Ah(WY.YELLOW + LC.b("{0} Minions", LC.translate(var1.name))).bT("sba-profile-viewer-collection-title"));

      for (aIR.c var15 : var1.collections) {
         Object var6 = Ih.get(var15.item);
         Vg var7 = Vm.aLl;
         if (var6 instanceof Vl) {
            Vl var8 = (Vl)var6;
            if (db.getInstance().fr().ordinal() < aBS.v1_14_4.ordinal()) {
               switch (var8) {
                  case INK_SAC:
                     var7 = db.minecraft.UW().a(Vl.DYE, 1, 0);
                     break;
                  case COCOA_BEANS:
                     var7 = db.minecraft.UW().a(Vl.DYE, 1, 3);
                     break;
                  case LAPIS_LAZULI:
                     var7 = db.minecraft.UW().a(Vl.DYE, 1, 4);
                     break;
                  case SALMON:
                     var7 = db.minecraft.UW().a(Vl.FISH, 1, 1);
                     break;
                  case TROPICAL_FISH:
                     var7 = db.minecraft.UW().a(Vl.FISH, 1, 2);
                     break;
                  case PUFFERFISH:
                     var7 = db.minecraft.UW().a(Vl.FISH, 1, 3);
                     break;
                  default:
                     var7 = db.minecraft.UW().b(var8);
               }
            } else {
               var7 = db.minecraft.UW().b(var8);
            }
         } else if (var6 instanceof UX) {
            UX var18 = (UX)var6;
            if (db.getInstance().fr().ordinal() < aBS.v1_14_4.ordinal()) {
               switch (var18) {
                  case OAK_LOG:
                     var7 = db.minecraft.UW().a(UX.LOG, 1, 0);
                     break;
                  case SPRUCE_LOG:
                     var7 = db.minecraft.UW().a(UX.LOG, 1, 1);
                     break;
                  case BIRCH_LOG:
                     var7 = db.minecraft.UW().a(UX.LOG, 1, 2);
                     break;
                  case JUNGLE_LOG:
                     var7 = db.minecraft.UW().a(UX.LOG, 1, 3);
                     break;
                  case ACACIA_LOG:
                     var7 = db.minecraft.UW().a(UX.LOG2, 1, 0);
                     break;
                  case DARK_OAK_LOG:
                     var7 = db.minecraft.UW().a(UX.LOG2, 1, 1);
                     break;
                  case RED_SAND:
                     var7 = db.minecraft.UW().a(UX.SAND, 1, 1);
                     break;
                  case ROSE_BUSH:
                     var7 = db.minecraft.UW().a(UX.DOUBLE_PLANT, 1, 4);
                     break;
                  case DEAD_BUSH:
                     var7 = db.minecraft.UW().b(UX.DEADBUSH);
                     break;
                  default:
                     var7 = db.minecraft.UW().b(var18);
               }
            } else {
               var7 = db.minecraft.UW().b(var18);
            }
         } else if (var6 instanceof String) {
            var7 = asp.i(null, UUID.randomUUID().toString(), (String)var6);
            var7.dR(DwarvenMinesScoreboard.jJ(var15.item.toLowerCase(Locale.ROOT).replaceAll("_", " ")));
         }

         if (var7.isEmpty()) {
            var7 = db.minecraft.UW().b(UX.STONE);
         }

         String var19 = null;
         String var9 = var15.item;
         switch (var9) {
            case "HARD_STONE":
               var19 = "Hard Stone";
               break;
            case "SULPHUR_ORE":
               var19 = "Sulphur";
               break;
            case "MAGMA_FISH":
               var19 = "Magma Fish";
               break;
            case "MITHRIL_ORE":
               var19 = "Mithril";
               break;
            case "CADUCOUS_STEM":
               var19 = "Caducous Stem";
               break;
            case "HALF_EATEN_CARROT":
               var19 = "Half-Eaten Carrot";
               break;
            case "HEMOVIBE":
               var19 = "Hemovibe";
               break;
            case "WILTED_BERBERIS":
               var19 = "Wilted Berberis";
         }

         if (var19 != null) {
            var7.dR(var19);
         }

         var2.d(
            new zt()
               .bT("lite-sba-profile-viewer-collection-wrapper")
               .d(
                  new zu[]{
                     new zt()
                        .y(new Ah((var15.maxed ? WY.GOLD : WY.GRAY) + au(var15.level)).bT("sba-profile-viewer-collection-text"))
                        .bT("sba-profile-viewer-text-header"),
                     new Ip((float)var15.progress)
                        .bT("sba-profile-viewer-collection-item")
                        .d(new zu[]{new zI(var7).bT("sba-profile-viewer-collection-item").d(new zu[]{new II(var7.getDisplayName()).a(IJ.a.UP)})}),
                     new zt()
                        .y(new Ah(WY.GRAY + net.badlion.clientcommon.util.bv.aJ(var15.amount)).bT("sba-profile-viewer-collection-text"))
                        .bT("sba-profile-viewer-text-footer")
                  }
               )
         );
      }

      for (aIR.r var16 : var1.minions) {
         Vg var17 = asp.i(null, UUID.randomUUID().toString(), var16.skin);
         var3.d(
            new zt()
               .bT("lite-sba-profile-viewer-collection-wrapper")
               .d(
                  new zu[]{
                     new zt()
                        .y(new Ah((var16.maxed ? WY.GOLD : WY.GRAY) + au(var16.level)).bT("sba-profile-viewer-collection-text"))
                        .bT("sba-profile-viewer-text-header"),
                     new Ip((float)var16.progress)
                        .bT("sba-profile-viewer-collection-item")
                        .d(new zu[]{new zI(var17).bT("sba-profile-viewer-collection-item").d(new zu[]{new II(var16.name).a(IJ.a.UP)})})
                  }
               )
         );
      }
   }

   private List<? extends zu<?>> tI() {
      if (this.Iw.petsStats.pets.isEmpty()) {
         return oG.c.NO_PETS.elementProvider.getElements(this);
      } else {
         zu var1;
         zu var2;
         zu var3;
         List var4 = Arrays.asList(
            var1 = new Ab().bT("sba-profile-viewer-container-50-row"),
            var2 = new Ab().bT("sba-profile-viewer-container-25"),
            var3 = new Ab().bT("sba-profile-viewer-container-25")
         );
         boolean var5 = false;
         Ii var6 = new Ii(Ii.a.ABOVE, WY.DARK_PURPLE + LC.b("Pets"), 20).bT("sba-profile-viewer-page");

         for (aIR.u var8 : this.Iw.petsStats.pets) {
            Im var9 = new Im(asp.i(var8.display, UUID.randomUUID().toString(), var8.texture)).bT("sba-profile-viewer-pet-item").m(() -> {
               for (zu var5x : Arrays.asList(var2, var3)) {
                  for (zu var7 : var5x.getChildren()) {
                     var7.rE();
                  }
               }

               var2.Bi();
               var3.Bi();
               this.a(var8, var2, var3);

               for (zu var9x : Arrays.asList(var2, var3)) {
                  for (zu var11 : var9x.getChildren()) {
                     var11.k(this);
                  }
               }

               var2.bm(true);
               var3.bm(true);
            }).q(() -> var8.name + "\n" + var8.lore);
            ((zI)var9.getChildren().get(0)).<zI>a(asF.values()[var8.rarity]).br(true);
            var6.p(var9);
            if (var8.active && !var5) {
               var5 = true;
               this.a(var8, var2, var3);
            }
         }

         var1.y(var6);
         if (!var5 && !this.Iw.petsStats.pets.isEmpty()) {
            this.a(this.Iw.petsStats.pets.get(0), var2, var3);
         }

         return var4;
      }
   }

   private void a(aIR.u var1, zu<?> var2, zu<?> var3) {
      int var4 = var1.name.startsWith("§6Golden Dragon") ? 200 : 100;
      double var5 = var4 == 200 ? 199.0 : 99.0;
      var3.d(
         new zt()
            .bT("sba-profile-viewer-text-wrapper")
            .d(new zu[]{new Ah(var1.name).bT("sba-profile-viewer-text"), new Ah(Integer.toString(var1.level)).bT("sba-profile-viewer-text-right")}),
         new zt()
            .bT("sba-profile-viewer-text-wrapper-exp")
            .d(new zu[]{new Ig((var1.level - 1) / var5, var1.level, var1.level == var4).bT("sba-profile-viewer-exp-bar")}),
         new zt()
            .bT("sba-profile-viewer-text-wrapper")
            .d(
               new zu[]{
                  new Ah(WY.YELLOW + LC.b("To next level")).bT("sba-profile-viewer-text"),
                  new Ah((int)(var1.nextLevelProgress * 100.0) + "%").bT("sba-profile-viewer-text-right")
               }
            ),
         new zt()
            .bT("sba-profile-viewer-text-wrapper-exp")
            .d(
               new zu[]{
                  new Ig(var1.nextLevelProgress, var1.currentLevelExperience, var1.requiredLevelExperience, var1.level == var4)
                     .bT("sba-profile-viewer-exp-bar")
               }
            ),
         new zt()
            .bT("sba-profile-viewer-text-wrapper")
            .d(
               new zu[]{
                  new Ah(WY.YELLOW + LC.b("To max level")).bT("sba-profile-viewer-text"),
                  new Ah((int)(var1.maxLevelProgress * 100.0) + "%").bT("sba-profile-viewer-text-right")
               }
            ),
         new zt()
            .bT("sba-profile-viewer-text-wrapper-exp")
            .d(new zu[]{new Ig(var1.maxLevelProgress, var1.totalExperience, var1.requiredMaxExperience, var1.level == var4).bT("sba-profile-viewer-exp-bar")}),
         new zt()
            .bT("sba-profile-viewer-text-wrapper")
            .d(
               new zu[]{
                  new Ah(WY.YELLOW + LC.b("Total XP")).bT("sba-profile-viewer-text"),
                  new Ah(net.badlion.clientcommon.util.bv.ax(var1.totalExperience)).bT("sba-profile-viewer-text-right")
               }
            ),
         new zt()
            .bT("sba-profile-viewer-text-wrapper")
            .d(
               new zu[]{
                  new Ah(WY.YELLOW + LC.b("Current Lvl XP")).bT("sba-profile-viewer-text"),
                  new Ah(net.badlion.clientcommon.util.bv.ax(var1.currentLevelExperience)).bT("sba-profile-viewer-text-right")
               }
            ),
         new zt()
            .bT("sba-profile-viewer-text-wrapper")
            .d(
               new zu[]{
                  new Ah(WY.YELLOW + LC.b("Required Lvl XP")).bT("sba-profile-viewer-text"),
                  new Ah(net.badlion.clientcommon.util.bv.ax(var1.requiredLevelExperience)).bT("sba-profile-viewer-text-right")
               }
            )
      );
      var2.d(
         ((Ae)new Ae(gP.xR).bT("sba-profile-viewer-pet-3d-wrapper"))
            .d(new zu[]{new Ih(asp.i(var1.display, UUID.randomUUID().toString(), var1.texture)).<zI>bq(false).bT("sba-profile-viewer-pet-3d-item")})
      );
   }

   private List<? extends zu<?>> tJ() {
      return Collections.singletonList(new Ah(LC.b("No Pets found.")).bT("sba-profile-viewer-loading-text"));
   }

   private List<? extends zu<?>> tK() {
      if (this.bingoStats != null && !this.bingoStats.grids.isEmpty()) {
         int var1 = 0;
         int var2 = 0;

         for (aiw.b var4 : this.bingoStats.grids) {
            var1 += var4.points;

            for (aiw.c var6 : var4.goals) {
               if (var6.unlocked) {
                  var2++;
               }
            }
         }

         zu var18;
         List var19 = Arrays.asList(
            var18 = new Ab().bT("sba-profile-viewer-container-50-row"),
            ((Ab)new Ab().bT("sba-profile-viewer-container-50"))
               .d(
                  new zu[]{
                     new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Bingo Stats")).bT("sba-profile-viewer-title")}),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(
                           new zu[]{
                              new Ah(WY.YELLOW + LC.b("Completed Goals")).bT("sba-profile-viewer-text"),
                              new Ah(Integer.toString(var2)).bT("sba-profile-viewer-text-right")
                           }
                        ),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(
                           new zu[]{
                              new Ah(WY.YELLOW + LC.b("Bingo Points")).bT("sba-profile-viewer-text"),
                              new Ah(Integer.toString(var1)).bT("sba-profile-viewer-text-right")
                           }
                        )
                  }
               )
         );
         Ii var20 = new Ii(Ii.a.ABOVE, null, 2).bT("sba-profile-viewer-page");

         for (aiw.b var7 : this.bingoStats.grids) {
            int var8 = var7.id == 0 ? 11 : (var7.id - 1) % 12;
            int var9 = var7.id == 0 ? 2021 : 2022 + (var7.id - 1) / 12;
            var20.p(
               new zt()
                  .bT("sba-profile-viewer-title-wrapper")
                  .d(new zu[]{new Ah(WY.AQUA + LC.translate(Ii[var8]) + " " + var9).bT("sba-profile-viewer-title")})
            );
            zt var10 = new zt().bT("sba-profile-viewer-bingo-container");

            for (aiw.c var12 : var7.goals) {
               Vg var13;
               if (var12.tiers != null && !var12.tiers.isEmpty()) {
                  if (var12.unlocked) {
                     var13 = apQ.bMJ;
                  } else {
                     var13 = apQ.bMI;
                  }
               } else if (var12.unlocked) {
                  var13 = apQ.bMK;
               } else {
                  var13 = apQ.bMH;
               }

               Im var14 = new Im(var13)
                  .bT("sba-profile-viewer-bingo-item")
                  .a(net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE);
               zI var15 = var14.BC();
               if (var15 != null) {
                  var15.<zI>bq(true).br(true);
               }

               List var16 = apQ.a(var12);
               String var17 = Joiner.on("\n").join(var16);
               var14.q(() -> var17);
               var10.d(new zu[]{var14});
            }

            var20.p(var10);
         }

         var20.bq(var20.Gl() - 1);
         var18.y(var20);
         return var19;
      } else {
         return Collections.singletonList(new Ah(LC.b("No Data found.")).bT("sba-profile-viewer-loading-text"));
      }
   }

   private List<zu<?>> tL() {
      aiA.b var1 = this.a(UUID.fromString(this.Iw.profileId), this.Iy).orElse(null);
      if (var1 == null) {
         return Collections.singletonList(new Ah("Loading..."));
      } else {
         long var2 = 56L;
         if (this.Iu == oG.b.ARMOR) {
            var2 = 5L;
         }

         long var4 = this.Iu.getItemsInCategory().size();
         if (this.Iu == oG.b.SPECIAL) {
            var4 = var1.special.size();
         }

         int var6 = Math.max((int)((var4 - 1L) / var2), 0);
         this.Iv = XG.O(this.Iv, 0, var6);
         Stream var7 = this.Iu.getItemsInCategory().stream().map(var1x -> Pair.of(var1x, var1.items.get(var1x)));
         if (this.Iu == oG.b.SPECIAL) {
            var7 = var1.special.stream().map(var0 -> Pair.of(null, var0));
         }

         var7 = var7.skip(this.Iv * var2).limit(var2);
         List var8 = var7.<Ab>map(var2x -> {
            Ab var3 = (Ab)new Ab().bT("sba-profile-viewer-inventory-small");
            if (var2x.getB() != null) {
               VO var10 = ((aiA.a)var2x.getB()).items.bzC().n("i", 10);

               for (int var12 = 0; var12 < var10.adA(); var12++) {
                  VN var13x = var10.cY(var12);
                  Vg var14x = a(var13x);
                  if (((aiA.a)var2x.getB()).borrowing) {
                     VN var15x = var14x.aaN();
                     var14x = db.minecraft.UW().b(Vl.DYE);
                     var14x.e(var15x);
                     var14x.cP(10);
                  }

                  Im var16x = new Im(var14x).bT("sba-profile-viewer-inventory-item");
                  zI var9x = var16x.BC();
                  if (var9x != null) {
                     var9x.<zI>bq(true).br(true);
                  }

                  if (this.Iu != oG.b.ARMOR) {
                     return var16x;
                  }

                  var3.d(new zu[]{var16x});
               }

               return var3;
            } else {
               Vg var4x = db.minecraft.UW().b(Vl.DYE);
               var4x.cP(8);
               if (var2x.getA() != null) {
                  String var5 = Ik.armorToId.get(var2x.getA());
                  if (var5 == null) {
                     var5 = (String)var2x.getA();
                  }

                  aoH var6x = ais.bhx.aFK().get(var5);
                  if (var6x != null) {
                     var4x.dR(var6x.BB().getDisplayName());
                  } else {
                     var4x.dR(var5);
                  }

                  Object var7x = Ik.parent;
                  if (var7x == null) {
                     var7x = Ik.parent = HashBiMap.create(Ik.children);
                  }

                  for (String var8x = (String)var7x.inverse().get(var2x.getA()); var8x != null; var8x = (String)var7x.inverse().get(var8x)) {
                     if (var1.items.containsKey(var8x)) {
                        var4x.cP(10);
                        break;
                     }
                  }
               }

               Im var11 = new Im(var4x).bT("sba-profile-viewer-inventory-item");
               return (Ab)(this.Iu != oG.b.ARMOR ? var11 : (Ab)var3.y(var11));
            }
         }).collect(Collectors.toList());
         ArrayList var9 = new ArrayList();

         for (oG.b var13 : oG.b.values()) {
            var9.add(
               new zt()
                  .bT("sba-profile-viewer-inventory-item-row")
                  .d(new zu[]{new Io(var13.getIcon(), "-category").bT("sba-profile-viewer-inventory-item-category").f(() -> {
                     if (this.Iu != var13) {
                        this.Iu = var13;
                        this.Iv = 0;
                        this.a(this.Is, true);
                     }
                  }).r(() -> this.Iu.equals(var13)), new Ah(var13.getDisplayName()).bT("sba-profile-viewer-inventory-category-label")})
            );
         }

         String var17 = WY.RED + "Not Appraised!";
         if (var1.appraisal) {
            var17 = net.badlion.clientcommon.util.bv.aJ(var1.value);
         }

         String var18 = WY.WHITE.toString()
            + oG.b.WEAPONS.getItemsInCategory().stream().filter(var1x -> var1.items.containsKey(var1x)).count()
            + WY.GRAY
            + "/"
            + WY.WHITE
            + oG.b.WEAPONS.getItemsInCategory().size();
         String var19 = WY.WHITE.toString()
            + oG.b.ARMOR.getItemsInCategory().stream().filter(var1x -> var1.items.containsKey(var1x)).count()
            + WY.GRAY
            + "/"
            + WY.WHITE
            + oG.b.ARMOR.getItemsInCategory().size();
         String var20 = WY.WHITE.toString()
            + oG.b.RARITIES.getItemsInCategory().stream().filter(var1x -> var1.items.containsKey(var1x)).count()
            + WY.GRAY
            + "/"
            + WY.WHITE
            + oG.b.RARITIES.getItemsInCategory().size();
         String var14 = String.valueOf(var1.special.size());
         String var15 = WY.WHITE.toString()
            + var1.items.size()
            + WY.GRAY
            + "/"
            + WY.WHITE
            + (oG.b.WEAPONS.getItemsInCategory().size() + oG.b.WEAPONS.getItemsInCategory().size() + oG.b.RARITIES.getItemsInCategory().size());
         return Arrays.asList(
            ((Ab)new Ab().bT("sba-profile-viewer-container-25"))
               .d(
                  new zu[]{
                     new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Museum Stats")).bT("sba-profile-viewer-title")}),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(new zu[]{new Ah(WY.GOLD + LC.b("Worth: ")).bT("sba-profile-viewer-text"), new Ah(var17).bT("sba-profile-viewer-text-right")}),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(new zu[]{new Ah(WY.GOLD + LC.b("Overall: ")).bT("sba-profile-viewer-text"), new Ah(var15).bT("sba-profile-viewer-text-right")}),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(new zu[]{new Ah(WY.GOLD + LC.b("Weapons: ")).bT("sba-profile-viewer-text"), new Ah(var18).bT("sba-profile-viewer-text-right")}),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(new zu[]{new Ah(WY.GOLD + LC.b("Armor: ")).bT("sba-profile-viewer-text"), new Ah(var19).bT("sba-profile-viewer-text-right")}),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(new zu[]{new Ah(WY.GOLD + LC.b("Rarities: ")).bT("sba-profile-viewer-text"), new Ah(var20).bT("sba-profile-viewer-text-right")}),
                     new zt()
                        .bT("sba-profile-viewer-text-wrapper")
                        .d(new zu[]{new Ah(WY.GOLD + LC.b("Special: ")).bT("sba-profile-viewer-text"), new Ah(var14).bT("sba-profile-viewer-text-right")})
                  }
               ),
            ((Ab)((Ab)new Ab().bT("sba-profile-viewer-container-categories"))
                  .d(new zu[]{new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Categories")).bT("sba-profile-viewer-title")})}))
               .l(var9),
            ((Ab)((Ab)new Ab().bT("sba-profile-viewer-container-50-row-offset"))
                  .d(
                     new zu[]{
                        new zt()
                           .bT("sba-profile-viewer-title-wrapper")
                           .d(
                              new zu[]{
                                 ((AC)((AC)new AC(gP.vg).bT("sba-profile-viewer-page-arrow")).bj(this.Iv == 0)).f(() -> {
                                    this.Iv--;
                                    this.a(this.Is, true);
                                 }),
                                 new Ah(WY.AQUA + this.Iu.getDisplayName() + " (" + (this.Iv + 1) + "/" + (var6 + 1) + ")").bT("sba-profile-viewer-title"),
                                 ((AC)((AC)new AC(gP.vh).bT("sba-profile-viewer-page-arrow")).bj(this.Iv == var6)).f(() -> {
                                    this.Iv++;
                                    this.a(this.Is, true);
                                 })
                              }
                           )
                     }
                  ))
               .d(new zu[]{((Ab)new Ab().bT("sba-profile-viewer-container-wrapper")).l(var8)})
         );
      }
   }

   private List<? extends zu<?>> tM() {
      zu var1;
      Ii var2;
      List var3 = Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33-wrapper"))
            .d(
               new zu[]{
                  new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.GOLD + LC.b("Stats")).bT("sba-profile-viewer-title")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Active Power")).bT("sba-profile-viewer-text"),
                           new Ah(bd(this.Iw.thaumaturgyStats.selectedPower)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Magical Power")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.playerStats.magicalPower.total)).bT("sba-profile-viewer-text-right"),
                           new II(
                              LC.b("Common: {0}", Integer.toString(this.Iw.playerStats.magicalPower.common))
                                 + "\n"
                                 + LC.b("Uncommon: {0}", Integer.toString(this.Iw.playerStats.magicalPower.uncommon))
                                 + "\n"
                                 + LC.b("Rare: {0}", Integer.toString(this.Iw.playerStats.magicalPower.rare))
                                 + "\n"
                                 + LC.b("Epic: {0}", Integer.toString(this.Iw.playerStats.magicalPower.epic))
                                 + "\n"
                                 + LC.b("Legendary: {0}", Integer.toString(this.Iw.playerStats.magicalPower.legendary))
                                 + "\n"
                                 + LC.b("Mythic: {0}", Integer.toString(this.Iw.playerStats.magicalPower.mythic))
                                 + "\n"
                                 + LC.b("Special: {0}", Integer.toString(this.Iw.playerStats.magicalPower.special))
                                 + "\n"
                                 + LC.b("Rift Prism: {0}", Integer.toString(this.Iw.playerStats.magicalPower.riftPrism))
                                 + "\n"
                                 + LC.b("Total: {0}", Integer.toString(this.Iw.playerStats.magicalPower.total)),
                              "sba-profile-viewer"
                           )
                        }
                     ),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Bag Upgrades")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(this.Iw.thaumaturgyStats.bagUpgradesPurchased)).bT("sba-profile-viewer-text-right")
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33-wrapper"))
            .d(
               new zu[]{
                  new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Unlocked Powers")).bT("sba-profile-viewer-title")}),
                  var1 = new zt().bT("sba-profile-viewer-thaumaturgy-powers")
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-33-wrapper"))
            .d(
               new zu[]{
                  new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Tuning")).bT("sba-profile-viewer-title")}),
                  var2 = new Ii(Ii.a.ABOVE, LC.b("Default slot"), 1, "-tuning", var0 -> var0 == 0 ? LC.b("Default slot") : LC.b("Slot #{0}", var0))
                     .bT("sba-profile-viewer-page-tuning")
               }
            )
      );
      ArrayList var4 = new ArrayList();

      for (Entry var6 : this.Iw.thaumaturgyStats.unlockedPowers.entrySet()) {
         WY var7 = var6.getValue() ? WY.GREEN : WY.RED;
         Object var8 = var6.getValue() ? WY.GREEN + "✓" : WY.RED + "X";
         Object var9 = bd((String)var6.getKey());
         if (!var4.isEmpty()) {
            Pair var10 = (Pair)var4.get(var4.size() - 1);
            if (var10.getB() == null) {
               var10.setB(var7 + var9 + "  " + var8);
               continue;
            }
         }

         var4.add(Pair.of(Pair.of(var7 + var9, var7 + var8), null));
      }

      zu var11;
      zu var12;
      var1.d(var11 = new zt().bT("sba-profile-viewer-text-wrapper-thaumaturgy"), var12 = new zt().bT("sba-profile-viewer-text-wrapper-thaumaturgy"));

      for (Pair var15 : var4) {
         var11.d(
            new zt()
               .bT("sba-profile-viewer-text-wrapper")
               .d(
                  new zu[]{
                     new Ah((String)((Pair)var15.getA()).getA()).bT("sba-profile-viewer-text"),
                     new Ah((String)((Pair)var15.getA()).getB()).bT("sba-profile-viewer-text-right")
                  }
               )
         );
         if (var15.getB() != null) {
            var12.d(new Ah((String)var15.getB()).bT("sba-profile-viewer-text-right"));
         }
      }

      for (aIR.D var16 : this.Iw.thaumaturgyStats.tuning) {
         var2.r(
            Arrays.asList(
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.RED + "❤").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.RED + LC.b("Health")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.health))).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.GREEN + "❈").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.GREEN + LC.b("Defence")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.defense))).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.WHITE + "✦").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.WHITE + LC.b("Speed")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.walkSpeed))).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.RED + "❁").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.RED + LC.b("Strength")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.strength))).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.DARK_BLUE + "☠").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.DARK_BLUE + LC.b("Crit Damage")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.criticalDamage))).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.DARK_BLUE + "☣").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.DARK_BLUE + LC.b("Crit Chance")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.criticalChance))).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + "⚔").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.YELLOW + LC.b("Attack Speed")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.attackSpeed))).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.AQUA + "✎").bT("sba-profile-viewer-text-prefix"),
                        new Ah(WY.AQUA + LC.b("Intelligence")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(XG.w(var16.intelligence))).bT("sba-profile-viewer-text-right")
                     }
                  )
            )
         );
      }

      return var3;
   }

   private List<? extends zu<?>> tN() {
      aIR.b var1 = this.Iw.bestiaryStats;
      ArrayList var2 = new ArrayList();
      byte var3 = 5;
      zu var4 = null;
      if (!var1.entries.isEmpty()) {
         int var5 = var1.entries.keySet().size();
         int var6 = var5 / 5 + (var5 % 5 != 0 ? 1 : 0);

         for (int var7 = 0; var7 < var6; var7++) {
            ArrayList var8 = new ArrayList();
            int var9 = 5 * var7;
            int var10 = var7 + 1 == var6 ? var5 : var9 + 5;

            for (int var11 = var9; var11 < var10; var11++) {
               int var12 = var11 + 1;
               var8.add(((AO)new AO("" + var12).bT("sba-profile-viewer-bestiary-button")).f(() -> this.aq(var12)));
            }

            var2.add(var7, var8);
         }

         var4 = new Ik(var2, var1x -> this.aq(var1x * 5 + 1), "-bestiary").bT("sba-profile-viewer-page-navigator");
      }

      long var16 = 0L;
      long var17 = 0L;

      for (List var20 : var1.entries.values()) {
         for (aIR.a var23 : var20) {
            var16 += var23.totalKills;
            var17 += var23.level;
         }
      }

      double var19 = (double)var17 / var1.entries.size();
      double var22 = (double)var16 / var1.entries.size();
      Pair var13 = this.ar(1);
      Object var14 = var13 == null ? LC.b("No Data Found") : LC.b("{0} Entries", var13.getA());
      zu var15 = var13 == null ? null : (zu)var13.getB();
      return Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-bestiary-container"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-bestiary-15"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-title-wrapper")
                              .d(new zu[]{new Ah(WY.AQUA + LC.b("Global Bestiary Stats")).bT("sba-profile-viewer-title")})
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Bestiary Level")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString((int)var1.totalLevel)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Current Milestone")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString((int)var1.milestone)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Total Entry Kills")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(var16)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Average Entry Kills")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(var22)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Average Entry Level")).bT("sba-profile-viewer-text"),
                                    new Ah(net.badlion.clientcommon.util.bv.ax(var19)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-bestiary-container"))
            .d(
               new zu[]{
                  this.IO = ((Ab)new Ab().bT("sba-profile-viewer-bestiary-15"))
                     .d(new zu[]{new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + var14).bT("sba-profile-viewer-title")})}),
                  this.IP = ((Ab)new Ab().bT("sba-profile-viewer-bestiary-50")).d(new zu[]{var15}),
                  ((Ab)new Ab().bT("sba-profile-viewer-bestiary-15")).d(new zu[]{var4})
               }
            )
      );
   }

   private void aq(int var1) {
      for (zu var3 : this.IP.getChildren()) {
         var3.rE();
      }

      for (zu var7 : this.IO.getChildren()) {
         var7.rE();
      }

      this.IP.Bi();
      this.IO.Bi();
      Pair var6 = this.ar(var1);
      Object var8 = var6 == null ? LC.b("No Data Found") : LC.b("{0} Entries", var6.getA());
      zu var4 = var6 == null ? null : (zu)var6.getB();
      this.IP.y(var4);
      this.IO.d(new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + var8).bT("sba-profile-viewer-title")}));
      this.IP.Bl();
      this.IO.Bl();
   }

   private Pair<String, ? extends zu<?>> ar(int var1) {
      aIR.b var2 = this.Iw.bestiaryStats;
      zu var3 = new zt().bT("sba-profile-viewer-container-sub-50-scroll");
      ArrayList var4 = new ArrayList<>(var2.entries.keySet());
      if (var4.isEmpty()) {
         return null;
      } else {
         if (var1 < 1) {
            var1 = 1;
         }

         String var5 = (String)var4.get(var1 - 1);
         List var6 = var2.entries.get(var5);

         for (byte var7 = 1; var7 < var6.size() + 1; var7 += 2) {
            ArrayList var8 = new ArrayList();
            var8.add(var6.get(var7 - 1));
            if (var7 < var6.size()) {
               var8.add(var6.get(var7));
            }

            zu var9 = new zt().bT("sba-profile-viewer-container-sub-50-sub");

            for (aIR.a var11 : var8) {
               var9.d(
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper-50")
                     .d(
                        new zu[]{
                           new Ah(WY.GOLD + var11.name).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString((int)var11.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT("sba-profile-viewer-text-wrapper-exp-50").d(new zu[]{new Ig(var11).bT("sba-profile-viewer-exp-bar")})
               );
            }

            var3.y(var9);
         }

         return new Pair<>(var5, var3);
      }
   }

   private List<? extends zu<?>> tO() {
      aIR.o var1 = this.Iw.levelingStats;
      ArrayList var2 = new ArrayList();
      byte var3 = 11;
      byte var4 = 5;
      zu var5 = null;
      if (!var1.tasks.isEmpty()) {
         int var6 = var1.tasks.size() / var3 + (var1.tasks.size() % var3 != 0 ? 1 : 0);
         int var7 = var6 / 5 + (var6 % 5 != 0 ? 1 : 0);

         for (int var8 = 0; var8 < var7; var8++) {
            ArrayList var9 = new ArrayList();
            int var10 = 5 * var8;
            int var11 = var8 + 1 == var7 ? var6 : var10 + 5;

            for (int var12 = var10; var12 < var11; var12++) {
               int var13 = var12 + 1;
               var9.add(((AO)new AO("" + var13).bT("sba-profile-viewer-bestiary-button")).f(() -> this.as(var13)));
            }

            var2.add(var8, var9);
         }

         var5 = new Ik(var2, var1x -> this.as(var1x * 5 + 1), "-bestiary").bT("sba-profile-viewer-page-navigator");
      }

      Pair var14 = this.at(1);
      Object var15 = var14 == null ? LC.b("No Data Found") : LC.b("Leveling Tasks {0}", var14.getA());
      zu var16 = var14 == null ? null : (zu)var14.getB();
      return Arrays.asList(
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-bestiary-container"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-bestiary-15"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-title-wrapper")
                              .d(new zu[]{new Ah(WY.AQUA + LC.b("Global Level Stats")).bT("sba-profile-viewer-title")})
                        }
                     ),
                  ((Ab)new Ab().bT("sba-profile-viewer-slayer-50"))
                     .d(
                        new zu[]{
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Skyblock Level")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString((int)var1.totalLevel)).bT("sba-profile-viewer-text-right")
                                 }
                              ),
                           new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(this.Iw.levelingStats).bT("sba-profile-viewer-exp-bar")}),
                           new zt()
                              .bT("sba-profile-viewer-text-wrapper-exp")
                              .d(
                                 new zu[]{
                                    new Ah(WY.GOLD + LC.b("Total Experience")).bT("sba-profile-viewer-text"),
                                    new Ah(Integer.toString((int)var1.totalExperience)).bT("sba-profile-viewer-text-right")
                                 }
                              )
                        }
                     )
               }
            ),
         (Ab)((Ab)new Ab().bT("sba-profile-viewer-bestiary-container"))
            .d(
               new zu[]{
                  this.IQ = ((Ab)new Ab().bT("sba-profile-viewer-bestiary-15"))
                     .d(new zu[]{new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + var15).bT("sba-profile-viewer-title")})}),
                  this.IR = ((Ab)new Ab().bT("sba-profile-viewer-slayer-50")).y(var16),
                  ((Ab)new Ab().bT("sba-profile-viewer-bestiary-15")).d(new zu[]{var5})
               }
            )
      );
   }

   private void as(int var1) {
      for (zu var3 : this.IR.getChildren()) {
         var3.rE();
      }

      for (zu var7 : this.IQ.getChildren()) {
         var7.rE();
      }

      this.IR.Bi();
      this.IQ.Bi();
      Pair var6 = this.at(var1);
      Object var8 = var6 == null ? LC.b("No Data Found") : LC.b("Leveling Tasks {0}", var6.getA());
      zu var4 = var6 == null ? null : (zu)var6.getB();
      this.IR.y(var4);
      this.IQ.d(new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + var8).bT("sba-profile-viewer-title")}));
      this.IR.Bl();
      this.IQ.Bl();
   }

   private Pair<String, ? extends zu<?>> at(int var1) {
      aIR.o var2 = this.Iw.levelingStats;
      zu var3 = new zt().bT("sba-profile-viewer-container-sub-50");
      LinkedHashMap var4 = var2.tasks;
      if (var4.isEmpty()) {
         return null;
      } else {
         ArrayList var5 = new ArrayList(var4.keySet());
         byte var6 = 11;
         int var7 = var4.size() / var6 + (var4.size() % var6 != 0 ? 1 : 0);
         int var8 = var6 * (var1 - 1);
         int var9 = var1 == var7 ? var4.size() : var8 + var6;

         for (int var10 = var8; var10 < var9; var10++) {
            Object var11 = (String)var5.get(var10);
            long var12 = (Long)var4.get(var11);
            String var14 = net.badlion.clientcommon.util.bv.aJ(var12 == -1L ? 0L : var12);
            var3.d(
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(new zu[]{new Ah(WY.GOLD + var11).bT("sba-profile-viewer-text"), new Ah(var14).bT("sba-profile-viewer-text-right")})
            );
         }

         return new Pair<>("(" + var1 + "/" + var7 + ")", var3);
      }
   }

   private void tP() {
      boolean var1 = !this.Iw.missingData.isEmpty();
      if (var1) {
         StringBuilder var2 = new StringBuilder(WY.RED + LC.b("Missing Data:"));

         for (String var4 : this.Iw.missingData) {
            var2.append("\n").append(WY.RED).append("- ");
            switch (var4) {
               case "SKILLS":
                  var2.append(LC.b("Skills"));
                  break;
               case "COLLECTIONS":
                  var2.append(LC.b("Collections"));
                  break;
               case "BANKING":
                  var2.append(LC.b("Banking"));
                  break;
               case "INVENTORY":
                  var2.append(LC.b("Inventory"));
                  break;
               default:
                  var2.append(LC.b("Unknown"));
            }
         }

         if (this.Ir != null && this.Ir.getChildren().size() >= 2 && this.Ir.getChildren().get(1) instanceof II) {
            ((II)this.Ir.getChildren().get(1))
               .cA(
                  WY.RED
                     + LC.b("This user has disabled some API features in their Skyblock profiles.{0}Information might be inaccurate or limited.", "\n" + WY.RED)
                     + "\n\n"
                     + var2
               );
            this.Ir.bj(false);
         }
      } else {
         this.Ir.bj(true);
      }

      this.Ip.Bl();
   }

   @NotNull
   public static Vg a(VN var0) {
      var0 = var0.adz();
      if (var0.m("id", 2)) {
         short var1 = var0.getShort("id");
         short var2;
         if (var0.m("Damage", 2)) {
            var2 = var0.getShort("Damage");
         } else {
            var2 = 0;
         }

         if (var1 == 141) {
            var1 = 391;
         }

         if (var1 == 373 && db.getInstance().fr().is1_12()) {
            var2 = 0;
            var0.setShort("Damage", (short)0);
         }

         var0.eo("id");
         Ve var3 = db.minecraft.UW().cO(var1);
         String var4 = "null";
         if (var3 != null) {
            if (db.getInstance().fr().is1_14AndUp()) {
               var4 = "minecraft:" + net.badlion.clientcommon.util.ba.idToNewName(var1, var2);
            } else {
               var4 = db.minecraft.UW().cN(var3.aap());
            }
         }

         var0.setString("id", var4);
      }

      boolean var13 = var0.m("tag", 10);
      if (var13 && db.getInstance().fr().is1_12AndUp()) {
         VN var14 = var0.en("tag");
         VO var16 = var14.em("ench");
         if (var16 != null && var16.adA() == 0) {
            VN var19 = db.jd.dX("{Enchantments:[{lvl:1s,id:\"minecraft:protection\"}]}");
            var14.eo("ench");
            var14.a(db.getInstance().fr().is1_16AndUp() ? "Enchantments" : "ench", var19.em("Enchantments"));
         } else if (var16 != null) {
            aKz.b(var16);
            if (db.getInstance().fr().is1_16AndUp()) {
               var14.eo("ench");
               var14.a("Enchantments", var16);
            }
         }
      }

      if (db.getInstance().fr().is1_14AndUp() && var13) {
         VN var15 = var0.en("tag");
         if (var15.m("display", 10)) {
            VN var17 = var15.en("display");
            if (var17.m("Name", 8)) {
               String var20 = var17.getString("Name");
               if (var20.isEmpty()) {
                  if (db.getInstance().fr().is1_21_5AndUp()) {
                     var17.a("Name", db.jd.dX("{\"text\":\"\"}"));
                  } else {
                     var17.setString("Name", bc(""));
                  }
               } else {
                  try {
                     db.iR.fromJson(var20, JsonObject.class);
                  } catch (Exception var11) {
                     String var6 = bc(var20);
                     if (db.getInstance().fr().is1_21_5AndUp()) {
                        var17.a("Name", db.jd.dX(var6));
                     } else {
                        var17.setString("Name", var6);
                     }
                  }
               }
            }

            if (var17.m("Lore", 9)) {
               VO var21 = var17.n("Lore", 8);
               int var5 = 0;

               for (int var24 = var21.adA(); var5 < var24; var5++) {
                  String var7 = var21.cZ(var5);
                  if (var7.isEmpty()) {
                     if (db.getInstance().fr().is1_21_5AndUp()) {
                        var21.a(var5, db.jd.dX("{\"text\":\"\"}"));
                     } else {
                        var21.f(var5, bc(""));
                     }
                  } else {
                     try {
                        db.iR.fromJson(var7, JsonObject.class);
                     } catch (Exception var10) {
                        String var9 = bc(var7);
                        if (db.getInstance().fr().is1_21_5AndUp()) {
                           var21.a(var5, db.jd.dX(var9));
                        } else {
                           var21.f(var5, var9);
                        }
                     }
                  }
               }
            }
         }

         if (db.getInstance().fr().is1_16AndUp() && var15.m("SkullOwner", 10)) {
            VN var18 = var15.en("SkullOwner");
            if (var18.m("Id", 8)) {
               String var22 = var18.getString("Id");
               int[] var23 = asp.ka(var22);
               var18.b("Id", var23);
            }
         }
      }

      return db.minecraft.UW().a(var0);
   }

   private static String bc(String var0) {
      JsonObject var1 = new JsonObject();
      var1.add("text", new JsonPrimitive(var0));
      return var1.toString();
   }

   @VisibleForTesting
   public static String au(int var0) {
      return var0 >= 0 && var0 <= 30 ? net.badlion.clientcommon.util.bZ.iD(var0) : Integer.toString(var0);
   }

   private static String bd(String var0) {
      return var0 == null ? "None" : WordUtils.capitalizeFully(var0.replace('_', ' '));
   }

   private void a(oG.c var1, boolean var2) {
      if (var1 == oG.c.LOADING || this.Iw != null && (var2 || this.Is != var1)) {
         this.Is = var1;
         List var3;
         if (var1.elementProvider == null) {
            var3 = Collections.emptyList();
         } else {
            var3 = var1.elementProvider.getElements(this);
         }

         for (zu var5 : this.AP.getChildren()) {
            var5.rE();
         }

         this.AP.Bi();
         this.AP.l(var3);

         for (zu var7 : var3) {
            var7.k(this);
         }

         this.Io.Bl();
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.IE != -1L && this.ID != null && System.currentTimeMillis() - this.IE > 400L) {
         this.tQ();
         this.IE = -1L;
      }

      if (this.IA != -1L && this.Iz != null && System.currentTimeMillis() - this.IA > 750L) {
         String var1 = this.Iz;
         if (var1.length() > 1 && !var1.equals(this.Ix)) {
            this.Ix = var1;
            if (this.Iq != null) {
               this.Iq.b(new String[0]);
               this.Iq.i("");
            }

            this.a(oG.c.LOADING, true);
            this.profiles = null;
            this.Iw = null;
            db.jp.l(() -> {
               Optional var2 = net.badlion.clientcommon.util.bq.mz(var1);
               if (!var2.isPresent()) {
                  db.minecraft.q(() -> this.a(oG.c.NO_DATA, true));
               } else {
                  UUID var3 = (UUID)((Pair)var2.get()).getB();
                  this.Iy = var3;
                  db.getInstance().fo().l(var3, var1);
                  this.a(var3, null, this.Io);
               }
            });
         }

         this.IA = -1L;
      }
   }

   private void tQ() {
      if (this.ID != null) {
         if (this.IB != null || this.IC != null) {
            String var1 = this.ID.toLowerCase(Locale.ROOT);
            if (this.IB != null) {
               for (Pair var3 : this.IB) {
                  if (var3.getB() != null) {
                     ((Im)var3.getB()).cy(!((String)var3.getA()).toLowerCase(Locale.ROOT).contains(var1));
                  }
               }
            }

            if (this.IC != null) {
               for (Pair var5 : this.IC) {
                  if (var5.getB() != null) {
                     ((Im)var5.getB()).cy(!((String)var5.getA()).toLowerCase(Locale.ROOT).contains(var1));
                  }
               }
            }
         }
      }
   }

   private Optional<aiA.b> a(UUID var1, UUID var2) {
      aiA var3 = (aiA)Im.getIfPresent(var1);
      if (var3 != null) {
         return !var3.success ? Optional.empty() : Optional.ofNullable(var3.members.getOrDefault(var2.toString().replace("-", ""), null));
      } else {
         Boolean var4 = (Boolean)this.In.getIfPresent(var1);
         if (var4 != null && var4) {
            return Optional.empty();
         } else {
            this.In.put(var1, true);
            db.jp.l(() -> {
               b(var1, var2);
               db.jp.b(() -> this.a(this.Is, true), 0L);
            });
            return Optional.empty();
         }
      }
   }

   public static Optional<aiA.b> b(UUID var0, UUID var1) {
      aiA var2 = (aiA)Im.get(var0, var1x -> {
         aiz var2x = new aiz(var0);
         String var3 = db.iR.toJson(var2x);
         LOGGER.debug("Checking Skyblock museum request : '" + var3 + "'");
         String var4 = db.getInstance().getWrapper().getHypixelData(var3);
         LOGGER.debug("Checking Skyblock museum response : '" + var4 + "'");
         aiA var5 = (aiA)db.iR.fromJson(var4, aiA.class);
         var5.members.forEach((var0xx, var1xx) -> {
            var1xx.skyhelperMuseumNw = ais.bgX.a(db.iR.toJsonTree(var1xx), Il).cYX;
            var1xx.averageMuseumNw = ais.bgY.a(db.iR.toJsonTree(var1xx), Il).cYX;
            var1xx.binMuseumNw = ais.bgZ.a(db.iR.toJsonTree(var1xx), Il).cYX;
         });
         return var5;
      });
      if (var2 != null && var2.success) {
         return Optional.ofNullable(var2.members.getOrDefault(var1.toString().replace("-", ""), null));
      } else {
         LOGGER.warn("Failed to fetch Skyblock museum info");
         return Optional.empty();
      }
   }

   private static ajG tR() {
      InputStream var0 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/museum-categories.json");
      if (var0 != null) {
         try (BufferedReader var1 = net.badlion.clientcommon.util.x.j(var0)) {
            return (ajG)db.iR.fromJson(var1, ajG.class);
         } catch (Exception var15) {
            LOGGER.error("An error occurred while trying to load the skyblock museum data file!", var15);
         }
      } else {
         LOGGER.error("Unable to load the skyblock museum data file!");
      }

      return new ajG();
   }

   private interface a {
      List<? extends zu<?>> getElements(oG var1);
   }

   private static enum b {
      WEAPONS(LC.cW("Weapons"), Vl.DIAMOND_SWORD),
      ARMOR(LC.cW("Armor"), Vl.DIAMOND_CHESTPLATE),
      RARITIES(LC.cW("Rarities"), asp.i(null, UUID.randomUUID().toString(), "86addbd5dedad40999473be4a7f48f6236a79a0dce971b5dbd7372014ae394d")),
      SPECIAL(LC.cW("Special"), Vl.CAKE);

      private final String displayName;
      private final Vg itemStack;

      private b(String var3, Vl var4) {
         this.displayName = var3;
         this.itemStack = db.minecraft.UW().b(var4);
      }

      private b(String var3, Vg var4) {
         this.displayName = var3;
         this.itemStack = var4;
      }

      public String getDisplayName() {
         return LC.translate(this.displayName);
      }

      public Vg getIcon() {
         return this.itemStack;
      }

      public List<String> getItemsInCategory() {
         switch (this) {
            case WEAPONS:
               return oG.Ik.weapons;
            case ARMOR:
               return oG.Ik.armor;
            case RARITIES:
               return oG.Ik.rarities;
            case SPECIAL:
               return oG.Ik.special;
            default:
               return new ArrayList<>();
         }
      }
   }

   private static enum c {
      LOADING(var0 -> var0.tz()),
      NO_DATA(var0 -> var0.tA()),
      PLAYER_STATS(var0 -> var0.tB()),
      LEVEL_STATS(var0 -> var0.tO()),
      SLAYER_STATS(var0 -> var0.tD()),
      HOTM_STATS(var0 -> var0.tE()),
      DUNGEON_STATS(var0 -> var0.tC()),
      OVERALL_STATS(var0 -> var0.tF()),
      INVENTORY_VIEW(var0 -> var0.tG()),
      COLLECTION_INFO(var0 -> var0.tH()),
      PETS(var0 -> var0.tI()),
      NO_PETS(var0 -> var0.tJ()),
      BINGO(var0 -> var0.tK()),
      MUSEUM(var0 -> var0.tL()),
      CRIMSON_ISLE(var0 -> pa.b(var0.Iw)),
      THAUMATURGY(var0 -> var0.tM()),
      BESTIARY(var0 -> var0.tN());

      private final oG.a elementProvider;

      private c(oG.a var3) {
         this.elementProvider = var3;
      }
   }
}
