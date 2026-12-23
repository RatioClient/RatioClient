package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import java.io.BufferedWriter;
import java.io.File;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class auq extends net.badlion.clientcommon.mods.render.bF {
   private static final JsonParser chp = new JsonParser();
   private static final Logger LOGGER = LogManager.getLogger(auq.class);
   private static final gN chq = gO.c("hystats", "minecraft", "blc/textures/mod/icon/hystats.png").oN();
   private static final gN chr = gO.c("hystatsBedwars", "minecraft", "blc/textures/mod/icon/hystats/bedwars.png").oN();
   private static final gN chs = gO.c("hystatsSkywars", "minecraft", "blc/textures/mod/icon/hystats/skywars.png").oN();
   private static final gN cht = gO.c("hystatsDuels", "minecraft", "blc/textures/mod/icon/hystats/duels.png").oN();
   private static final gN chu = gO.c("hystatsMurdermystery", "minecraft", "blc/textures/mod/icon/hystats/murdermystery.png").oN();
   private static final gN chv = gO.c("hystatsPit", "minecraft", "blc/textures/mod/icon/hystats/pit.png").oN();
   private static final gN chw = gO.c("hystatsHungerGames", "minecraft", "blc/textures/mod/icon/hystats/hungergames.png").oN();
   private static final gN chx = gO.c("hystatsMegaWalls", "minecraft", "blc/textures/mod/icon/hystats/megawalls.png").oN();
   @aBP
   private final MutableBoolean showSession = new MutableBoolean(false);
   @aBP
   protected final MutableBoolean showKillStats = new MutableBoolean(true);
   @aBP
   protected final MutableBoolean showKillStatsSession = new MutableBoolean(true);
   @aBP
   protected final MutableBoolean showWinStats = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showWinStatsSession = new MutableBoolean(true);
   @aBP
   protected final MutableBoolean showCoins = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showWinstreak = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showWinstreakSession = new MutableBoolean(true);
   @aBP
   protected final aCN generalLabelColor = new aCN(new net.badlion.clientcommon.util.U(-65536));
   @aBP
   protected final aCN sessionLabelColor = new aCN(new net.badlion.clientcommon.util.U(-8552966));
   @aBP
   protected final aCN numberColorText = new aCN(new net.badlion.clientcommon.util.U(-1));
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected final aCN generalTitleColor = new aCN(new net.badlion.clientcommon.util.U(-65536));
   @aBP
   protected final MutableBoolean generalTitleColorToggled = new MutableBoolean(false);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   protected final aCN sessionTitleColor = new aCN(new net.badlion.clientcommon.util.U(-8552966));
   @aBP
   protected final MutableBoolean sessionTitleColorToggled = new MutableBoolean(false);
   @aBP
   private final MutableDouble decimalAmount = new MutableDouble(1.0);
   @aBP
   private final MutableBoolean showApiKey = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showGeneralStats = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showKDR = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showKDRSession = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showWinRatio = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showWinRatioSession = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showGeneralTitle = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showSessionTitle = new MutableBoolean(true);
   @aBP
   @aBX(
      bpW = "3.5"
   )
   private final MutableBoolean separateBoxes = new MutableBoolean(true);
   @aBP
   private net.badlion.a.b sessionBox;
   @aBP
   private net.badlion.a.b sessionDefaultBox;
   @aBP
   private f generalDefaultBox;
   @aBP
   private final auk bedwars = new auk();
   @aBP
   private final auE skywars = new auE();
   @aBP
   private final aun duels = new aun();
   @aBP
   private final auC pit = new auC();
   @aBP
   private final auA murderMystery = new auA();
   @aBP
   private final aup hungerGames = new aup();
   @aBP
   private final auy megaWalls = new auy();
   protected transient net.badlion.clientcommon.util.cx<MutableBoolean> chy = this.refreshSettingsPageCallback();
   private final transient net.badlion.clientcommon.util.cx<MutableBoolean> chz = new aur(this);
   private transient boolean chA = false;
   private transient auv chB = null;
   private final transient MutableInt[] caY = new MutableInt[64];
   private final transient auh aUF;
   private final transient auh chC;
   protected transient JsonObject chD;
   private transient int chE = 0;
   protected final transient File chF = new File(db.minecraft.UE(), "BLClient-HyStats");
   private transient auv<?>[] chG;
   protected transient int width;
   private transient f chH;
   private transient f chI;
   private transient File chJ;
   private transient String chK = null;

   public auq() {
      super("HyStats", LC.cW("Shows your current stats for different Hypixel games."), false, Yv.HYPIXEL);
      this.names.add("Hypixel");
      this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 0.547F, 0.0F, 330.0F, 200.0F, 1920, 1080));
      this.bit();
      this.aUF = new auh(this);
      this.chC = new auh(this);

      for (int var1 = 0; var1 < this.caY.length; var1++) {
         this.caY[var1] = new MutableInt(-1);
      }

      this.addModCredits(
         new Yu(LC.cW("Created by KAD7"))
            .a(Yu.a.YOUTUBE, "https://www.youtube.com/channel/UChu2M5dWnvZpkD4iAWiR_Iw")
            .a(Yu.a.TWITTER, "https://twitter.com/kad7gaming")
      );
      this.iconDimension = new net.badlion.clientcommon.util.aU(222, 300);
      this.setShouldUseSettingsCategorySquares(true);
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
      this.registerEvent(net.badlion.clientcommon.event.a.SWITCH_ACCOUNT);
      this.chJ = new File(this.chF, db.minecraft.lT().getPlayerUUID().toString());
      this.chG = new auv[]{this.bedwars, this.skywars, this.duels, this.pit, this.murderMystery, this.hungerGames, this.megaWalls};

      for (auv var4 : this.chG) {
         var4.chT = this;
         var4.chV = new File(this.chJ, var4.getApiName() + ".json");
      }

      this.bix();
      if (this.showSession.getValue() && this.separateBoxes.getValue()) {
         a var5 = db.getInstance().getModProfileManager().aon();
         var5.a(this.sessionBox);
      }

      if (this.generalDefaultBox != null) {
         this.defaultBox = this.generalDefaultBox;
      }

      if (this.chB instanceof aun && this.chB.lastGameMode == null) {
         this.chB.lastGameMode = (T)aun.b.UHCDEATHMATCH;
      }

      super.init();
      if (this.generalDefaultBox == null) {
         if (this.box instanceof i) {
            gy.a((i)this.box);
         }

         if (this.box != null) {
            this.box.setSize(330.0F, 200.0F);
            this.defaultBox = this.generalDefaultBox = this.box.clone();
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fj) {
         fj var2 = (fj)var1;
         aKv.b var3 = var2.kQ();
         if (var3 == null) {
            return;
         }

         String var4 = var3.getServer();
         if (!Objects.equals(this.chK, var4) && this.chA) {
            if (this.chK != null && this.chK.contains("lobby") && var4 != null && var4.equals("lobby") && Objects.equals(this.biw(), this.chB)) {
               return;
            }

            db.jp.l(this::biu);
            this.chB = this.biw();
         }

         this.chK = var4;
      } else if (var1 instanceof fS) {
         fS var5 = (fS)var1;
         this.chJ = new File(this.chF, var5.lT().getPlayerUUID().toString());
         this.bix();
      } else if (var1 instanceof fC) {
         this.generalLabelColor.awq();
         this.numberColorText.awq();
      }

      super.onEvent(var1);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.a(YJ.NONE);
      YQ var5 = var4.b(LC.b("Common"), chq);
      this.a(var3, var2, new net.badlion.clientcommon.mods.render.bF[0]);
      YQ var6 = var5.fi(LC.b("General"));
      var6.a(new Zh(LC.b("Show General State"), this.showGeneralStats), new Zh(LC.b("Show Kill Stats"), this.showKillStats, this.chy));
      String var7 = LC.b("Show KDR");
      if (this.showKillStats.getValue()) {
         var6.a(new Zh(LC.b("Show KDR"), this.showKDR));
      }

      var6.a(new Zh(LC.b("Show Win Stats"), this.showWinStats, this.chy));
      String var8 = LC.b("Show Win Loss Ratio");
      if (this.showWinStats.getValue()) {
         var6.a(new Zh(LC.b("Show Win/Loss Ratio"), this.showWinRatio));
      }

      var6.a(
         new Zh(LC.b("Show Coins"), this.showCoins),
         new Zh(LC.b("Show Win Streak"), this.showWinstreak),
         new Zj(LC.b("General Color"), this.generalLabelColor),
         new Zj(LC.b("General Title Color"), this.generalTitleColor)
      );
      YQ var9 = var5.fi(LC.b("HyStats"));
      var9.a(
         new Zh(LC.b("Separate Boxes"), this.separateBoxes),
         new Zj(LC.b("Number Color"), this.numberColorText),
         new Zl(LC.b("Decimal Amount"), this.decimalAmount, 0.0F, 3.0F, 1.0F)
      );
      var9.a(LC.b("Reset Session"), new aus(this));
      YQ var10 = var5.fi(LC.b("Session"));
      var10.a(
         new Zh(LC.b("Show Session"), this.showSession, this.chz),
         new Zh(LC.b("Show Kill Stats"), this.showKillStatsSession, this.refreshSettingsPageCallback())
      );
      if (this.showKillStatsSession.getValue()) {
         var10.a(new Zh(LC.b("Show KDR"), this.showKDRSession));
      }

      var10.a(new Zh(LC.b("Show Win Stats"), this.showWinStatsSession, this.refreshSettingsPageCallback()));
      if (this.showWinStatsSession.getValue()) {
         var10.a(new Zh(LC.b("Show Win/Loss Ratio"), this.showWinRatioSession));
      }

      var10.a(
         new Zh(LC.b("Show Win Streak"), this.showWinstreakSession),
         new Zj(LC.b("Session Title Color"), this.sessionTitleColor),
         new Zj(LC.b("Session Color"), this.sessionLabelColor)
      );
      YQ var11 = var4.b(LC.b("Bedwars"), chr);
      this.bedwars.b(var11);
      YQ var12 = var4.b(LC.b("Skywars"), chs);
      this.skywars.b(var12);
      YQ var13 = var4.b(LC.b("Duels"), cht);
      this.duels.b(var13);
      this.pit.b(var4.b(LC.b("Pit"), chv));
      YQ var14 = var4.b(LC.b("Murder Mystery"), chu);
      this.murderMystery.b(var14);
      YQ var15 = var4.b(LC.b("Blitz Survival Games"), chw);
      this.hungerGames.b(var15);
      YQ var16 = var4.b(LC.b("Mega Walls"), chx);
      this.megaWalls.b(var16);
      YQ[] var17 = new YQ[]{var11, var12, var13, null, var14, var15, var16};
      int var18 = 0;

      for (auv var22 : this.chG) {
         String var23 = LC.b("Game Mode");
         Enum[] var24 = (Enum[])var22.biE().getClass().getEnumConstants();
         if (var24.length <= 1) {
            var18++;
         } else {
            String[] var25 = new String[var24.length + 1];
            int var26 = 0;

            for (Enum var30 : var24) {
               var25[var26] = var22.a(var30);
               var26++;
            }

            String var31 = LC.b("Auto");
            var25[var24.length] = var31;
            String var32 = var22.biF() ? var31 : var25[var22.biE().ordinal()];
            var17[var18].a(new Ze<>(var23, var32, var25, new aut(this, var22, var31, var25, var24)));
            var18++;
         }
      }

      this.generalLabelColor.init();
      this.numberColorText.init();
      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void reset() {
      this.generalLabelColor.setColor(-65536);
      this.sessionLabelColor.setColor(-8552966);
      this.numberColorText.setColor(-1);
      this.generalTitleColor.setColor(-65536);
      this.sessionTitleColor.setColor(-8552966);
      this.decimalAmount.setValue(1.0);
      if (this.showSession.getValue()) {
         a var1 = db.getInstance().getModProfileManager().aon();
         var1.b(this.sessionBox);
      }

      this.showSession.setValue(false);
      this.showKillStats.setValue(true);
      this.showKDR.setValue(true);
      this.showWinStats.setValue(true);
      this.showWinRatio.setValue(true);
      this.showCoins.setValue(true);
      this.showWinstreak.setValue(true);
      this.showApiKey.setValue(false);
      this.chD = null;
      this.showGeneralStats.setValue(true);
      this.showWinStatsSession.setValue(true);
      this.showWinStatsSession.setValue(true);
      this.showKillStatsSession.setValue(true);
      this.showWinStatsSession.setValue(true);
      this.showKDRSession.setValue(true);
      this.showWinRatioSession.setValue(true);
      this.showWinstreakSession.setValue(true);
      this.showGeneralTitle.setValue(true);
      this.showSessionTitle.setValue(true);
      this.separateBoxes.setValue(true);

      for (auv var4 : this.chG) {
         var4.ahU();
      }

      this.bis();
      super.reset();
   }

   public void bis() {
      for (auv var4 : this.chG) {
         var4.o(null);
         if (var4.chV.isFile() && !var4.chV.delete()) {
            LOGGER.error("Failed to delete hystats session files.");
         }
      }
   }

   public void bit() {
      this.sessionBox = new net.badlion.a.b(l.MIDDLE_RIGHT, 0.547F, 0.5F, 330.0F, 200.0F, 1920, 1080);
      this.sessionDefaultBox = (net.badlion.a.b)this.sessionBox.clone();
   }

   @Override
   protected void eF(boolean var1) {
      boolean var2 = db.getInstance().fD().isOpen();
      if (this.isEnabled() && this.chB != null) {
         boolean var3 = this.graphicModeSettings.iG().getValue();
         boolean var4 = var3 || !db.jn.Mm() || var1;
         this.chB.acc = 0;
         this.chE = 0;
         this.fd(var4);
         if (this.chD == null) {
            this.a(
               new net.badlion.clientcommon.util.cq[]{
                  new net.badlion.clientcommon.util.cq(this.caY[this.chE++], LC.b(this.chB.getApiName() + " Display")),
                  new net.badlion.clientcommon.util.cq(this.caY[this.chE++], LC.b("Waiting for data from API..."))
               }
            );
            this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
            this.fe(var4);
         } else {
            JsonElement[] var5 = new JsonElement[this.chB.biB().length];
            auD var6 = new auD(var5);
            aKv var7 = db.getInstance().getActiveModProfile().getHypixelDetector();
            aKv.b var8 = var7.bEb();
            String var9 = null;
            if (var8 != null) {
               var9 = var8.getMode();
            }

            if (var9 != null && !var9.isEmpty() && this.chB.biF()) {
               this.chB.kQ(var9);
            }

            String var10 = this.chB.getPrefix();
            String var11 = this.chB.getSuffix();
            JsonObject var12 = this.chD;
            if (this.chB instanceof auC && var12.has("pit_stats_ptl")) {
               var12 = var12.get("pit_stats_ptl").getAsJsonObject();
            }

            for (int var13 = 0; var13 < var5.length; var13++) {
               Object var14 = var12.get(this.b(var13, var10, var11));
               if (var14 == null) {
                  var14 = new JsonPrimitive(0);
               }

               var5[var13] = (JsonElement)var14;
            }

            if (this.showGeneralStats.getValue()) {
               this.chB.acc = 0;
               this.width = 0;
               this.chB.a(var6, false, this.generalLabelColor);
            } else if (var2) {
               this.a(new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.caY[this.chE++], LC.b("HyStats General Settings"))});
            }

            if (this.separateBoxes.getValue()) {
               this.fe(var4);
            }

            int var20 = this.chB.acc * 2 + 20;
            int var21 = this.width;
            this.generalDefaultBox = this.defaultBox;
            JsonObject var15 = this.chB.biD();
            if (this.chB instanceof auC) {
               if (var15 == null) {
                  if (!this.separateBoxes.getValue()) {
                     this.fe(var4);
                  }

                  return;
               }

               if (var15.has("pit_stats_ptl")) {
                  var15 = var15.get("pit_stats_ptl").getAsJsonObject();
               }
            }

            if (this.chB.biD() != null && this.showSession.getValue() && !var1) {
               JsonElement[] var16 = new JsonElement[this.chB.biB().length];
               auD var17 = new auD(var16);

               for (int var18 = 0; var18 < var16.length; var18++) {
                  Object var19 = var15.get(this.b(var18, var10, var11));
                  if (var19 == null) {
                     var19 = new JsonPrimitive(0);
                  }

                  var16[var18] = new JsonPrimitive(var6.getInt(var18) - var19.getAsInt());
               }

               if (this.showGeneralStats.getValue()) {
                  this.chB.acc += 12;
               }

               if (!(this.chB instanceof auC)) {
                  int var22 = var17.c(net.badlion.a.aum.WINSTREAK);
                  if (var22 < 0) {
                     this.chB.biD().add(this.b(net.badlion.a.aum.WINSTREAK.ordinal(), var10, var11), new JsonPrimitive(0));
                  }
               }

               if (this.separateBoxes.getValue()) {
                  this.gB(var4);
               }

               this.chB.a(var17, true, this.sessionLabelColor);
               if (this.separateBoxes.getValue()) {
                  this.gC(var4);
               }
            }

            if (!this.separateBoxes.getValue()) {
               this.fe(var4);
            }

            if (this.separateBoxes.getValue()) {
               if (this.showGeneralStats.getValue() || var2) {
                  this.aUF.c(0.0F, 0.0F, this.ayg(), var20, this.graphicModeSettings.jg());
                  this.H(0, 0, (int)(var21 * 2.1), var20);
               }
            } else {
               this.aUF.c(0.0F, 0.0F, this.ayg(), this.chB.acc * 2 + 20, this.graphicModeSettings.jg());
               this.H(0, 0, (int)(this.width * 2.1), this.chB.acc * 2 + 20);
            }
         }
      } else if (var2) {
         this.aDY();
         this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
         this.a(this.caY[0], 0, -7, net.badlion.clientcommon.util.ab.a(LC.b("Hystats:"), WY.RED));
         this.a(this.caY[1], 0, 7, net.badlion.clientcommon.util.ab.a(LC.b("No game found or disabled"), WY.RED));
         this.aDZ();
      }
   }

   public void b(auD var1, boolean var2, aCN var3) {
      this.a(var1, var2, var3, true);
   }

   public void a(auD var1, boolean var2, aCN var3, boolean var4) {
      this.a(var1, var2, var3, var4, true, true);
   }

   public void a(auD var1, boolean var2, aCN var3, boolean var4, boolean var5, boolean var6) {
      this.a(var2, var3);
      if (var5) {
         this.e(var1, var2, var3);
      }

      if (var6) {
         this.d(var1, var2, var3);
      }

      this.c(var1, var2, var3);
      if (var4 && (this.showWinstreak.getValue() && !var2 || var2 && this.showWinstreakSession.getValue())) {
         this.chB.acc += 12;
         this.a(2, LC.b("Winstreak") + ": ", var3, String.valueOf(var1.c(net.badlion.a.aum.WINSTREAK)));
      }
   }

   public void a(boolean var1, aCN var2) {
      this.chB.acc += 2;
      aCN var3 = var2;
      if (var1) {
         if (this.sessionTitleColorToggled.getValue()) {
            var3 = this.sessionTitleColor;
         }
      } else if (this.generalTitleColorToggled.getValue()) {
         var3 = this.generalTitleColor;
      }

      this.a(2.0F, this.chB.a(this.chB.biE()) + (var1 ? LC.b(" Session ") : " ") + LC.b("Stats"), var3);
   }

   public void c(auD var1, boolean var2, aCN var3) {
      if (this.showCoins.getValue() && !var2) {
         this.chB.acc += 12;
         this.a(2, LC.b("Total Coins") + ": ", var3, String.valueOf(var1.c(net.badlion.a.aum.COINS)));
      }
   }

   public void d(auD var1, boolean var2, aCN var3) {
      int var4 = var1.c(net.badlion.a.aum.LOSSES);
      int var5 = var1.c(net.badlion.a.aum.WINS);
      float var6 = (float)var5 / var4;
      if (Float.isInfinite(var6)) {
         var6 = var1.d(net.badlion.a.aum.WINS);
      }

      if (this.showWinStats.getValue() && !var2 || var2 && this.showWinStatsSession.getValue()) {
         this.chB.acc += 12;
         this.a(
            var1.c(net.badlion.a.aum.WINS),
            var6,
            LC.b("Wins") + ": ",
            " W/L: ",
            var3,
            var2 ? this.showWinRatioSession.getValue() : this.showWinRatio.getValue()
         );
      }
   }

   public void e(auD var1, boolean var2, aCN var3) {
      int var4 = var1.c(net.badlion.a.aum.DEATHS);
      float var5 = var1.d(net.badlion.a.aum.KILLS) / var4;
      if (Float.isInfinite(var5)) {
         var5 = var1.d(net.badlion.a.aum.KILLS);
      }

      if (this.showKillStats.getValue() && !var2 || var2 && this.showKillStatsSession.getValue()) {
         this.chB.acc += 12;
         this.a(var1.c(net.badlion.a.aum.KILLS), var5, LC.b("Kills") + ": ", " K/D: ", var3, var2 ? this.showKDRSession.getValue() : this.showKDR.getValue());
      }
   }

   public void gB(boolean var1) {
      this.chH = this.box;
      this.box = this.sessionBox;
      this.chI = this.defaultBox;
      this.defaultBox = this.sessionDefaultBox;
      this.fd(var1);
      this.chB.acc = 0;
      this.width = 0;
   }

   private void gC(boolean var1) {
      int var2 = this.chB.acc * 2 + 20;
      this.chC.c(0.0F, 0.0F, this.ayg(), var2, this.graphicModeSettings.jg());
      this.H(0, 0, (int)(this.width * 2.1), var2);
      this.fe(var1);
      this.box = this.chH;
      this.defaultBox = this.chI;
   }

   protected void a(int var1, String var2, aCN var3, String var4) {
      this.a((float)var1, var2, var3);
      int var5 = this.cq(var2);
      this.a((float)(var1 + var5), var4, this.numberColorText);
      this.width = Math.max(var5 + this.cq(var4), this.width);
   }

   protected float a(float var1, String var2, aCN var3) {
      float var4 = this.a(this.caY[this.chE++], var1, this.chB.acc, var2, var3);
      this.width = Math.max((int)var4, this.width);
      return var4;
   }

   protected void a(int var1, float var2, String var3, String var4, aCN var5, boolean var6) {
      this.a(var1, var2, var3, var4, 0, "", var5, var6);
   }

   protected void a(int var1, float var2, String var3, String var4, int var5, String var6, aCN var7, boolean var8) {
      int var9 = this.a(var1, var3, var7);
      if (var8) {
         this.a(this.caY[this.chE++], var9 + 2 - var5, this.chB.acc, var4, var7);
         var9 += this.cq(var4) - var5;
         String var10 = this.dx(var2) + var6;
         this.a(this.caY[this.chE++], var9 + 2, this.chB.acc, var10, this.numberColorText);
         this.width = Math.max(var9 + this.cq(var10), this.width);
      }
   }

   protected void a(int var1, int var2, String var3, String var4, aCN var5, boolean var6) {
      this.a(var1, var2, var3, var4, 0, "", var5, var6);
   }

   protected void a(int var1, int var2, String var3, String var4, int var5, String var6, aCN var7, boolean var8) {
      int var9 = this.a(var1, var3, var7);
      if (var8) {
         this.a(this.caY[this.chE++], var9 + 2 - var5, this.chB.acc, var4, var7);
         var9 += this.cq(var4) - var5;
         String var10 = var2 + var6;
         this.a(this.caY[this.chE++], var9 + 2, this.chB.acc, var10, this.numberColorText);
         this.width = Math.max(var9 + this.cq(var10), this.width);
      }
   }

   private int a(int var1, String var2, aCN var3) {
      this.a(this.caY[this.chE++], 2.0F, this.chB.acc, var2, var3);
      int var4 = this.cq(var2);
      this.a(this.caY[this.chE++], var4 + 2, this.chB.acc, String.valueOf(var1), this.numberColorText);
      var4 += this.cq(String.valueOf(var1)) + 4;
      return Math.max(this.cq(LC.b("Overall Stats")) + 28, var4);
   }

   private void biu() {
      auv var1 = this.biw();
      if (var1 != null) {
         JsonObject var2 = this.biv();
         if (var2 != null && var2.has("playerData")) {
            JsonObject var3 = var2.get("playerData").getAsJsonObject();
            if (var3 != null && var3.has("stats")) {
               JsonObject var4 = var3.get("stats").getAsJsonObject();
               if (var4 != null && var4.has(var1.getApiName())) {
                  JsonObject var5 = var4.getAsJsonObject(var1.getApiName());
                  db.minecraft.q(() -> {
                     this.chD = var5;
                     this.chB = var1;
                  });
                  this.biz();
               }
            }
         }
      }
   }

   private JsonObject biv() {
      String var1 = db.iR.toJson(new auw(db.minecraft.lT().getPlayerUUID()));
      LOGGER.info("Sending HyStats api request: {}", var1);
      String var2 = db.getInstance().getWrapper().getHypixelData(var1);
      LOGGER.info("Received HyStats api response: {}", var2);
      aux var3 = (aux)db.iR.fromJson(var2, aux.class);
      if (var3.success) {
         return var3.data;
      } else {
         LOGGER.error("Failed to get HyStats data");
         return null;
      }
   }

   protected String dx(float var1) {
      if (Float.isNaN(var1)) {
         return "0";
      } else if (this.decimalAmount.getValue() == 0.0) {
         return String.valueOf((int)var1);
      } else {
         StringBuilder var2 = new StringBuilder(String.valueOf(this.e(var1, this.decimalAmount.getValue().intValue())));
         int var3 = var2.indexOf(".");
         if (var3 == -1) {
            var3 = var2.indexOf(",");
         }

         if (var3 == -1) {
            return var2.toString();
         } else {
            int var4 = var2.length() - 1 - var3;

            for (int var5 = 0; var5 < this.decimalAmount.getValue() - var4; var5++) {
               var2.append("0");
            }

            return var2.toString();
         }
      }
   }

   public double e(double var1, int var3) {
      double var4 = Math.pow(10.0, var3);
      int var6 = (int)(var1 * var4);
      return var6 / var4;
   }

   protected int h(char var1) {
      if (this.graphicModeSettings.iG().getValue()) {
         float var2 = this.getGraphicModeSettings().js().getValue() * 11.0F;
         return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var2, var1);
      } else {
         return db.minecraft.UO().h(var1);
      }
   }

   protected int cq(String var1) {
      if (this.graphicModeSettings.iG().getValue()) {
         float var2 = this.getGraphicModeSettings().js().getValue() * 11.0F;
         return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var2, var1);
      } else {
         return db.minecraft.UO().cq(var1);
      }
   }

   private auv<?> biw() {
      aKv.b var1 = db.getInstance().getActiveModProfile().getHypixelDetector().bEb();
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.bEk();
         if (var2 == null) {
            return null;
         } else {
            var2 = var2.toLowerCase(Locale.ROOT);
            switch (var2) {
               case "bedwars":
                  return this.bedwars;
               case "skywars":
                  return this.skywars;
               case "duels":
                  return this.duels;
               case "pit":
                  return this.pit;
               case "murder_mystery":
                  return this.murderMystery;
               case "survival_games":
                  return this.hungerGames;
               case "walls3":
                  return this.megaWalls;
               default:
                  return null;
            }
         }
      }
   }

   public void bix() {
      this.gD(true);
      AtomicInteger var1 = new AtomicInteger(this.chG.length);

      for (auv var5 : this.chG) {
         db.jp.l(new auu(this, var5, var1));
      }
   }

   public void biy() {
      File[] var1 = this.chF.listFiles();
      if (var1 != null) {
         for (File var5 : var1) {
            if (var5.getName().endsWith(".json")) {
               if (!var5.renameTo(new File(this.chJ, var5.getName()))) {
                  LOGGER.error("Failed to move file " + var5.getName() + " to user directory.");
               } else {
                  LOGGER.debug("Moved file " + var5.getName() + " to user directory.");
               }
            }
         }
      }
   }

   public void biz() {
      this.gD(false);
      if (!this.chB.chV.isFile()) {
         JsonObject var1 = new JsonObject();

         for (Entry var3 : this.chD.entrySet()) {
            var1.add((String)var3.getKey(), (JsonElement)var3.getValue());
         }

         this.chB.o(this.chD);
         db.jp.l(() -> {
            try (BufferedWriter var2 = net.badlion.clientcommon.util.x.v(this.chB.chV)) {
               db.iQ.toJson(var1, var2);
            } catch (Throwable var15) {
               LOGGER.error("Failed to write session to file");
            }
         });
      }
   }

   public void gD(boolean var1) {
      if (!this.chF.exists() && !this.chF.mkdirs()) {
         LOGGER.error("Failed to make hystats directories");
      } else {
         if (!this.chJ.exists()) {
            if (!this.chJ.mkdirs()) {
               LOGGER.error("Failed to make user dir");
            } else if (var1) {
               this.biy();
            }
         }
      }
   }

   public String b(int var1, String var2, String var3) {
      String var4 = this.chB.biB()[var1];
      boolean var5 = var1 != net.badlion.a.aum.COINS.ordinal() && var1 != net.badlion.a.aum.WINSTREAK.ordinal() && this.chB.hh(var1);
      if (var1 == net.badlion.a.aum.WINSTREAK.ordinal() && this.chB instanceof aun) {
         var5 = true;
         if (var2.length() > 2) {
            var3 = "_mode_" + var2.substring(0, var2.length() - 1);
            var2 = "";
         }
      }

      if (this.chB.lastGameMode == aun.b.BRIDGE && (var1 == aun.a.KILLS.ordinal() || var1 == aun.a.DEATHS.ordinal())) {
         var2 = var2 + "bridge_";
      }

      return (var5 ? var2 : "") + var4 + (var5 ? var3 : "");
   }
}
