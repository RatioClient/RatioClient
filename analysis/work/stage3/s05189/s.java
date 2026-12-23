package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UW;
import net.badlion.a.UZ;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aIW;
import net.badlion.a.aIX;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bZ;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class s extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(s.class);
   private static final HashSet<String> blv = new HashSet<>();
   private static Pattern blw = Pattern.compile("^§r§r(?<name>[\\w §]+) (?<level>[IVX]+)§r§r§r(?: §r§f(?<time>\\d+ ?\\w+)§r)?$");
   private static ArrayList<s.a> blx = new ArrayList<>();
   private static HashMap<String, Integer> bly = new HashMap<>();
   private static HashMap<String, String> blz = new HashMap<>();
   private static ArrayList<s.a> blA = new ArrayList<>();
   private HashMap<String, ArrayList<s.a>> blB = new HashMap<>();
   private HashMap<String, ArrayList<s.a>> blC = new HashMap<>();
   private HashMap<String, HashSet<String>> blD = new HashMap<>();
   private boolean blE = false;
   private boolean blF = false;
   private boolean blG = false;
   private boolean blH = false;
   private boolean blI = false;
   private String blJ;
   @aiG
   private final ajZ.a blK = new ajZ.a()
      .aHW()
      .b(Pattern.compile("BUFF! You have gained (?<potion>[\\w ]+) (?<level>[IVX]+)! Press TAB or type \\/effects to view your active effects!"))
      .a((var1, var2) -> {
         List var3 = var1.qE.ajr();
         if (var3.size() == 2) {
            Xl var4 = (Xl)var3.get(0);
            UW var5 = var4.ajw().ajL();
            String var6 = var5.ZP().ajr().get(0).ajo().trim();
            String var7 = var2.group("level");
            String var8 = var5.ZP().ajw().ajO() + var2.group("potion");
            int var9 = bZ.mF(var7);
            this.a(var8, this.gN(var6.replace("(", "").replace(")", "")), var9, false);
         }
      });
   @aiG
   private final ajZ.a blL = new ajZ.a().aHW().b(Pattern.compile("SLURP! The God Potion grants you powers for (?<time>[\\d.]+) hours!")).a((var1, var2) -> {
      String var3 = var2.group("time");
      double var4 = Double.parseDouble(var3);
      blx.forEach(var3x -> this.a(var3x.blR, (long)(var4 * 60.0 * 60.0 * 20.0), var3x.blQ, false));
   });
   @aiG
   private final ajZ.a blM = new ajZ.a()
      .aHW()
      .a(ake.STARTS_WITH, "[NPC] King Yolkar: Well done, ")
      .a((var1, var2) -> this.a("§6King's Scent", 24000L, 1, true));
   @aiG
   private final ajZ.a blN = new ajZ.a().aHW().hq("The Goblin King's foul stench has dissipated!").a((var1, var2) -> this.a("§6King's Scent", -1L, 1, true));

   public void aFi() {
      this.c(this.aFq());
      this.b(new ArrayList<>());
   }

   public void aFj() {
      this.b(this.aFr());
      this.c(new ArrayList<>());
   }

   private void aFk() {
      db.jp.l(() -> {
         try {
            String var1 = db.iR.toJson(new aIW(db.minecraft.lT().getPlayerUUID()));
            LOGGER.info("Checking potion request: '" + var1 + "'");
            String var2 = db.getInstance().getWrapper().getHypixelData(var1);
            LOGGER.info("Checking potion response: '" + var2 + "'");
            aIX var3 = (aIX)db.iR.fromJson(var2, aIX.class);
            if (!var3.success) {
               LOGGER.warn("Error loading skyblock potions data");
            } else {
               this.a(var3);
            }
         } catch (Exception var4) {
         }
      });
   }

   public void a(aIX var1) {
      db.jp.b(() -> {
         this.blB.clear();

         for (aIX.d var3 : var1.data.profiles) {
            if (var3.selected && ais.bhA.getProfileName() == null) {
               ais.bhA.iz(var3.cuteName);
            }

            String var4 = var3.cuteName;

            for (aIX.b var6 : var3.self.activePotionEffects) {
               s.a var7 = new s.a(var6);
               if (var7.blR != null) {
                  this.gO(var4).add(var7);
               }
            }

            for (aIX.b var10 : var3.self.pausedPotionEffects) {
               s.a var12 = new s.a(var10);
               if (var12.blR != null) {
                  this.gP(var4).add(var12);
               }
            }

            for (aIX.b var11 : var3.self.disabledPotionEffects) {
               s.a var13 = new s.a(var11);
               if (var13.blR != null) {
                  this.gQ(var4).add(var13.blR);
               }
            }
         }
      }, 0L);
   }

   public void gM(String var1) {
      if (!var1.equals("fell into the void") || asw.getCurrentLocation() != asw.ISLAND) {
         if (!this.aFo()) {
            for (s.a var3 : this.aFq()) {
               var3.blO = -1L;
            }
         }
      }
   }

   public long gN(String var1) {
      long var2 = 0L;

      try {
         String[] var4 = var1.split(":");
         byte var5 = 20;

         for (int var6 = var4.length - 1; var6 >= 0; var6--) {
            var2 += Integer.parseInt(var4[var6]) * var5;
            var5 *= 60;
         }
      } catch (NumberFormatException var7) {
      }

      return var2;
   }

   public long l(String var1, boolean var2) {
      var1 = var1.toLowerCase(Locale.ROOT);

      try {
         if (var1.endsWith(" seconds")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" seconds", ""))) * 20;
         }

         if (var1.endsWith(" second")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" second", ""))) * 20;
         }

         if (var1.endsWith(" minutes")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" minutes", ""))) * 20 * 60;
         }

         if (var1.endsWith(" minute")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" minute", ""))) * 20 * 60;
         }

         if (var1.endsWith(" hours")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" hours", ""))) * 20 * 60 * 60;
         }

         if (var1.endsWith(" hour")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" hour", ""))) * 20 * 60 * 60;
         }

         if (var1.endsWith(" days")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" days", ""))) * 20 * 60 * 60 * 24;
         }

         if (var1.endsWith(" day")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace(" day", ""))) * 20 * 60 * 60 * 24;
         }

         if (var1.endsWith("s")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace("s", ""))) * 20;
         }

         if (var1.endsWith("m")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace("m", ""))) * 20 * 60;
         }

         if (var1.endsWith("h")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace("h", ""))) * 20 * 60 * 60;
         }

         if (var1.endsWith("d")) {
            return ((var2 ? 1 : 0) + Integer.parseInt(var1.replace("d", ""))) * 20 * 60 * 60 * 24;
         }
      } catch (NumberFormatException var4) {
      }

      return 0L;
   }

   private void a(String var1, long var2, int var4, boolean var5) {
      boolean var6 = false;

      for (s.a var8 : this.aFq()) {
         if (var8.gS(var1)) {
            if (var5 || var4 > var8.blQ || var8.blQ == var4 && var8.blO < var2) {
               var8.G(var2);
               var8.setLevel(var4);
            }

            var6 = true;
         }
      }

      if (!var6) {
         s.a var9 = new s.a(var2, false, var4, var1);
         this.aFq().add(var9);
      }
   }

   @aiG
   private void e(fT var1) {
      if (!this.blI) {
         this.aFk();
         this.blI = true;
      }

      boolean var2 = asw.isInDungeon();
      boolean var3 = asw.isInTheRift();
      if (var2 != this.blE || var3 != this.blF) {
         this.blE = var2;
         this.blF = var3;
         if (!var2 && !var3) {
            this.aFj();
         } else {
            this.aFi();
         }
      }

      if (ais.aCv()) {
         this.aFn();
         this.aFm();
         this.aFl();
      }

      Iterator var4 = this.aFq().iterator();

      while (var4.hasNext()) {
         s.a var5 = (s.a)var4.next();
         var5.tick();
         if (var5.aFw()) {
            var4.remove();
         }
      }
   }

   private void aFl() {
      Xl var1 = db.minecraft.UT().afv().afB();
      if (var1 != null) {
         String[] var2 = var1.ajq().split("\n");
         boolean var3 = false;

         for (String var7 : var2) {
            String var8 = WY.getTextWithoutFormattingCodes(var7);
            if (var8.trim().equals("§s")) {
               var3 = false;
            }

            if (var3) {
               Matcher var9 = blw.matcher(var7);
               if (var9.matches()) {
                  String var10 = var9.group("level");
                  int var11 = bZ.mF(var10);
                  String var12 = var9.group("name");
                  if (var12.charAt(2) == 167 && var12.charAt(3) == 'm') {
                     var12 = var12.replace("§m", "");
                     this.aFs().add(var12);
                  } else {
                     this.aFs().remove(var12);
                  }

                  String var13 = var9.group("time");
                  long var14 = 1L;
                  long var16 = 1L;
                  boolean var18 = false;
                  if (var13 == null) {
                     var18 = true;
                  } else {
                     var14 = this.l(var13, false) + 1L;
                     var16 = this.l(var13, true) + 1L;
                  }

                  boolean var19 = false;

                  for (s.a var21 : this.aFq()) {
                     if (var21.gS(var12) && var21.blP == var18 && var21.blQ == var11 && var21.blO >= var14 && var21.blO <= var16) {
                        var19 = true;
                     }
                  }

                  if (var19) {
                     return;
                  }

                  this.a(var12, var14, var11, true);
                  if (var18) {
                     for (s.a var23 : this.aFq()) {
                        if (var23.gS(var12)) {
                           var23.blP = true;
                        }
                     }
                  }
               }
            }

            if (var8.equals("\"/effects\" to see them!")) {
               var3 = true;
            }
         }
      }
   }

   private void aFm() {
      if (db.minecraft.US() != null && db.minecraft.US().afN()) {
         UZ var1 = (UZ)db.minecraft.UP().Zb();
         if (var1.ZQ() != null) {
            String var2 = WY.getTextWithoutFormattingCodes(var1.ZQ());
            if (var2.startsWith("Toggle Potion Effects")) {
               for (int var3 = 1; var3 <= 7; var3++) {
                  for (int var4 = 1; var4 <= 4; var4++) {
                     Vg var5 = var1.cJ(var3 + var4 * 9);
                     if (!var5.isEmpty()) {
                        String var6 = var5.getDisplayName();

                        for (String var9 : var5.dB(false)) {
                           String var10 = WY.getTextWithoutFormattingCodes(var9);
                           if (var10.equals("Currently: ENABLED")) {
                              this.aFs().remove(var6);
                           }

                           if (var10.equals("Currently: DISABLED")) {
                              this.aFs().add(var6);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private void aFn() {
      if (db.minecraft.US() != null && db.minecraft.US().afN()) {
         UZ var1 = (UZ)db.minecraft.UP().Zb();
         if (var1.ZQ() != null) {
            String var2 = WY.getTextWithoutFormattingCodes(var1.ZQ());
            if (var2.endsWith("Active Effects")) {
               for (int var3 = 1; var3 <= 7; var3++) {
                  for (int var4 = 1; var4 <= 4; var4++) {
                     Vg var5 = var1.cJ(var3 + var4 * 9);
                     if (!var5.isEmpty()) {
                        String var6 = var5.getDisplayName();
                        String[] var7 = var6.split(" ");
                        if (var7.length > 1) {
                           String var8 = var7[var7.length - 1];
                           int var9 = var6.length();
                           int var10 = var8.length();
                           String var11 = var6.substring(0, var9 - var10 - 1).trim();
                           if (var11.charAt(2) == 167 && var11.charAt(3) == 'm') {
                              var11 = var11.replace("§m", "");
                              this.aFs().add(var11);
                           } else {
                              this.aFs().remove(var11);
                           }

                           int var12 = bZ.mF(var8);
                           List var13 = var5.dB(false);
                           long var14 = 1L;
                           boolean var16 = false;

                           for (String var18 : var13) {
                              String var19 = WY.getTextWithoutFormattingCodes(var18);
                              if (var19.startsWith("Remaining: ")) {
                                 String var20 = var19.replace("Remaining: ", "");
                                 var14 = this.gN(var20);
                              }

                              if (var19.trim().equals("Infinite")) {
                                 var16 = true;
                              }
                           }

                           this.a(var11, var14, var12, true);
                           if (var16) {
                              for (s.a var22 : this.aFq()) {
                                 if (var22.gS(var11)) {
                                    var22.blP = true;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public List<String> fh(boolean var1) {
      ArrayList var2 = new ArrayList();
      boolean var3 = this.aFp() || var1;
      if (var3) {
         var2.add(WY.RED + "God Potion (?? effects)");
      }

      long var4 = 0L;
      int var6 = 0;
      ais var7 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      ArrayList var8 = this.aFq();
      if (var1) {
         var8 = blA;
      }

      for (s.a var10 : var8) {
         if (var10.aFx() && var3) {
            var4 = Math.max(var4, var10.blO);
            var6++;
         } else if ((!Objects.equals(var10.blR, "§5Night Vision") || asw.getCurrentLocation() == null || !asw.getCurrentLocation().isInNether())
            && (!this.aFs().contains(var10.blR) || !var7.potionOverlayShowDisabled.isFalse())) {
            var2.add(var10.b(this));
         }
      }

      if (var6 > 0) {
         var2.set(0, WY.RED + "God Potion " + WY.GRAY + "(" + WY.WHITE + var6 + WY.GRAY + " effects) " + WY.WHITE + asA.an(var4 * 1000L / 20L));
      }

      if (var2.size() == 0) {
         var2.add(WY.RED + "No Active Potion Effects!");
      }

      return var2;
   }

   private boolean aFo() {
      if (ais.aCv()) {
         Xl var1 = db.minecraft.UT().afv().afB();
         this.blH = var1 != null && !var1.ajo().contains("Cookie Buff\nNot active");
      }

      return this.blH;
   }

   private boolean aFp() {
      if (asw.isInDungeon()) {
         return false;
      } else {
         if (ais.aCv()) {
            Xl var1 = db.minecraft.UT().afv().afB();
            this.blG = var1 != null && var1.ajo().contains("You have a God Potion active!");
         }

         return this.blG;
      }
   }

   private ArrayList<s.a> aFq() {
      return this.gO(this.blJ);
   }

   private ArrayList<s.a> gO(String var1) {
      ArrayList var2 = this.blB.get(var1);
      if (var2 == null) {
         var2 = new ArrayList();
         this.blB.put(var1, var2);
      }

      return var2;
   }

   private void b(ArrayList<s.a> var1) {
      this.blB.put(this.blJ, var1);
   }

   private ArrayList<s.a> aFr() {
      return this.gP(this.blJ);
   }

   private ArrayList<s.a> gP(String var1) {
      ArrayList var2 = this.blC.get(var1);
      if (var2 == null) {
         var2 = new ArrayList();
         this.blC.put(var1, var2);
      }

      return var2;
   }

   private void c(ArrayList<s.a> var1) {
      this.blC.put(this.blJ, var1);
   }

   private HashSet<String> aFs() {
      if (!this.aFo()) {
         blv.clear();
         return blv;
      } else {
         return this.gQ(this.blJ);
      }
   }

   private HashSet<String> gQ(String var1) {
      HashSet var2 = this.blD.get(var1);
      if (var2 == null) {
         var2 = new HashSet();
         this.blD.put(var1, var2);
      }

      return var2;
   }

   public void gR(String var1) {
      this.blJ = var1;
   }

   static {
      blx.add(new s.a(0L, false, 8, "§6Absorption"));
      blx.add(new s.a(0L, false, 8, "§cAdrenaline"));
      blx.add(new s.a(0L, false, 4, "§5Agility"));
      blx.add(new s.a(0L, false, 3, "§aAlchemy XP Boost"));
      blx.add(new s.a(0L, false, 4, "§bArchery"));
      blx.add(new s.a(0L, false, 4, "§6Burning"));
      blx.add(new s.a(0L, false, 3, "§aCombat XP Boost"));
      blx.add(new s.a(0L, false, 4, "§4Critical"));
      blx.add(new s.a(0L, false, 4, "§9Dodge"));
      blx.add(new s.a(0L, false, 4, "§eHaste"));
      blx.add(new s.a(0L, false, 4, "§bPet Luck"));
      blx.add(new s.a(0L, false, 3, "§aEnchanting XP Boost"));
      blx.add(new s.a(0L, false, 1, "§aJerry Candy"));
      blx.add(new s.a(0L, false, 6, "§aRabbit"));
      blx.add(new s.a(0L, false, 4, "§9Experience"));
      blx.add(new s.a(0L, false, 4, "§bJump Boost"));
      blx.add(new s.a(0L, false, 9, "§4Regeneration"));
      blx.add(new s.a(0L, false, 3, "§aFarming XP Boost"));
      blx.add(new s.a(0L, false, 4, "§bMagic Find"));
      blx.add(new s.a(0L, false, 1, "§cFire Resistance"));
      blx.add(new s.a(0L, false, 8, "§9Mana"));
      blx.add(new s.a(0L, false, 3, "§aFishing XP Boost"));
      blx.add(new s.a(0L, false, 3, "§aMining XP Boost"));
      blx.add(new s.a(0L, false, 1, "§5Night Vision"));
      blx.add(new s.a(0L, false, 3, "§aForaging XP Boost"));
      blx.add(new s.a(0L, false, 8, "§aResistance"));
      blx.add(new s.a(0L, false, 8, "§9Speed"));
      blx.add(new s.a(0L, false, 5, "§bSpelunker"));
      blx.add(new s.a(0L, false, 4, "§bSpirit"));
      blx.add(new s.a(0L, false, 8, "§4Strength"));
      blx.add(new s.a(0L, false, 4, "§8Stun"));
      blx.add(new s.a(0L, false, 4, "§fTrue Resistance"));
      blx.add(new s.a(0L, false, 6, "§9Water Breathing"));

      for (s.a var1 : blx) {
         bly.put(var1.blR, var1.blQ);
      }

      blz.put("cug", null);
      blz.put("mana", "§9Mana");
      blz.put("stun", "§8Stun");
      blz.put("dodge", "§9Dodge");
      blz.put("haste", "§eHaste");
      blz.put("speed", "§9Speed");
      blz.put("poison", "§2Poison");
      blz.put("rabbit", "§aRabbit");
      blz.put("spirit", "§bSpirit");
      blz.put("wither", null);
      blz.put("agility", "§5Agility");
      blz.put("archery", "§bArchery");
      blz.put("burning", "§6Burning");
      blz.put("wounded", "§4Wounded");
      blz.put("GABAGOEY", null);
      blz.put("WOLF_FUR", null);
      blz.put("critical", "§4Critical");
      blz.put("pet_luck", "§bPet Luck");
      blz.put("strength", "§4Strength");
      blz.put("weakness", "§xWeakness");
      blz.put("wisp_ice", "§bWisp's Ice-Flavored Water");
      blz.put("new_venom", null);
      blz.put("spelunker", "§bSpelunker");
      blz.put("DEEPTERROR", null);
      blz.put("SPIDER_EGG", null);
      blz.put("absorption", "§6Absorption");
      blz.put("adrenaline", "§cAdrenaline");
      blz.put("coldfusion", null);
      blz.put("experience", "§9Experience");
      blz.put("jump_boost", "§bJump Boost");
      blz.put("magic_find", "§bMagic Find");
      blz.put("resistance", "§aResistance");
      blz.put("jerry_candy", "§aJerry Candy");
      blz.put("ZOMBIE_BRAIN", null);
      blz.put("invisibility", "§7Invisibility");
      blz.put("night_vision", "§5Night Vision");
      blz.put("regeneration", "§4Regeneration");
      blz.put("true_defense", "§fTrue Resistance");
      blz.put("combat_xp_boost", "§aCombat XP Boost");
      blz.put("fire_resistance", "§cFire Resistance");
      blz.put("mining_xp_boost", "§aMining XP Boost");
      blz.put("water_breathing", "§9Water Breathing");
      blz.put("END_PORTAL_FUMES", null);
      blz.put("alchemy_xp_boost", "§aAlchemy XP Boost");
      blz.put("farming_xp_boost", "§aFarming XP Boost");
      blz.put("fishing_xp_boost", "§aFishing XP Boost");
      blz.put("foraging_xp_boost", "§aForaging XP Boost");
      blz.put("goblin_king_scent", "§6King's Scent");
      blz.put("mushed_glowy_tonic", "§aMushed Glowy Tonic");
      blz.put("enchanting_xp_boost", "§aEnchanting XP Boost");
      blz.put("smoldering_polarization", "§aSmoldering Polarization");
      blA.add(new s.a(213123L, false, 3, "§eHaste"));
      blA.add(new s.a(213123L, true, 1, "§7Invisibility"));
      blA.add(new s.a(12312312L, false, 8, "§6Absorption"));
      blA.add(new s.a(12312312L, false, 8, "§cAdrenaline"));
      blA.add(new s.a(12312312L, false, 4, "§5Agility"));
      blA.add(new s.a(12312312L, false, 3, "§aAlchemy XP Boost"));
      blA.add(new s.a(12312312L, false, 4, "§bArchery"));
      blA.add(new s.a(12312312L, false, 4, "§6Burning"));
   }

   private static class a {
      public long blO;
      public boolean blP;
      public int blQ;
      public String blR = null;

      public a(long var1, boolean var3, int var4, String var5) {
         this.blO = var1;
         this.blP = var3;
         this.blQ = var4;
         this.blR = var5;
      }

      public a(aIX.b var1) {
         this.blO = var1.ticksRemaining == null ? 0L : var1.ticksRemaining.intValue();
         this.blP = var1.infinite == null ? false : var1.infinite;
         this.blQ = var1.level == null ? 1 : var1.level;
         String var2 = s.blz.get(var1.effect);
         if (var2 != null) {
            this.blR = var2;
         }
      }

      public void tick() {
         if (!this.aFw()) {
            if (!this.blP) {
               this.blO--;
               if (this.blO == 1L) {
                  ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                  if (var1.warningWhenPotionsEnding.isTrue()) {
                     ais.bha.a(u.b.POTION_RAN_OUT, System.currentTimeMillis());
                     String var2 = this.blR + WY.GOLD + " has run out!";
                     ais.bha.gV(var2);
                     Xl var3 = ab.a(LC.b(WY.AQUA + "[BLC] " + var2), WY.WHITE);
                     db.minecraft.UP().f(var3);
                  }
               }

               if (this.blO == 1200L) {
                  ais var4 = db.getInstance().getActiveModProfile().getSkyblockAddons();
                  if (var4.warningWhenPotionsEnding.isTrue()) {
                     ais.bha.a(u.b.POTION_RAN_OUT, System.currentTimeMillis());
                     String var5 = this.blR + WY.GOLD + " ends in 60s!";
                     ais.bha.gV(var5);
                     Xl var6 = ab.a(LC.b(WY.AQUA + "[BLC] " + var5), WY.WHITE);
                     db.minecraft.UP().f(var6);
                  }
               }
            }
         }
      }

      public String b(s var1) {
         StringBuilder var2 = new StringBuilder();
         String var3 = "";
         if (var1.aFs().contains(this.blR)) {
            String var4 = WY.getTextWithoutFormattingCodes(this.blR);
            String var5 = this.blR.replace(var4, "");
            var2.append(var5).append(WY.STRIKETHROUGH).append(var4);
            var3 = WY.STRIKETHROUGH.toString();
         } else {
            var2.append(this.blR);
         }

         ais var6 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var6.potionOverlayRomanNumerals.isTrue()) {
            String var7 = bZ.iD(this.blQ);
            var2.append(" ").append(var7);
         } else {
            var2.append(" ").append(this.blQ);
         }

         var2.append(WY.WHITE);
         var2.append(var3);
         if (!this.blP) {
            var2.append(" ").append(asA.an(this.blO * 1000L / 20L));
         } else {
            var2.append(" (Infinite!)");
         }

         return var2.toString();
      }

      public void G(long var1) {
         this.blO = var1;
      }

      public boolean aFw() {
         return this.blO < 0L;
      }

      public boolean gS(String var1) {
         return WY.getTextWithoutFormattingCodes(this.blR).equals(WY.getTextWithoutFormattingCodes(var1));
      }

      public void setLevel(int var1) {
         this.blQ = var1;
      }

      public boolean aFx() {
         Integer var1 = s.bly.get(this.blR);
         return var1 != null && var1 == this.blQ;
      }
   }
}
