package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;

public class akC extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(akC.class);
   private static final Pattern brU = Pattern.compile("^.+(Healer|Tank|Mage|Archer|Berserk) Milestone .+([❶-❿]).+?([0-9,.]+)§");
   private static final Pattern brV = Pattern.compile("§7([0-9]+)/([0-9]+) Secrets");
   private static final Pattern brW = Pattern.compile(
      "^(?:§.)*\\[(?<classLetter>.)] (?<name>[\\w§]+) (?:§.)*?§(?<healthColor>.)(?<health>[\\w]+)(§r)?(?:§c❤)?(§r)?"
   );
   private static final Pattern brX = Pattern.compile("Team Deaths: (?<deaths>\\d+)");
   private static final Pattern brY = Pattern.compile(". Livid ([0-9.]+[kKM]?)❤ .");
   private static final Pattern brZ = Pattern.compile("The Catacombs\\s(\\w+)$");
   private static final Pattern bsa = Pattern.compile("Puzzles: \\((?<count>\\d+)\\)");
   private static final Pattern bsb = Pattern.compile("(?<puzzle>.+): \\[✖].*");
   private static final Pattern bsc = Pattern.compile("(?<puzzle>.+): \\[✔]");
   private static final Pattern bsd = Pattern.compile("(?<puzzle>.+): \\[✦]");
   public static final Pattern bse = Pattern.compile("(.*?) opened a WITHER door!");
   public static final Pattern bsf = Pattern.compile("PUZZLE FAIL! (.*?)\\W");
   public static final Pattern bsg = Pattern.compile(".*Oruo the Omniscient: (.*?) chose the wrong answer!.*");
   private static final Pattern bsh = Pattern.compile("A (Wither|Blood) Key was picked up!");
   private static final Pattern bsi = Pattern.compile("(\\[[\\w\\+]+\\] )?\\w+ has obtained (Wither|Blood) Key!");
   private static final Map<Integer, String> bsj = new HashMap<>();
   private static final Map<Integer, WY> bsk = new HashMap<>();
   public static final ConcurrentHashMap<Long, XX> bsl = new ConcurrentHashMap<>();
   private static final aCN bro = new aCN(-65536);
   private static final aCN brp = new aCN(-16711936);
   private final List<alA> bsm = new ArrayList<>();
   private String bsn;
   private akD bso;
   private final Map<String, akE> bsp = new HashMap<>();
   private int bsq = -1;
   private int bsr;
   private int bss;
   private int bst;
   private int bsu;
   private int bsv;
   private int bsw;
   private int totalSecrets;
   private double bsx;
   private double bsy;
   private int deaths;
   private int bsz;
   private int bsA;
   private alw bsB = null;
   private final akV bsC = new akV();
   private akB bsD;
   private boolean bsE;
   private long bsF = -1L;
   private long bsG = -1L;
   private long bsH = -1L;
   private long bsI = -1L;
   private int witherDoorsOpened = 0;
   private long bsJ = 0L;
   private long bsK = 0L;
   private int bsL = 0;
   private int puzzleFails = 0;
   private int bsM = 0;
   private int bsN = 0;
   private double coinsSpent = 0.0;
   private boolean bsO = false;
   private long bsP = 0L;
   private long bsQ = 0L;
   private boolean bsR = false;
   private long bsS = -1L;
   private boolean bsT = false;
   private boolean bsU;
   public boolean bsV = false;
   public final akM bsW = new akM();
   private UP bsX = null;
   private aCN bsY = null;
   private String bsZ = null;
   private boolean bta = false;
   private Vector3d btb = null;
   private int btc = 0;
   private int btd = 0;
   private String bte = null;
   private boolean btf;
   @aiG
   private final ajZ.a btg = new ajZ.a()
      .aHW()
      .b(Pattern.compile("Party Finder > ([a-zA-Z_0-9]+) joined the dungeon group! \\([a-zA-Z]+ Level [0-9]+\\)"))
      .a(() -> aiP.getSkyblockAddons().dungeonPartyMembersStats.isTrue())
      .a((var1, var2) -> {
         if (var1.bqz.startsWith("Party Finder")) {
            String var3 = var2.group(1);
            String[] var4 = var1.qE.ajq().split(" ");
            this.G(var3, var4.length > 3 ? var4[3] : null);
         }
      });
   @aiG
   private final ajZ.a bth = new ajZ.a()
      .aHW()
      .b(Pattern.compile(" ❣ (?<revivedPlayer>\\w+) was revived(?: by (?<reviver>\\w+))*!"))
      .a(akb.bqE)
      .a((var1, var2) -> {
         String var3 = var2.group("revivedPlayer");
         Yc var4 = db.minecraft.kA();
         UP var5 = var4.eU(var3);
         if (var5 == db.minecraft.UP()) {
            this.bsQ = System.currentTimeMillis();
         }

         ais var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var6.itemPickupLog.isTrue()) {
            ais.bhb.aFT();
         }
      });
   @aiG
   private final ajZ.a bti = new ajZ.a().aHW().a(ake.EQUALS, "That chest is locked!").a((var0, var1) -> amc.aMr());

   @aiG
   private void f(eO var1) {
      ais var2 = aiP.getSkyblockAddons();
      if (asw.isInDungeon()) {
         Xl var3 = var1.kE();
         String var4 = var3.ajq();
         String var5 = var3.ajo();
         Matcher var6 = bse.matcher(var5);
         if (var4.contains("§8§lWITHER") && var6.matches()) {
            UP var7 = db.minecraft.kA().eU(var6.group(1));
            this.k(var7);
         }

         Matcher var17 = bsf.matcher(var5);
         boolean var8 = var17.matches();
         if (var4.contains("§c§lPUZZLE FAIL!") && var8) {
            UP var18 = db.minecraft.kA().eU(var17.group(1));
            this.l(var18);
         } else if (var5.startsWith("[STATUE] Oruo the Omniscient:") && var5.contains("I shall never forget this moment of misrememberance")) {
            Matcher var9 = bsg.matcher(var5);
            if (var9.matches()) {
               UP var10 = db.minecraft.kA().eU(var9.group(1));
               this.l(var10);
            }
         }

         if (var4.contains("§lBLOOD DOOR") && var5.equals("The BLOOD DOOR has been opened!")) {
            this.aIY();
         }

         if (var5.equals("[BOSS] The Watcher: That will be enough for now.")) {
            this.aJA().ifPresent(alw::aKW);
         }

         Matcher var19 = bsh.matcher(var5);
         if (var19.matches()) {
            this.aIZ();
         }

         var19 = bsi.matcher(var5);
         if (var19.matches()) {
            this.aIZ();
         }

         String var21 = WY.getTextWithoutFormattingCodes(var5);
         if (var21.trim().equals("> EXTRA STATS <")) {
            this.aJA().ifPresent(alw::aKY);
         }

         if (var21.trim().equals("[NPC] Mort: Here, I found this map when I first entered the dungeon.")) {
            this.aJA().ifPresent(alw::aLd);
         }

         if (var5.toLowerCase(Locale.ROOT).startsWith("[BOSS] The Watcher: You have proven yourself. You may pass.".toLowerCase(Locale.ROOT))) {
            this.J(System.currentTimeMillis());
         }

         akB var11 = this.aJe();
         if (var11 != null) {
            String var12 = var11.getBossRoomEnterMessage().toLowerCase(Locale.ROOT);
            if (!var12.isEmpty() && WY.getTextWithoutFormattingCodes(var5).toLowerCase(Locale.ROOT).startsWith(var12)) {
               this.aJi();
            } else {
               List var13 = var11.getBossCompletedMessage();
               if (this.aJy() && var11.getMasterBossCompletedMessage() != null) {
                  var13 = var11.getMasterBossCompletedMessage();
               }

               for (String var15 : var13) {
                  if (!var15.isEmpty()) {
                     String var16 = WY.getTextWithoutFormattingCodes(var5).toLowerCase(Locale.ROOT);
                     if (!var16.startsWith("[boss] ")) {
                        if (var16.startsWith(var15.toLowerCase(Locale.ROOT)) || var16.startsWith("[crowd]") && var16.contains(var15.toLowerCase(Locale.ROOT))) {
                           this.aJk();
                           break;
                        }
                     } else if (var16.contains(var15.toLowerCase(Locale.ROOT))) {
                        this.aJk();
                        break;
                     }
                  }
               }
            }
         }

         if (var2.showDungeonMilestoneDisplay.isTrue()) {
            akD var22 = this.ht(var4);
            if (var22 != null) {
               this.a(var22);
            }
         }
      }
   }

   @aiK(
      aDT = 5
   )
   private void tick() {
      UP var1 = db.minecraft.UP();
      aKv.b var2 = db.getInstance().getActiveModProfile().getHypixelDetector().bEb();
      boolean var3 = this.bsD != null;
      if (var3 && this.bsB == null) {
         this.bsB = new alw(this.bsD, true);
         if (var2 != null && "SKYBLOCK".equals(var2.bEk())) {
            this.bte = var2.getServer();
            aCG var4 = new aCG(var2.getServer());
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("BETTERMAP_JOINED_SERVER", var4);
         }
      }

      if (var3 && var2 != null && !Objects.equals(this.bte, var2.getServer())) {
         this.bte = var2.getServer();
         if ("SKYBLOCK".equals(var2.bEk())) {
            aCG var19 = new aCG(var2.getServer());
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("BETTERMAP_JOINED_SERVER", var19);
         } else {
            aCH var20 = new aCH();
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("BETTERMAP_LEFT_SERVER", var20);
         }
      }

      if (!var3 && this.bsB != null) {
         this.bsB.destroy();
         this.bsB = null;
         this.bte = null;
         aCH var21 = new aCH();
         net.badlion.clientcommon.mods.misc.skyblockaddons.manager.h.g("BETTERMAP_LEFT_SERVER", var21);
      }

      boolean var22 = false;
      if (var1 != null) {
         boolean var5 = false;

         for (String var7 : var1.YV().agj()) {
            if (var7.contains("livid")) {
               var5 = true;
               break;
            }
         }

         this.bta = var5;
         if (var5) {
            XX var23 = var1.kA().k(db.minecraft.Vr().T(5, 108, 30));
            int var24 = var23.amg();
            if (var24 != -1) {
               String var8 = bsj.get(var24);
               if (var8 != null) {
                  var8 = var8 + " Livid";
                  boolean var9 = false;

                  for (String var11 : var1.YV().agj()) {
                     if (var11.contains("(M5)")) {
                        var9 = true;
                        break;
                     }
                  }

                  for (UP var27 : var1.kA().ang()) {
                     if (var27.getName().equals(var8)) {
                        WY var12 = bsk.get(var24);
                        this.bsX = var27;
                        this.bsY = var12.getModColor().brk();
                        this.bsY.dL(1.0F);
                        ais var13 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                        if (var13.lividTrackerOverwriteColor.isTrue()) {
                           this.bsY = var13.lividTrackerOverwriteColorColor;
                        }

                        this.bsZ = var9 ? "600M" : "7M";
                        var22 = true;
                        List var14 = var1.kA().e(var27.lO() - 1.0, var27.lP() - 1.0, var27.lQ() - 1.0, var27.lO() + 1.0, var27.lP() + 3.0, var27.lQ() + 1.0);
                        if (var14.isEmpty() && this.btb != null) {
                           var14 = var1.kA().e(this.btb.x - 5.0, this.btb.y - 5.0, this.btb.z - 5.0, this.btb.x + 5.0, this.btb.y + 5.0, this.btb.z + 5.0);
                        }

                        for (UI var16 : var14) {
                           if (var16.WL() && var16.WM()) {
                              String var17 = var16.WN();
                              if (var17.contains("Livid") && var17.startsWith(var12.toString())) {
                                 Matcher var18 = brY.matcher(WY.getTextWithoutFormattingCodes(var17));
                                 if (var18.matches()) {
                                    this.bsZ = var18.group(1);
                                    if (!this.bsZ.equals("0")) {
                                       this.btb = new Vector3d(var16.lO(), var16.lP(), var16.lQ());
                                    }
                                 }
                              }
                           }
                        }
                        break;
                     }
                  }
               }
            }
         }
      } else {
         this.bta = false;
      }

      if (!var22) {
         this.bsX = null;
         this.bsY = null;
      }

      this.aJA().ifPresent(alw::aKK);
   }

   @aiG
   private void h(fT var1) {
      this.aJA().ifPresent(alw::KO);
   }

   @aiG
   private void b(fo var1) {
      if (var1.lb() && this.bsB != null) {
         this.bsB.destroy();
         this.bsB = null;
      }

      amc.d(var1);
   }

   @aiG
   private void i(fT var1) {
      if (asw.isInDungeon()) {
         UP var2 = db.minecraft.UP();
         boolean var3 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
         if (var2 != null) {
            Wy var4 = var2.YV();
            Wx var5 = var4.dr(1);
            if (var5 != null) {
               for (Ww var8 : var4.a(var5)) {
                  String var9 = var8.getPlayerName();
                  if (var9 != null && !var9.startsWith("#")) {
                     Wz var10 = var4.eq(var9);
                     String var11 = WY.getTextWithoutFormattingCodes(var10 == null ? var9 : var10.bd(var3 ? "" : var8.agh()));
                     if (var11.contains("Time Elapsed: ")) {
                        this.hv(var11);
                     }
                  }
               }
            }
         }
      }
   }

   public int aIE() {
      return this.bsX == null ? -1 : this.bsX.Wy();
   }

   public int aIF() {
      return this.bsY == null ? -1 : this.bsY.brc() & 16777215;
   }

   public String aIG() {
      return this.bsZ;
   }

   public boolean aIH() {
      return this.bta;
   }

   public void aII() {
      this.bsF = -1L;
      this.bsG = -1L;
      this.bsH = -1L;
      this.bsI = -1L;
      this.bsS = -1L;
      this.bsR = false;
      this.witherDoorsOpened = 0;
      this.bsT = false;
      if (this.bsJ > 0L && this.bsD != null) {
         akG.a var1 = asf.aRT().aRO().a(this.bsD);
         var1.K(var1.aJM() + this.bsJ);
         ais.bhq.save();
         if (asf.bas()) {
            akG.a var2 = asf.aRT().fJ(true).a(this.bsD);
            var2.K(var2.aJM() + this.bsJ);
         }
      }

      this.bsD = null;
      this.bsE = false;
      this.bsJ = 0L;
      this.bsK = 0L;
      this.bsL = 0;
      this.puzzleFails = 0;
      this.bsM = 0;
      this.bsN = 0;
      this.bsm.clear();
      this.coinsSpent = 0.0;
      this.bsv = 0;
      this.bsw = 0;
      this.totalSecrets = 0;
      this.bsx = 0.0;
      this.bsy = 0.0;
      this.bss = 0;
      this.bst = 0;
      this.bsu = 0;
      this.btc = 0;
      this.bsV = false;
      this.btd = 0;
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDi().aXm();
      this.aEO();
   }

   public void aEO() {
      this.bso = null;
      this.bsp.clear();
      this.deaths = 0;
      this.bsz = 0;
      this.bsA = 0;
      this.btd = 0;
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCN().aTk();
   }

   public akE hs(String var1) {
      return this.bsp.get(var1);
   }

   public akD ht(String var1) {
      Matcher var2 = brU.matcher(var1);
      if (!var2.lookingAt()) {
         return null;
      } else {
         akA var3 = akA.fromDisplayName(var2.group(1));
         return new akD(var3, var2.group(2), var2.group(3).replaceAll("[,.]", ""));
      }
   }

   public void hu(String var1) {
      String var2 = var1.split(" ")[1];

      try {
         this.bsy = Integer.parseInt(var2) / 100.0;
      } catch (NumberFormatException var4) {
      }
   }

   public void hv(String var1) {
      if (var1.contains(": ")) {
         String[] var2 = var1.split(": ");
         if (var2.length == 1) {
            return;
         }

         String var3 = var2[1];
         long var4 = 0L;
         if (!var3.contains(" ")) {
            if (var3.endsWith("s") && !this.bsR) {
               int var15 = Integer.parseInt(var3.replaceAll("[^\\d]", ""));
               var4 += 1000L * var15;
               this.a(true, System.currentTimeMillis() - var4);
            }

            return;
         }

         String[] var6 = var3.split(" ");

         for (String var10 : var6) {
            int var11;
            try {
               var11 = Integer.parseInt(var10.replaceAll("[^\\d]", ""));
            } catch (NumberFormatException var13) {
               continue;
            }

            if (var10.endsWith("h")) {
               var4 += 3600000L * var11;
            } else if (var10.endsWith("m")) {
               var4 += 60000L * var11;
            } else if (var10.endsWith("s")) {
               var4 += 1000L * var11;
            }
         }

         this.bsK = var4;
         if (var4 >= 0L && !this.bsR) {
            this.a(true, System.currentTimeMillis() - var4);
         }
      }
   }

   public void hw(String var1) {
      Matcher var2 = brZ.matcher(var1);
      if (!var2.lookingAt()) {
         this.bsD = null;
      }

      try {
         String var3 = var2.group(1);
         if (var3 != null) {
            akB var4;
            if (var3.equals("E")) {
               var4 = akB.FLOOR_0;
            } else {
               var4 = akB.valueOf(Integer.parseInt(var3.replaceAll("[^\\d.]", "")));
            }

            if (var4 != null) {
               this.bsD = var4;
               this.bsE = var3.startsWith("M");
               if (!this.bsU && asw.isInDungeon()) {
                  this.bsU = true;
                  this.aIO();
                  db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCR().b(var4);
               }
            } else {
               this.bsD = null;
            }
         } else {
            this.bsD = null;
         }
      } catch (Exception var5) {
         this.bsD = null;
      }
   }

   public String hx(String var1) {
      Matcher var2 = brV.matcher(var1);
      return !var2.find() ? var1 : var2.replaceAll("");
   }

   public void hy(String var1) {
      Matcher var2 = brV.matcher(var1);
      if (!var2.find()) {
         this.bsq = -1;
      } else {
         this.bsq = Integer.parseInt(var2.group(1));
         this.bsr = Integer.parseInt(var2.group(2));
      }
   }

   public void hz(String var1) {
      Matcher var2 = brW.matcher(var1);
      if (var2.matches()) {
         String var3 = WY.getTextWithoutFormattingCodes(var2.group("name"));
         if (var3.equals(db.minecraft.UP().getName())) {
            return;
         }

         akA var4 = akA.fromFirstLetter(var2.group("classLetter").charAt(0));
         WY var5 = WY.getValueByCode(var2.group("healthColor").charAt(0));
         String var6 = var2.group("health");
         int var7;
         if (var6.equals("DEAD")) {
            var7 = 0;
         } else {
            var7 = Integer.parseInt(var6);
         }

         for (akE var9 : this.bsp.values()) {
            if (var9.getName().startsWith(var3)) {
               var9.I(var5);
               if (var9.aEw() > 0 && var7 == 0) {
                  this.aIL();
               }

               var9.fv(var7);
               return;
            }
         }

         for (VH var12 : db.minecraft.UY().acT()) {
            String var10 = var12.getName();
            if (var10.startsWith(var3)) {
               this.bsp.put(var10, new akE(var10, var4, var5, var7));
            }
         }
      }
   }

   public int aIJ() {
      return !this.btf && this.aIN() && this.bsA > 0 ? this.bsA : Math.max(this.deaths, this.bsz);
   }

   public void aIK() {
      this.deaths++;
   }

   public void aIL() {
      this.bsz++;
   }

   @aiK(
      aDT = 20
   )
   private void aIM() {
      if (aiP.getSkyblockAddons().dungeonDeathCounter.isEnabled() && asw.isInDungeon() && this.aIN()) {
         VF var1 = db.minecraft.UY();
         if (var1 != null) {
            VH var2 = var1.eb("!B-f");
            if (var2 != null) {
               Xl var3 = var2.YU();
               if (var3 != null) {
                  String var4 = WY.getTextWithoutFormattingCodes(var3.ajq());
                  Matcher var5 = brX.matcher(var4);
                  if (var5.matches()) {
                     this.bsA = Integer.parseInt(var5.group("deaths"));
                  }
               }
            }
         }
      }
   }

   public boolean aIN() {
      VF var1 = db.minecraft.UY();
      if (var1 == null) {
         return false;
      } else {
         int var2 = 0;

         for (VH var4 : var1.acT()) {
            if (var4.getName().startsWith("!")) {
               return true;
            }

            if (++var2 >= 10) {
               break;
            }
         }

         return false;
      }
   }

   public void aIO() {
      if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonBlockColors.isTrue()) {
         db.minecraft.Vg();
         bsl.clear();
      }
   }

   private void aIP() {
      if (this.bsB != null) {
         VF var1 = db.minecraft.UY();
         List var2 = var1 == null ? Collections.emptyList() : var1.acU();
         int var3 = 0;
         int var4 = 0;
         int var5 = 0;
         this.bsO = false;

         for (VH var7 : var2) {
            if (var7 != null) {
               Xl var8 = var7.YU();
               if (var8 != null && var8.ajt() != null) {
                  String var9 = var8.ajo();
                  if (var9 != null) {
                     var9 = var9.trim();
                     if (var9.startsWith("Crypts: ")) {
                        this.bsv = Integer.parseInt(var9.split(": ")[1]);
                     } else if (var9.startsWith("Opened Rooms: ")) {
                        this.bss = Integer.parseInt(var9.split(": ")[1]);
                     } else if (var9.startsWith("Completed Rooms: ")) {
                        this.bst = Integer.parseInt(var9.split(": ")[1]);
                        if (this.bsy > 0.0) {
                           this.bsu = (int)Math.round(this.bst / (this.bsy * 100.0) * 100.0);
                        }
                     } else if (var9.startsWith("Secrets Found: ")) {
                        String var10 = var9.split(": ")[1];
                        if (var10.contains("%")) {
                           double var11 = Double.parseDouble(var10.substring(0, var10.length() - 1));
                           this.bsx = var11;
                           if (var11 > 0.0) {
                              this.totalSecrets = (int)Math.round(this.bsw / var11 * 100.0);
                           }
                        } else {
                           this.bsw = Integer.parseInt(var9.split(": ")[1]);
                        }
                     }

                     Matcher var17 = bsb.matcher(var9.trim());
                     int var18 = var3 + var4 + var5;
                     if (var17.matches()) {
                        if (this.bsm.size() <= var18) {
                           this.bsm.add(new alA(this.bsB, var17.group("puzzle"), alE.FAILED));
                        } else {
                           alA var12 = this.bsm.get(var18);
                           var12.a(var17.group("puzzle"), alE.FAILED);
                        }

                        var3++;
                     } else {
                        Matcher var19 = bsc.matcher(var9.trim());
                        if (var19.matches()) {
                           if (this.bsm.size() <= var18) {
                              this.bsm.add(new alA(this.bsB, var19.group("puzzle"), alE.COMPLETED));
                           } else {
                              alA var13 = this.bsm.get(var18);
                              var13.a(var19.group("puzzle"), alE.COMPLETED);
                           }

                           var4++;
                        } else {
                           Matcher var20 = bsd.matcher(var9.trim());
                           if (var20.matches()) {
                              if (this.bsm.size() <= var18) {
                                 this.bsm.add(new alA(this.bsB, var20.group("puzzle"), alE.OPENED));
                              } else {
                                 alA var14 = this.bsm.get(var18);
                                 var14.a(var20.group("puzzle"), alE.OPENED);
                              }

                              var5++;
                              if (var9.contains("Higher Or Lower")) {
                                 this.bsO = true;
                              }
                           } else {
                              Matcher var21 = bsa.matcher(var9);
                              if (var21.matches()) {
                                 String var15 = var21.group(1);
                                 this.bsL = var15 == null ? 0 : Integer.parseInt(var15.trim());
                              } else {
                                 Matcher var22 = brX.matcher(var9);
                                 if (var22.matches()) {
                                    this.bsA = Integer.parseInt(var22.group("deaths"));
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         this.puzzleFails = var3;
         this.bsM = var4;
         this.bsN = var5;
      }
   }

   public Map<String, akE> aIQ() {
      return this.bsp;
   }

   public int aIR() {
      return this.bsq;
   }

   public int aIS() {
      return this.bsr;
   }

   public int aIT() {
      return this.bsw;
   }

   public int aIU() {
      return this.totalSecrets;
   }

   public double aIV() {
      return this.bsx;
   }

   public double aIW() {
      return this.bsy;
   }

   public akD aIX() {
      return this.bso;
   }

   public void a(UP var1, String var2) {
      this.bsP = System.currentTimeMillis();
      if (var1 != null && var1.lb()) {
         asf.aRT().aRO().aJK();
         ais.bhq.save();
         if (asf.bas()) {
            asf.aRT().fJ(true).aJK();
         }
      }

      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var3.itemPickupLog.isTrue() && db.minecraft.UP().equals(var1) && asw.isInDungeon()) {
         ais.bhb.aFT();
      }

      if (asw.isInDungeon()) {
         String var4 = var1.getName();
         akE var5 = this.hs(var4);
         if (var5 != null) {
            if (var2.equals("disconnected") && var5.aJF()) {
               return;
            }

            this.aIK();
         } else if (var1.lb()) {
            if (var2.equals("disconnected") && var1.YL()) {
               return;
            }

            this.aIK();
         } else {
            LOGGER.warn("Could not record death for " + var4 + ". This dungeon player isn't in the registry.");
         }
      }
   }

   public void k(UP var1) {
      this.witherDoorsOpened++;
      this.btd--;
      if (var1 != null && var1.lb()) {
         asf.aRT().aRO().aJG();
         ais.bhq.save();
         if (asf.bas()) {
            asf.aRT().fJ(true).aJG();
         }
      }
   }

   public void aIY() {
      this.bsF = System.currentTimeMillis();
      this.btd--;
      asf.aRT().aRO().aJI();
      ais.bhq.save();
      if (asf.bas()) {
         asf.aRT().fJ(true).aJI();
      }

      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCR().aXA();
   }

   public void aIZ() {
      this.btd++;
   }

   public void l(UP var1) {
      if (var1 != null && var1.lb()) {
         asf.aRT().aRO().aJL();
         ais.bhq.save();
         if (asf.bas()) {
            asf.aRT().fJ(true).aJL();
         }
      }
   }

   @aiK(
      aDT = 20
   )
   private void aJa() {
      this.aIP();
      this.btc++;
      if (this.btc > 60) {
         this.btc = 1;
      }

      if (this.isStarted() && !this.aJt()) {
         this.bsJ += 1000L;
      }

      boolean var1 = false;
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         Vg var3 = var2.YF().cJ(0);
         var1 = !var3.isEmpty() && WY.getTextWithoutFormattingCodes(var3.getDisplayName()).startsWith("Haunt");
      }

      this.btf = var1;
   }

   public void a(akD var1) {
      this.bso = var1;
   }

   public void hA(String var1) {
      this.bsn = var1;
   }

   public String aJb() {
      return this.bsn;
   }

   public long aJc() {
      return this.bsP;
   }

   public long aJd() {
      return this.bsQ;
   }

   public akB aJe() {
      return this.bsD;
   }

   public long aJf() {
      return this.bsF;
   }

   public long aJg() {
      return this.bsG;
   }

   public void J(long var1) {
      this.bsG = var1;
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCR().aXB();
   }

   public long aJh() {
      return this.bsH;
   }

   private void aJi() {
      this.bsH = System.currentTimeMillis();
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCR().aXC();
   }

   public long aJj() {
      return this.bsI;
   }

   private void aJk() {
      this.bsI = System.currentTimeMillis();
      this.bsT = true;
      this.aJA().ifPresent(alw::aKY);
   }

   public long aJl() {
      return this.bsJ;
   }

   public long aJm() {
      return this.bsK;
   }

   public int aJn() {
      return this.witherDoorsOpened;
   }

   public int aJo() {
      return this.puzzleFails;
   }

   public int aJp() {
      return this.bsM;
   }

   public int fm(boolean var1) {
      int var2 = 0;
      if (this.bsV && this.bsO && var1) {
         var2++;
      }

      return this.bsN + var2;
   }

   public int aJq() {
      return this.bsL;
   }

   public double aJr() {
      return this.coinsSpent;
   }

   public void I(double var1) {
      this.coinsSpent = var1;
   }

   public void a(boolean var1, long var2) {
      this.bsR = var1;
      this.bsS = var2;
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCR().aXy();
   }

   public boolean isStarted() {
      return this.bsR;
   }

   public long aJs() {
      return this.bsS;
   }

   public boolean aJt() {
      return this.bsT;
   }

   public boolean aJu() {
      return this.bsU;
   }

   public void fn(boolean var1) {
      this.bsU = var1;
   }

   public int aJv() {
      return this.bsv;
   }

   public int aJw() {
      return this.bss;
   }

   public int fo(boolean var1) {
      int var2 = this.bst;
      if (var1) {
         var2 += 2;
         if (this.bsG != -1L) {
            var2--;
         }

         if (this.bsH != -1L) {
            var2--;
         }

         if (var2 > this.bsu) {
            return this.bsu;
         }
      }

      return var2;
   }

   public int aJx() {
      return this.bsu;
   }

   public boolean aJy() {
      return this.bsE;
   }

   public static Map<Long, XX> aJz() {
      return bsl;
   }

   public Optional<alw> aJA() {
      return Optional.ofNullable(this.bsB);
   }

   public void a(double var1, double var3, double var5, double var7, double var9, int var11) {
      if (this.bsB != null) {
         alj var12 = db.getInstance().getActiveModProfile().getSkyblockAddons().aCJ().fx(var11);
         var12.tickColors();
         this.bsC.a(var12, this.bsB, var1, var3, var5 / 100.0, var7, var9);
      }
   }

   public void a(double var1, double var3, double var5, double var7, double var9, int var11, int var12) {
      if (this.bsB != null) {
         alj var13 = db.getInstance().getActiveModProfile().getSkyblockAddons().aCJ().fx(var12);
         this.bsC.a(var13, this.bsB, var1, var3, var5 / 100.0, var7, var9, var11);
      }
   }

   @aiG
   private void c(fY var1) {
      float var2 = db.minecraft.UR().ake();
      this.cY(var2);
      if (this.bsB != null && asw.isInDungeon()) {
         if (!db.getInstance().getActiveModProfile().getSkyblockAddons().aCJ().boxWitherDoors.isFalse()) {
            if (this.aJf() <= 0L) {
               for (alG var4 : this.bsB.aKN()) {
                  byte var6 = 69;
                  int var5;
                  int var7;
                  if (var4.aLB().aMc() == var4.aLC().aMc()) {
                     var5 = (int)(var4.aLB().aMa() + 14.0);
                     var7 = (int)(var4.aLB().aMb() + 30.0);
                  } else {
                     var5 = (int)(var4.aLB().aMa() + 30.0);
                     var7 = (int)(var4.aLB().aMb() + 14.0);
                  }

                  net.badlion.clientcommon.util.ci.a(var5, var6, var7, 3.0, 4.0, 3.0, this.btd >= 1 ? brp : bro, false, 2.0F, false, var2);
               }
            }
         }
      }
   }

   public void cY(float var1) {
      if (this.bsX != null) {
         boolean var2 = true;
         if (db.iV.isPresent()) {
            WE var3 = db.iV.get().Wg();
            if (var3.aic() || var3.aif() || var3.aie()) {
               var2 = false;
            }
         }

         if (!var2) {
            net.badlion.clientcommon.util.ci.a(this.bsX, 1.0, 2.0, this.bsY, false, false, var1);
         }
      }
   }

   public void aJB() {
      this.bsV = true;
      if (this.bsB != null) {
         this.bsB.aLa();
      }
   }

   public akV aJC() {
      return this.bsC;
   }

   private void a(aIQ.a var1, List<Xl> var2) {
      if (var1 != null && var1.name != null) {
         Xl var3 = net.badlion.clientcommon.util.ab.mp(var1.name);
         if (var1.lore != null) {
            Xl var4 = net.badlion.clientcommon.util.ab.a(
               net.badlion.clientcommon.util.ab.bAZ(), net.badlion.clientcommon.util.ab.mr(var1.name), net.badlion.clientcommon.util.ab.aO(var1.lore)
            );
            var3.b(UW.a.SHOW_TEXT, var4);
         }

         var2.add(var3);
      } else {
         var2.add(net.badlion.clientcommon.util.ab.mp(LC.b("None")));
      }
   }

   private void G(String var1, String var2) {
      db.jp
         .l(
            () -> {
               Optional var3 = net.badlion.clientcommon.util.bq.mz(var1);
               var3.ifPresent(
                  var3x -> {
                     UUID var4 = (UUID)var3x.getB();
                     LOGGER.debug("Checking Dungeons profile for player: " + var4);
                     aIP var5 = new aIP();
                     var5.uuid = var4;
                     String var6 = db.iR.toJson(var5);
                     LOGGER.debug("Checking Dungeons profile request : '" + var6 + "'");
                     String var7 = db.getInstance().getWrapper().getHypixelData(var6);
                     LOGGER.debug("Checking Dungeons profile response : '" + var7 + "'");
                     aIQ var8 = (aIQ)db.iR.fromJson(var7, aIQ.class);
                     if (var8.success) {
                        UP var9 = db.minecraft.UP();
                        if (var9 != null) {
                           String var10 = "";
                           if (var2 != null && var2.length() > 4 && var2.charAt(0) == 167) {
                              int var11 = var2.indexOf(var1);
                              if (var11 != -1) {
                                 var10 = var2.substring(0, var11);
                              }
                           }

                           aIQ.a var30 = var8.data.currentArmor.size() < 4 ? null : var8.data.currentArmor.get(3);
                           aIQ.a var12 = var8.data.currentArmor.size() < 3 ? null : var8.data.currentArmor.get(2);
                           aIQ.a var13 = var8.data.currentArmor.size() < 2 ? null : var8.data.currentArmor.get(1);
                           aIQ.a var14 = var8.data.currentArmor.isEmpty() ? null : var8.data.currentArmor.get(0);
                           ArrayList var15 = new ArrayList();
                           Xl var16 = net.badlion.clientcommon.util.ab.mp("------------------------------").a(WY.RED, 16);
                           var15.add(var16);
                           Xl var17 = WY.getComponentWithFormattingCodesFromParagraph(WY.AQUA + LC.b("Data For: {0}", var10 + var1));
                           var15.add(var17);
                           Xl var18 = net.badlion.clientcommon.util.ab.a(LC.b("Cata Level: {0}", String.valueOf(var8.data.currentLevel)), WY.GREEN);
                           var15.add(var18);
                           Xl var19 = net.badlion.clientcommon.util.ab.a(LC.b("Total Secrets Found: {0}", String.valueOf(var8.data.totalSecrets)), WY.GREEN);
                           var15.add(var19);
                           var15.add(net.badlion.clientcommon.util.ab.mp(" "));
                           this.a(var30, var15);
                           this.a(var12, var15);
                           this.a(var13, var15);
                           this.a(var14, var15);
                           Xl var20 = net.badlion.clientcommon.util.ab.mr(
                              WY.LIGHT_PURPLE
                                 + (var8.data.hasWitherSword ? var8.data.witherSword + ": " + WY.GREEN + "✓" : LC.b("Hyperion: {0}", WY.RED + "✖"))
                           );
                           if (!var8.data.witherSwordLore.isEmpty()) {
                              Xl var21 = net.badlion.clientcommon.util.ab.a(
                                 net.badlion.clientcommon.util.ab.bAZ(), net.badlion.clientcommon.util.ab.aO(var8.data.witherSwordLore)
                              );
                              var20.b(UW.a.SHOW_TEXT, var21);
                           }

                           var15.add(var20);
                           Xl var31 = net.badlion.clientcommon.util.ab.mr(
                              WY.LIGHT_PURPLE + LC.b("Juju Shortbow: {0}", var8.data.hasJuju ? WY.GREEN + "✓" : WY.RED + "✖")
                           );
                           if (!var8.data.jujuLore.isEmpty()) {
                              Xl var22 = net.badlion.clientcommon.util.ab.a(
                                 net.badlion.clientcommon.util.ab.bAZ(), net.badlion.clientcommon.util.ab.aO(var8.data.jujuLore)
                              );
                              var31.b(UW.a.SHOW_TEXT, var22);
                           }

                           var15.add(var31);
                           Xl var32 = net.badlion.clientcommon.util.ab.mr(
                              WY.LIGHT_PURPLE + LC.b("Terminator Bow: {0}", var8.data.hasTerminator ? WY.GREEN + "✓" : WY.RED + "✖")
                           );
                           if (!var8.data.terminatorLore.isEmpty()) {
                              Xl var23 = net.badlion.clientcommon.util.ab.a(
                                 net.badlion.clientcommon.util.ab.bAZ(), net.badlion.clientcommon.util.ab.aO(var8.data.terminatorLore)
                              );
                              var32.b(UW.a.SHOW_TEXT, var23);
                           }

                           var15.add(var32);
                           var15.add(net.badlion.clientcommon.util.ab.mp(" "));
                           StringBuilder var33 = new StringBuilder();
                           StringBuilder var24 = new StringBuilder();

                           for (int var25 = 0; var25 < 15; var25++) {
                              String var26 = var25 < 8 ? String.valueOf(var25) : "M" + (var25 - 7);
                              Double var27 = var8.data.floorCompletions.get(var26);
                              Double var28 = var8.data.fastestTimes.get(var26);
                              if (var25 != 0) {
                                 var33.append("\n");
                                 var24.append("\n");
                              }

                              if (var25 == 8) {
                                 var33.append("\n");
                                 var24.append("\n");
                              }

                              String var29 = var25 == 0 ? LC.b("Entrance Floor") : LC.b("Floor {0}", var26);
                              var33.append(var29).append(": ").append(var27 == null ? "0" : String.valueOf(XG.w(var27)));
                              var24.append(var29).append(": ").append(var28 == null ? "N/A" : net.badlion.clientcommon.util.ct.formatTime(var28.longValue()));
                           }

                           Xl var34 = net.badlion.clientcommon.util.ab.mp(LC.b("Floor Completions: {0}(Hover)", WY.GRAY));
                           var34.c(var34.ajw().f(WY.AQUA).c(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(var33.toString())));
                           var15.add(var34);
                           Xl var35 = net.badlion.clientcommon.util.ab.mp(LC.b("Fastest {0}S+ {1}Completions: {2}(Hover)", WY.GOLD, WY.AQUA, WY.GRAY));
                           var35.c(var35.ajw().f(WY.AQUA).c(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(var24.toString())));
                           var15.add(var35);
                           Xl var36 = net.badlion.clientcommon.util.ab.mp("[CLICK HERE TO REMOVE FROM PARTY]");
                           Xl var37 = net.badlion.clientcommon.util.ab.a("/p kick " + var1, WY.RED);
                           var36.c(var36.ajw().f(WY.RED).c(UW.a.SHOW_TEXT, var37).c(UV.a.RUN_COMMAND, "/p kick " + var1));
                           var15.add(var36);
                           var15.add(net.badlion.clientcommon.util.ab.mp(WY.RED.toString() + WY.STRIKETHROUGH + "------------------------------"));
                           db.minecraft.q(() -> {
                              for (Xl var3xx : var15) {
                                 var9.f(var3xx);
                              }
                           });
                        }
                     }
                  }
               );
            }
         );
   }

   static {
      bsj.put(0, "Vendetta");
      bsj.put(2, "Crossed");
      bsj.put(14, "Hockey");
      bsj.put(7, "Doctor");
      bsj.put(13, "Frog");
      bsj.put(5, "Smile");
      bsj.put(11, "Scream");
      bsj.put(10, "Purple");
      bsj.put(4, "Arcade");
      bsk.put(0, WY.WHITE);
      bsk.put(2, WY.LIGHT_PURPLE);
      bsk.put(14, WY.RED);
      bsk.put(7, WY.GRAY);
      bsk.put(13, WY.DARK_GREEN);
      bsk.put(5, WY.GREEN);
      bsk.put(11, WY.BLUE);
      bsk.put(10, WY.DARK_PURPLE);
      bsk.put(4, WY.YELLOW);
   }
}
