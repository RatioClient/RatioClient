package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class asf extends ait {
   private static final aCN bIq = new aCN(-1);
   private final transient net.badlion.clientcommon.util.bU bRo = new net.badlion.clientcommon.util.bU(50);
   private final transient auh bFM = new auh(this);
   private transient int bGI = 0;
   private transient int bGG;
   private transient int bGH;
   private transient boolean bWb = false;
   private transient double bWc = 0.0;
   private final transient net.badlion.clientcommon.util.cx bLI = new asg(this);
   @aBP
   private final MutableBoolean showStatsDisplay = new MutableBoolean(false);
   @aBP
   private final MutableBoolean autoDetectArea = new MutableBoolean(true);
   @aBP
   private asf.a currentDisplayOption = asf.a.FLOOR_I;
   @aBP
   private final MutableBoolean currentSessionOnly = new MutableBoolean(false);
   @aBP
   private final MutableBoolean splitDisplay = new MutableBoolean(true);

   public asf() {
      super("Skyblock Stats Display", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.5F, 0.5F, 640.0F, 360.0F, 1920, 1080));
   }

   @Override
   public boolean isEnabled() {
      return this.getActiveModProfile().getSkyblockAddons().isEnabled() && this.showStatsDisplay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      this.showStatsDisplay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Enable Stats Showcase");
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLICK_MOUSE);
      this.registerEvent(net.badlion.clientcommon.event.a.ITEM_TOOLTIP_RENDER);
   }

   private void bak() {
      this.defaultBox.setSize(this.bGG, this.bGH);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof net.badlion.a.fa || var1 instanceof net.badlion.a.fn && asw.isInDungeon()) {
         if (db.minecraft.UP() == null) {
            return;
         }

         Va var2 = db.minecraft.UP().Zb();
         if (!(var2 instanceof UZ) || ((UZ)var2).ZR() < 31) {
            if (this.bWb) {
               this.bWb = false;
               this.bWc = 0.0;
            }

            return;
         }

         if (var1 instanceof net.badlion.a.fn) {
            net.badlion.a.fn var3 = (net.badlion.a.fn)var1;
            Vg var4 = var2.cJ(var3.kX());
            if (!var4.isEmpty() && var4.aaM() && var4.aaN().ej("display") && var4.getDisplayName().equals("§aOpen Reward Chest")) {
               VN var5 = var4.aaN().en("display");
               if (var5.ej("Lore")) {
                  VO var6 = var5.n("Lore", 8);

                  for (int var7 = 0; var7 < var6.adA(); var7++) {
                     String var8 = var6.cZ(var7);
                     if (var8.contains("FREE")) {
                        this.bWb = false;
                        this.bWc = 0.0;
                        return;
                     }

                     if (var8.contains(" Coins")) {
                        double var9 = Double.parseDouble(WY.getTextWithoutFormattingCodes(var8.substring(0, var8.indexOf(" ")).replace(",", "")));
                        this.bWb = true;
                        this.bWc = var9;
                        break;
                     }
                  }
               }
            } else {
               this.bWb = false;
               this.bWc = 0.0;
            }
         } else if (this.bWb && this.bWc > 0.0) {
            ais.bhD.I(this.bWc);
            akG.a var11 = aRT().aRO().a(ais.bhD.aJe());
            var11.I(var11.aJr() + this.bWc);
            ais.bhq.save();
            if (bas()) {
               akG.a var12 = aRT().fJ(true).a(ais.bhD.aJe());
               var12.I(var12.aJr() + this.bWc);
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (ais.bhA.getProfileName() != null) {
         if (this.graphicModeSettings.jp().isFalse()) {
            this.graphicModeSettings.jp().setValue(true);
         }

         asf.a var2 = this.bal();
         boolean var3 = var2 != null && var2.name().startsWith("FLOOR");
         boolean var4 = false;
         List var5 = this.QG();
         if (var5 != null) {
            int var6 = 0;
            if (var3) {
               var4 = true;
            }

            if (!var3 && var5.size() >= 15) {
               var6 = var5.size() / 2;
               var4 = true;
            }

            byte var7 = 3;
            int var8 = 3;
            byte var9 = 0;
            int var10 = 0;
            this.bn(this.bGG, this.bGH);
            boolean var11 = false;
            double var12 = 0.0;
            double var14 = 0.0;
            double var16 = 0.0;
            double var18 = 0.0;

            for (Pair var21 : var5) {
               String var22 = (String)var21.getA();
               String var23 = (String)var21.getB();
               boolean var24 = false;
               if (this.getActiveModProfile().getSkyblockAddons().aDa().bai().isTrue()) {
                  var24 = var22.contains(LC.b("Dungeon Stats")) || var22.contains(LC.b("Your Dungeon Stats"));
               }

               if (this.splitDisplay.isTrue() && var4 && (!var3 && var10 == var6 || var3 && var24)) {
                  var8 = (int)(var8 + (var12 + var16 + 5.0));
                  var7 = 3;
                  var11 = true;
               }

               double var25 = this.a(this.bRo.iC(this.bGI++), var8, var7, var22, bIq);
               if (!var11) {
                  if (var25 > var12) {
                     var12 = var25;
                  }
               } else if (var25 > var14) {
                  var14 = var25;
               }

               if (!var23.isEmpty()) {
                  double var27 = var11 ? var14 : var12;
                  double var29 = this.a(this.bRo.iC(this.bGI++), (float)(var8 + var27), var7, var23, bIq);
                  if (!var11) {
                     if (var29 > var16) {
                        var16 = var29;
                     }
                  } else if (var29 > var18) {
                     var18 = var29;
                  }
               }

               var7 += 10;
               if (var7 > var9) {
                  var9 = var7;
               }

               var10++;
            }

            double var31 = var12 + var14 + var16 + var18 + 15.0;
            int var32 = var9 * 2 + 10;
            int var33 = (int)(var31 * 2.0);
            if (this.graphicModeSettings.jg().isEnabled()) {
               this.bFM.c(0.0F, 0.0F, var33, var32, this.graphicModeSettings.jg());
            }

            this.aDZ();
            if (this.bGG == 0 && this.bGH == 0) {
               this.bGG = var33;
               this.bGH = var32;
               this.bLI.update("init");
            } else if (var33 != this.bGG || var32 != this.bGH) {
               this.bGG = var33;
               this.bGH = var32;
               this.bLI.update(null);
            }

            this.bGI = 0;
         }
      }
   }

   public asf.a bal() {
      asf.a var1;
      if (this.autoDetectArea.isTrue()) {
         var1 = this.bam();
      } else {
         var1 = this.bap();
      }

      return var1;
   }

   private List<Pair<String, String>> QG() {
      ArrayList var1 = new ArrayList();
      asf.a var2 = this.bal();
      if (var2 == null) {
         return null;
      } else {
         boolean var3 = this.currentSessionOnly.booleanValue();
         if (var2.name().startsWith("FLOOR")) {
            akG var4 = aRT().fJ(var3);
            boolean var5 = false;
            akB var6;
            if (ais.bhD.aJe() != null) {
               var5 = true;
               if (this.autoDetectArea.isTrue()) {
                  var6 = ais.bhD.aJe();
               } else {
                  var6 = this.a(var2);
               }
            } else {
               var6 = this.a(var2);
            }

            if (var6 == null) {
               return null;
            }

            akG.a var7 = var4.a(var6);
            String var8 = LC.b("Session");
            this.a(var1, "§c§l" + LC.b("{0} Stats", var6.getNameTranslated()) + (var3 ? " " + var8 : ""), "");

            for (ast var10 : var6.getDrops()) {
               this.a(var1, var10.getRarity().getColorCode() + var10.getDisplayName() + ": ", var10.getRarity().getColorCode() + String.valueOf(var7.a(var10)));
            }

            long var24 = var5 ? var7.aJM() + ais.bhD.aJl() : var7.aJM();
            this.a(var1, WY.AQUA + LC.b("Time Spent") + ": ", "§b" + formatTime(var24));
            this.a(var1, WY.AQUA + LC.b("Coins Spent") + ": ", "§b" + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var7.aJr()));
            asd var11 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDa();
            if (var11.baj().isFalse() && var11.bai().isTrue()) {
               var1.addAll(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDa().gc(db.getInstance().fD().isOpen()));
            }
         } else if (var2 == asf.a.MYTHOLOGICAL) {
            anm var12 = aRT().fL(var3);
            this.a(var1, WY.RED + "§l" + LC.b("Mythological Stats") + (var3 ? " " + LC.b("Session") : ""), "");
            this.a(var1, WY.GOLD + LC.b("Coins Obtained") + ": ", "§6" + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var12.aPA()));
            this.a(var1, WY.GOLD + "Crown of Greeds: ", "§6" + var12.aPC());
            this.a(var1, WY.AQUA + "Washed Up Souvenirs: ", "§b" + var12.aPE());
            this.a(var1, "Griffin Feathers: ", "§f" + var12.aPB());
            this.a(var1, WY.RED + "Minotaurs: ", "§c" + var12.aPH());
            this.a(var1, WY.RED + "Minos Hunters: ", "§c" + var12.aPF());
            this.a(var1, WY.RED + "Minos Champions: ", "§c" + var12.aPI());
            this.a(var1, WY.GOLD + "Minos Inquisitors: ", "§6" + var12.aPJ());
            this.a(var1, WY.GRAY + "Siamese Lynxes: ", "§7" + var12.aPG());
            this.a(var1, WY.DARK_GREEN + "Gaia Constructs: ", "§2" + var12.aPD());
         } else if (var2.name().startsWith("FISHING")) {
            FishingData var13 = aRT().fK(var3);
            FishingData.Event var16;
            if (this.autoDetectArea.isTrue()) {
               if (var2 == asf.a.FISHING_CRIMSON_ISLE) {
                  var16 = FishingData.Event.CRIMSON_ISLE;
               } else {
                  var16 = ais.bhK.aOg();
               }

               if (!ais.bhK.aOe()) {
                  return null;
               }
            } else {
               var16 = this.currentDisplayOption == asf.a.FISHING_WINTER
                  ? FishingData.Event.WINTER
                  : (
                     this.currentDisplayOption == asf.a.FISHING_FESTIVAL
                        ? FishingData.Event.FESTIVAL
                        : (
                           this.currentDisplayOption == asf.a.FISHING_SPOOKY
                              ? FishingData.Event.SPOOKY
                              : (
                                 this.currentDisplayOption == asf.a.FISHING_CRIMSON_ISLE
                                    ? FishingData.Event.CRIMSON_ISLE
                                    : (
                                       this.currentDisplayOption == asf.a.CRYSTAL_HOLLOWS
                                          ? FishingData.Event.CRYSTAL_HOLLOWS
                                          : (this.currentDisplayOption == asf.a.FISHING_OASIS ? FishingData.Event.OASIS : FishingData.Event.NORMAL)
                                    )
                              )
                        )
                  );
            }

            if (var16 == null) {
               return null;
            }

            FishingData.a var18 = var13.a(var16);
            this.a(var1, var16.getColor() + "§l" + LC.b("{0} Fishing", var16.getName()) + (var3 ? " " + LC.b("Session") : ""), "");
            this.a(var1, WY.GREEN + LC.b("Creatures Caught") + ": ", "§a" + var18.aNW());
            this.a(var1, WY.GOLD + LC.b("Good Catches") + ": ", "§6" + var18.aNY());
            this.a(var1, WY.DARK_PURPLE + LC.b("Great Catches") + ": ", "§5" + var18.aNZ());

            for (aoz var23 : var16.getSeaCreatures()) {
               this.a(var1, var23.getRarity().getColorCode() + var23.getName() + ": ", var23.getRarity().getColorCode() + String.valueOf(var18.a(var23)));
            }

            String var21 = var16 == FishingData.Event.WINTER
               ? "Yeti"
               : (var16 == FishingData.Event.NORMAL ? "Emperor" : (var16 == FishingData.Event.CRIMSON_ISLE ? "Jawbus" : null));
            if (var21 != null) {
               this.a(
                  var1,
                  WY.GRAY + "Last " + var21 + ": ",
                  WY.GRAY + (var18.aOa() <= 0L ? "None" : formatTime(System.currentTimeMillis() - var18.aOa()) + " ago")
               );
               this.a(var1, WY.GRAY + "Sea Cr. Since " + var21 + ": ", WY.GRAY + String.valueOf(var18.aOb()));
            }
         } else if (var2 == asf.a.THE_MIST) {
            DwarvenMinesData var14 = aRT().fM(var3);
            this.a(var1, WY.GRAY + "§l" + LC.b("The Mist") + (var3 ? " " + LC.b("Session") : ""), "");
            this.a(var1, WY.GOLD + "Bags of Coins: ", WY.GOLD + String.valueOf(var14.aOO()));
            this.a(var1, WY.BLUE + "Voltas: ", WY.BLUE + String.valueOf(var14.aOK()));
            this.a(var1, WY.BLUE + "Sorrows: ", WY.BLUE + String.valueOf(var14.aOL()));
            this.a(var1, WY.GOLD + "Plasmas: ", WY.GOLD + String.valueOf(var14.aOM()));
            this.a(var1, WY.LIGHT_PURPLE + "Ghostly Boots: ", WY.LIGHT_PURPLE + String.valueOf(var14.aON()));
         } else if (var2 == asf.a.CRYSTAL_HOLLOWS) {
            DwarvenMinesData var15 = aRT().fM(var3);
            this.a(var1, WY.GOLD + "§l" + LC.b("Crystal Hollows") + (var3 ? " " + LC.b("Session") : ""), "");
            int var17 = 0;

            for (ast var22 : DwarvenMinesData.CRYSTAL_HOLLOW_GEMSTONES) {
               var17 += var15.a(var22);
            }

            this.a(var1, WY.DARK_GREEN + "Rough Gemstones: ", WY.DARK_GREEN + String.valueOf(var17));
            this.a(var1, WY.GREEN + "Gemstone Powder: ", WY.GREEN + String.valueOf(var15.aOS()));
            this.a(var1, WY.YELLOW + "Mithril Powder: ", WY.YELLOW + String.valueOf(var15.aOT()));
         }

         return var1;
      }
   }

   private void a(List<Pair<String, String>> var1, String var2, String var3) {
      var1.add(Pair.of(var2, var3));
   }

   @Override
   public void reset() {
      this.showStatsDisplay.setValue(false);
      this.autoDetectArea.setValue(true);
      this.currentDisplayOption = asf.a.FLOOR_I;
      this.currentSessionOnly.setValue(false);
      this.splitDisplay.setValue(true);
      super.reset();
      this.graphicModeSettings.jh().setEnabled(false);
      this.graphicModeSettings.jg().setEnabled(false);
   }

   public asf.a bam() {
      if (!asw.isOnSkyblock()) {
         return null;
      } else if (asw.isInDungeon()) {
         return this.c(ais.bhD.aJe());
      } else {
         asw var1 = asw.getCurrentLocation();
         FishingData.Event var2 = ais.bhK.aOg();
         if (var2 != null && ais.bhK.aOe()) {
            return var2 == FishingData.Event.WINTER
               ? asf.a.FISHING_WINTER
               : (
                  var2 == FishingData.Event.CRIMSON_ISLE
                     ? asf.a.FISHING_CRIMSON_ISLE
                     : (
                        var2 == FishingData.Event.CRYSTAL_HOLLOWS
                           ? asf.a.FISHING_CRYSTAL_HOLLOWS
                           : (
                              var2 == FishingData.Event.OASIS
                                 ? asf.a.FISHING_OASIS
                                 : (
                                    var2 == FishingData.Event.FESTIVAL
                                       ? asf.a.FISHING_FESTIVAL
                                       : (var2 == FishingData.Event.SPOOKY ? asf.a.FISHING_SPOOKY : (var2 == FishingData.Event.NORMAL ? asf.a.FISHING : null))
                                 )
                           )
                     )
               );
         } else if (var1 == asw.THE_MIST) {
            return asf.a.THE_MIST;
         } else if (var1 != null && var1.isCrystalHollows()) {
            return asf.a.CRYSTAL_HOLLOWS;
         } else if (var1 != null && var1.isInNether()) {
            return asf.a.FISHING_CRIMSON_ISLE;
         } else {
            Vi var3 = db.minecraft.UP().YF();

            for (int var4 = 0; var4 < 8; var4++) {
               Vg var5 = var3.getContents().get(var4);
               if (!var5.isEmpty()) {
                  String var6 = WY.getTextWithoutFormattingCodes(var5.getDisplayName());
                  if (var6.equalsIgnoreCase("Ancestral Spade")) {
                     return asf.a.MYTHOLOGICAL;
                  }
               }
            }

            return null;
         }
      }
   }

   public asf.a c(akB var1) {
      return var1 == akB.FLOOR_0
         ? asf.a.FLOOR_0
         : (
            var1 == akB.FLOOR_I
               ? asf.a.FLOOR_I
               : (
                  var1 == akB.FLOOR_II
                     ? asf.a.FLOOR_II
                     : (
                        var1 == akB.FLOOR_III
                           ? asf.a.FLOOR_III
                           : (
                              var1 == akB.FLOOR_IV
                                 ? asf.a.FLOOR_IV
                                 : (
                                    var1 == akB.FLOOR_V
                                       ? asf.a.FLOOR_V
                                       : (var1 == akB.FLOOR_VI ? asf.a.FLOOR_VI : (var1 == akB.FLOOR_VII ? asf.a.FLOOR_VII : null))
                                 )
                           )
                     )
               )
         );
   }

   public akB a(asf.a var1) {
      return var1 == asf.a.FLOOR_0
         ? akB.FLOOR_0
         : (
            var1 == asf.a.FLOOR_I
               ? akB.FLOOR_I
               : (
                  var1 == asf.a.FLOOR_II
                     ? akB.FLOOR_II
                     : (
                        var1 == asf.a.FLOOR_III
                           ? akB.FLOOR_III
                           : (
                              var1 == asf.a.FLOOR_IV
                                 ? akB.FLOOR_IV
                                 : (
                                    var1 == asf.a.FLOOR_V
                                       ? akB.FLOOR_V
                                       : (var1 == asf.a.FLOOR_VI ? akB.FLOOR_VI : (var1 == asf.a.FLOOR_VII ? akB.FLOOR_VII : null))
                                 )
                           )
                     )
               )
         );
   }

   public static String formatTime(long var0) {
      if (var0 <= 0L) {
         return LC.b("None");
      } else {
         long var2 = var0 / 1000L % 60L;
         long var4 = var0 / 60000L % 60L;
         long var6 = var0 / 3600000L % 24L;
         long var8 = var0 / 86400000L;
         StringBuilder var10 = new StringBuilder();
         if (var8 > 0L) {
            var10.append(var8).append("d");
         }

         if (var6 > 0L) {
            var10.append(var6).append("h");
         }

         if (var8 == 0L && var4 > 0L) {
            var10.append(var4).append("m");
         }

         if (var8 == 0L && var2 > 0L) {
            var10.append(var2).append("s");
         }

         String var11 = var10.toString();
         return var11.isEmpty() ? LC.b("Now") : var11;
      }
   }

   public MutableBoolean ban() {
      return this.showStatsDisplay;
   }

   public MutableBoolean bao() {
      return this.autoDetectArea;
   }

   public asf.a bap() {
      return this.currentDisplayOption;
   }

   public void b(asf.a var1) {
      this.currentDisplayOption = var1;
   }

   public MutableBoolean baq() {
      return this.currentSessionOnly;
   }

   public MutableBoolean bar() {
      return this.splitDisplay;
   }

   public static aoE aRT() {
      return ais.bhq.aFe().aFf().ir(ais.bhA.getProfileName());
   }

   public static boolean bas() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aCY().baq().isTrue();
   }

   public static enum a {
      FISHING("Fishing"),
      FISHING_WINTER("Fishing (Winter)"),
      FISHING_FESTIVAL("Fishing (Festival)"),
      FISHING_SPOOKY("Fishing (Spooky)"),
      FISHING_CRIMSON_ISLE("Fishing (Crimson Isle)"),
      FISHING_CRYSTAL_HOLLOWS("Fishing (Crystal Hollows)"),
      FISHING_OASIS("Fishing (Oasis)"),
      MYTHOLOGICAL("Mythological"),
      FLOOR_0("Dungeon Floor Entrance"),
      FLOOR_I("Dungeon Floor I"),
      FLOOR_II("Dungeon Floor II"),
      FLOOR_III("Dungeon Floor III"),
      FLOOR_IV("Dungeon Floor IV"),
      FLOOR_V("Dungeon Floor V"),
      FLOOR_VI("Dungeon Floor VI"),
      FLOOR_VII("Dungeon Floor VII"),
      THE_MIST("The Mist"),
      CRYSTAL_HOLLOWS("Crystal Hollows");

      private final String niceName;

      private a(String var3) {
         this.niceName = var3;
      }

      public String getNiceName() {
         return this.niceName;
      }
   }
}
