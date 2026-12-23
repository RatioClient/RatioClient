package net.badlion.clientcommon.mods.render;
import mc.*;

import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.YQ;
import net.badlion.a.Yv;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aBX;
import net.badlion.a.aCN;
import net.badlion.a.aKv;
import net.badlion.a.auh;
import net.badlion.a.ayT;
import net.badlion.a.eO;
import net.badlion.a.fj;
import net.badlion.a.gb;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

@aBX(
   bpW = "3.6.2"
)
public class y extends bF {
   private static final ImmutableMap<String, y.b> bZL = ImmutableMap.builder()
      .put(y.b.SHARPENED_SWORDS.upgradeName, y.b.SHARPENED_SWORDS)
      .put(y.b.REINFORCED_ARMOR.upgradeName, y.b.REINFORCED_ARMOR)
      .put(y.b.MANIAC_MINER.upgradeName, y.b.MANIAC_MINER)
      .put(y.b.FORGE.upgradeName, y.b.FORGE)
      .put(y.b.HEAL_POOL.upgradeName, y.b.HEAL_POOL)
      .put(y.b.DRAGON_BUFF.upgradeName, y.b.DRAGON_BUFF)
      .put(y.b.DEADSHOT.upgradeName, y.b.DEADSHOT)
      .build();
   private static final ImmutableMap<String, int[]> bZM = ImmutableMap.builder()
      .put(y.b.SHARPENED_SWORDS.upgradeName, new int[]{4})
      .put(y.b.REINFORCED_ARMOR.upgradeName, new int[]{2, 4, 8, 16})
      .put(y.b.MANIAC_MINER.upgradeName, new int[]{2, 4})
      .put(y.b.FORGE.upgradeName, new int[]{2, 4, 6, 8})
      .put(y.b.HEAL_POOL.upgradeName, new int[]{1})
      .put(y.b.DRAGON_BUFF.upgradeName, new int[]{5})
      .put(y.b.DEADSHOT.upgradeName, new int[]{1, 3, 5, 7})
      .build();
   private static final ImmutableMap<String, int[]> bZN = ImmutableMap.builder()
      .put(y.b.SHARPENED_SWORDS.upgradeName, new int[]{8})
      .put(y.b.REINFORCED_ARMOR.upgradeName, new int[]{5, 10, 20, 30})
      .put(y.b.MANIAC_MINER.upgradeName, new int[]{4, 6})
      .put(y.b.FORGE.upgradeName, new int[]{4, 8, 12, 16})
      .put(y.b.HEAL_POOL.upgradeName, new int[]{3})
      .put(y.b.DRAGON_BUFF.upgradeName, new int[]{5})
      .put(y.b.DEADSHOT.upgradeName, new int[]{3, 5, 7, 10})
      .build();
   private static final ImmutableList<String> bZO = ImmutableList.builder().add(new String[]{"Iron", "Gold", "Emerald", "Molten"}).build();
   private static final Pattern bZP = Pattern.compile("(§r)?§a\\w{1,16} purchased §r§6(?<name>\\w+ \\w+)(?<level> \\w{0,3})?§r");
   private static final Pattern bZQ = Pattern.compile("(§r)?§a\\w{1,16} purchased §r§6(?<name>[\\w \\-'!]+)§r");
   private final transient auh aUF = new auh(this);
   private final transient MutableInt[] bEJ = new MutableInt[30];
   @aBP
   private final MutableBoolean hideWhenNoUpgrades = new MutableBoolean(true);
   @aBP
   private final MutableBoolean displayUpgradeCost = new MutableBoolean(false);
   @aBP
   private final MutableBoolean showUpgrades = new MutableBoolean(true);
   @aBP
   private final aCN upgradesTitleColor = new aCN(-171);
   @aBP
   private final aCN upgradeTextColor = new aCN();
   @aBP
   private final MutableBoolean showTraps = new MutableBoolean(true);
   @aBP
   private final aCN trapsTitleColor = new aCN(-171);
   @aBP
   private final aCN trapsTextColor = new aCN();
   @aBP
   private final aCN upgradeColor = new aCN(-12211035);
   @aBP
   private final aCN maxUpgradeColor = new aCN(-13447886);
   @aBP
   private final MutableBoolean effectNames = new MutableBoolean(false);
   @aBP
   private final MutableBoolean romanNumerals = new MutableBoolean(false);
   @aBP
   private final Set<y.b> excludedItems = new HashSet<>();
   private final transient LinkedHashMap<y.b, y.a> bZR = new LinkedHashMap<>();
   private final transient LinkedList<String> bZS = new LinkedList<>();
   private transient boolean bZT;
   private transient boolean bZH;

   public y() {
      super(LC.cW("Upgrade Display"), LC.cW("Displays team upgrades for Bedwars"), "Bedwars Upgrade Display", false, Yv.HYPIXEL);
      this.a(new gb[]{gb.GRAPHICS});
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.83138174F, 0.11275964F, 280.0F, 210.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bEJ.length; var1++) {
         this.bEJ[var1] = new MutableInt(-1);
      }

      this.cda = false;
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cos);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.CHAT_RECEIVED);
      this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
      super.init();
   }

   @Override
   public void reset() {
      this.hideWhenNoUpgrades.setValue(true);
      this.displayUpgradeCost.setValue(false);
      this.showUpgrades.setValue(true);
      this.upgradesTitleColor.setColor(-171);
      this.upgradesTitleColor.d(aCN.a.STATIC);
      this.upgradeTextColor.setColor(-1);
      this.upgradeTextColor.d(aCN.a.STATIC);
      this.showTraps.setValue(true);
      this.trapsTitleColor.setColor(-171);
      this.trapsTitleColor.d(aCN.a.STATIC);
      this.trapsTextColor.setColor(-1);
      this.trapsTextColor.d(aCN.a.STATIC);
      this.upgradeColor.setColor(-12211035);
      this.upgradeColor.d(aCN.a.STATIC);
      this.maxUpgradeColor.setColor(-13447886);
      this.maxUpgradeColor.d(aCN.a.STATIC);
      this.effectNames.setValue(false);
      this.romanNumerals.setValue(false);
      this.excludedItems.clear();
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zh(LC.b("Hide When No Upgrades"), this.hideWhenNoUpgrades),
            new Zh(LC.b("Effect Names"), this.effectNames),
            new Zh(LC.b("Display Cost of Upgrades"), this.displayUpgradeCost),
            new Zh(LC.b("Display Upgrades"), this.showUpgrades),
            new Zh(LC.b("Display Traps"), this.showTraps)
         );
      var3.a(YJ.COLOR)
         .a(
            new Zj(LC.b("Upgrades Title"), this.upgradesTitleColor),
            new Zj(LC.b("Upgrades Text"), this.upgradeTextColor),
            new Zj(LC.b("Traps Title"), this.trapsTitleColor),
            new Zj(LC.b("Traps Text"), this.trapsTextColor),
            new Zj(LC.b("Upgrade Cost"), this.upgradeColor),
            new Zj(LC.b("Max Cost"), this.maxUpgradeColor)
         );
      YQ var4 = var3.a(YJ.ADVANCED);
      var4.a(new Zh(LC.b("Roman Numeral Levels"), this.romanNumerals));
      YQ var5 = var4.fi(LC.b("Excluded Upgrades"));

      for (y.b var9 : y.b.values()) {
         var5.a(new Zh(var9.upgradeName, new MutableBoolean(this.excludedItems.contains(var9)), var2x -> {
            if (var2x.booleanValue()) {
               this.excludedItems.add(var9);
            } else {
               this.excludedItems.remove(var9);
            }
         }));
      }

      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA()) {
         if (var1 instanceof eO && this.bZH) {
            eO var2 = (eO)var1;
            String var3 = var2.kE().ajq();
            Matcher var4 = bZP.matcher(var3);
            if (var4.matches()) {
               boolean var5 = false;
               String var6 = var4.group("name");
               if (var6.toLowerCase(Locale.ROOT).contains("forge")) {
                  var6 = "Forge";
                  var5 = true;
               }

               if (bZL.containsKey(var6)) {
                  y.b var7 = (y.b)bZL.get(var6);
                  String var8 = var4.group("level");
                  int var9 = 0;
                  if (var8 != null) {
                     var8 = var8.replaceAll("\\s", "");
                     var9 = net.badlion.clientcommon.util.bZ.mF(var8);
                  } else {
                     var8 = "";
                  }

                  y.a var10 = this.bZR.get(var7);
                  if (var10 != null) {
                     var10.bZV = var8;
                     var10.level = var5 ? var10.level + 1 : var9;
                  } else {
                     this.bZR.put(var7, new y.a(var7, var8, var9));
                  }
               }
            }

            var4 = bZQ.matcher(var3);
            if (var4.matches()) {
               String var12 = var4.group("name");
               if (var12.equals("It's a trap!") || var12.equals("Counter-Offensive Trap") || var12.equals("Alarm Trap") || var12.equals("Miner Fatigue Trap")) {
                  this.bZS.add(var12);
               }
            }

            String var13 = net.badlion.a.db.getInstance().fr().is1_12AndUp() ? "" : "§r";
            if (var3.endsWith(" was set off!§r") || var3.toLowerCase(Locale.ROOT).startsWith(var13 + "§c§alarm trap set off by ") && !this.bZS.isEmpty()) {
               this.bZS.pop();
            }
         }

         if (var1 instanceof fj) {
            this.bdn();
            if (!this.bZR.isEmpty() || !this.bZS.isEmpty()) {
               this.bZR.clear();
               this.bZS.clear();
            }
         }

         super.onEvent(var1);
      }
   }

   @Override
   protected void eF(boolean var1) {
      this.upgradeColor.awq();
      this.upgradesTitleColor.awq();
      this.upgradeTextColor.awq();
      this.maxUpgradeColor.awq();
      this.trapsTitleColor.awq();
      this.trapsTextColor.awq();
      boolean var2 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm();
      if (!this.gj(var2)) {
         if (this.bZH && (!this.hideWhenNoUpgrades.booleanValue() || !this.bZR.values().isEmpty() || !this.bZS.isEmpty())) {
            int var3 = 0;
            int var4 = 2;
            byte var5 = 2;
            this.c(this.ayg(), this.showTraps.booleanValue() && this.showUpgrades.booleanValue() ? this.ayf() : this.ayf() - 78, var2);
            this.aUF
               .c(
                  0.0F,
                  0.0F,
                  this.ayg(),
                  this.showTraps.booleanValue() && this.showUpgrades.booleanValue() ? this.ayf() : this.ayf() - 78,
                  this.graphicModeSettings.jg()
               );
            if (this.showUpgrades.booleanValue()) {
               this.a(this.bEJ[var3++], var5, var4, net.badlion.clientcommon.util.ab.G(LC.b("Upgrades:"), 2), this.upgradesTitleColor);
               var4 += 9;
               if (!this.bZR.values().isEmpty()) {
                  for (y.a var7 : this.bZR.values()) {
                     if (!this.excludedItems.contains(var7.bZU)) {
                        this.a(this.bEJ[var3++], var5, var4, var7.toString(), this.upgradeTextColor);
                        if (this.displayUpgradeCost.booleanValue()) {
                           int var8 = var7.level;
                           if (var7.bZU == y.b.FORGE) {
                              var8++;
                           }

                           if (var8 < var7.bZU.tiers) {
                              int var9 = this.bZT ? ((int[])bZM.get(var7.bZU.upgradeName))[var8] : ((int[])bZN.get(var7.bZU.upgradeName))[var8];
                              this.a(this.bEJ[var3++], var9 > 9 ? 115.0F : 120.0F, var4, var9 + " ⬆", this.upgradeColor);
                           } else {
                              this.a(this.bEJ[var3++], 125.0F, var4, " ✔", this.maxUpgradeColor);
                           }
                        }

                        var4 += 9;
                     }
                  }
               } else {
                  this.a(this.bEJ[var3++], var5, var4, LC.b("None"), this.upgradeTextColor);
               }
            }

            if (this.showTraps.booleanValue()) {
               var4 = this.showUpgrades.booleanValue() ? 65 : 0;
               this.a(this.bEJ[var3++], var5, var4, net.badlion.clientcommon.util.ab.G(LC.b("Traps:"), 2), this.trapsTitleColor);
               var4 += 9;
               if (!this.bZS.isEmpty()) {
                  for (String var15 : this.bZS) {
                     this.a(this.bEJ[var3++], var5, var4, var15, this.trapsTextColor);
                     var4 += 9;
                  }
               } else {
                  this.a(this.bEJ[var3], var5, var4, LC.b("None"), this.trapsTextColor);
               }
            }

            this.fe(var2);
         }
      }
   }

   private boolean gj(boolean var1) {
      boolean var2 = net.badlion.a.db.getInstance().fD().isOpen();
      if (!this.bZH && var2) {
         this.fd(var1);
         this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
         this.a(this.bEJ[0], 2.0F, 2.0F, net.badlion.clientcommon.util.ab.G(LC.b("Upgrades:"), 2), this.upgradesTitleColor);
         this.a(this.bEJ[1], 2.0F, 11.0F, "Reinforced Armor " + (this.romanNumerals.booleanValue() ? "III" : "3"), this.upgradeTextColor);
         if (this.displayUpgradeCost.booleanValue()) {
            this.a(this.bEJ[2], 115.0F, 11.0F, "16 ✔", this.upgradeColor);
         }

         this.a(this.bEJ[3], 2.0F, 20.0F, "Molten Forge", this.upgradeTextColor);
         this.a(this.bEJ[4], 2.0F, 29.0F, net.badlion.clientcommon.util.ab.G(LC.b("Traps:"), 2), this.trapsTitleColor);
         this.fe(var1);
         return true;
      } else {
         return false;
      }
   }

   private void bdn() {
      aKv var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      aKv.b var2 = var1.bEb();
      if (!this.isEnabled() || var2 == null || var2.beL() == null || var2.bEk() == null || !var2.bEk().equalsIgnoreCase("bedwars")) {
         this.bZH = false;
      } else if (var2.getMode() != null) {
         String var3 = var2.getMode().toLowerCase(Locale.ROOT);
         if (var3.contains("_eight_one") || var3.contains("_eight_two")) {
            this.bZT = true;
            this.bZH = true;
         } else if (var3.contains("_four_three") || var3.contains("_four_four") || var3.contains("_two_four")) {
            this.bZT = false;
            this.bZH = true;
         }
      }
   }

   private class a {
      private final y.b bZU;
      private String bZV;
      private int level;

      a(y.b var2, String var3, int var4) {
         this.bZU = var2;
         this.bZV = var3;
         this.level = var4;
      }

      @Override
      public String toString() {
         String var1 = y.this.effectNames.booleanValue() ? this.bZU.effect : this.bZU.upgradeName;
         boolean var2 = this.bZU == y.b.FORGE;
         if (var2) {
            if (this.level > y.bZO.size()) {
               this.level = y.bZO.size() - 1;
            }

            var1 = (String)y.bZO.get(this.level) + " " + var1;
         }

         return var1 + " " + (var2 ? "" : (y.this.romanNumerals.booleanValue() ? this.bZV : (this.level != 0 ? this.level : "")));
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            y.a var2 = (y.a)var1;
            return this.bZU.equals(var2.bZU);
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return this.bZU.hashCode();
      }
   }

   @aBN
   private static enum b {
      SHARPENED_SWORDS("Sharpened Swords", "Sharpness", 0),
      REINFORCED_ARMOR("Reinforced Armor", "Protection", 4),
      MANIAC_MINER("Maniac Miner", "Haste", 2),
      FORGE("Forge", "Resources", 4),
      HEAL_POOL("Heal Pool", "Regeneration", 0),
      DRAGON_BUFF("Dragon Buff", "Dragon Buff", 0),
      DEADSHOT("DeadShot", "Damage", 4);

      final String upgradeName;
      final String effect;
      final int tiers;

      private b(String var3, String var4, int var5) {
         this.upgradeName = var3;
         this.effect = var4;
         this.tiers = var5;
      }
   }
}
