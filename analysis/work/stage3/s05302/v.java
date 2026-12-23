package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fd;
import net.badlion.a.fe;
import net.badlion.a.gI;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.bk;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class v extends ait {
   private static final Logger LOGGER = LogManager.getLogger(v.class);
   private static final Set<String> bGL = new HashSet<>();
   private static final Pattern bGM = Pattern.compile("^(?<item>.+?)(?: x(?<count>\\d+))?(?: \\((?<enchant>[\\w ]+)\\))?$");
   private static final Pattern bGN = Pattern.compile("^(?<coins>[\\d,]+) Coins");
   private static final List<String> bGO = new ArrayList<>();
   private static boolean bGP = false;
   private static String bGQ = null;
   private final transient List<MutableInt> XI = new ArrayList<>();
   private final transient List<String> bGR = new ArrayList<>();
   private transient UZ bGS;
   private transient boolean bmz = false;
   private transient boolean bGT = false;
   private transient int axv = 0;
   private transient boolean bGU = false;
   private transient boolean bGV = false;

   public v() {
      super("Dungeon Profit Calculator", "", false);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.5F, 0.5F, 164.0F, 66.0F, 1920, 1080));

      for (int var1 = 0; var1 < 3; var1++) {
         this.XI.add(new MutableInt(-1));
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_OPEN_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CLOSE_CONTAINER);
      this.registerEvent(net.badlion.clientcommon.event.a.GUI_CONTAINER_POST_RENDER);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return asw.isOnSkyblock() && var1.isEnabled() && var1.enableDungeonProfitCalculator.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableDungeonProfitCalculator.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Enable Dungeon Profit Calculator");
   }

   private void aTm() {
      if (ais.bhx.aGi()) {
         double var1 = 0.0;
         double var3 = 0.0;
         double var5 = 0.0;
         if (this.bGS.ZR() > 31) {
            Vg var7 = this.bGS.cJ(31);
            if (!var7.isEmpty() && var7.aaG() && WY.getTextWithoutFormattingCodes(var7.getDisplayName()).equals("Open Reward Chest")) {
               for (String var10 : var7.dB(false)) {
                  if (var10.contains("FREE")) {
                     var5 = 0.0;
                     break;
                  }

                  if (var10.contains(" Coins")) {
                     try {
                        var5 = Double.parseDouble(WY.getTextWithoutFormattingCodes(var10.split(" Coins")[0].trim()).replace(",", ""));
                     } catch (NumberFormatException var19) {
                        LOGGER.warn("Failed to parse dungeon profit calculator price for line '" + var10 + "': " + var19.getMessage(), var19);
                     }
                     break;
                  }
               }

               for (int var23 = 10; var23 <= 16; var23++) {
                  Vg var26 = this.bGS.cJ(var23);
                  if (var26.isEmpty()) {
                     this.bmz = false;
                  } else {
                     this.bmz = true;
                     String var11 = ais.bhx.K(var26);
                     Optional var12 = var26.aaO();
                     ArrayList var13 = new ArrayList();
                     if (var12.isPresent()) {
                        VN var14 = (VN)var12.get();
                        if (var14.ej("dungeon_item_level")) {
                           int var15 = var14.ek("dungeon_item_level");
                           if (var15 > 0) {
                              var11 = var11 + ":" + var15;
                           }
                        }

                        if (var14.ej("attributes")) {
                           VN var28 = var14.en("attributes");

                           for (String var17 : var28.ady()) {
                              int var18 = var28.ek(var17);
                              var13.add(var17.toUpperCase() + "_" + var18);
                           }
                        }
                     }

                     net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var27 = ais.bhx.aGk().get(var11);
                     if (!var13.isEmpty()) {
                        Collections.sort(var13);
                        net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var29 = ais.bhx.aGk().get(var11 + "_" + String.join("_", var13));
                        if (var29 != null) {
                           var27 = var29;
                        }
                     }

                     if (var27 != null) {
                        var3 += var27.lowestBinAverage > 0.0 && !var27.bazaar ? var27.lowestBinAverage : var27.lowestBin;
                        var1 += var27.average;
                     }
                  }
               }

               this.bGT = true;
            }
         }

         if (this.bGT && this.bGS != null) {
            String var20 = "Chest Cost: ";
            String var22 = "Chest Value: ";
            String var24 = "Chest Value: ";
            switch (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonProfitCalculatorType) {
               case LOWEST_BIN:
                  var24 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var3 - var5);
                  var22 = var22 + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var3);
                  break;
               case AVERAGE:
                  var24 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var1 - var5);
                  var22 = var22 + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var1);
            }

            if (var3 - var5 < 0.0) {
               var24 = "Loss: " + WY.RED + var24;
            } else {
               var24 = "Profit: " + WY.GREEN + var24;
            }

            var20 = var20 + net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var5);
            this.bGR.clear();
            this.bGR.add(var20);
            this.bGR.add(var22);
            this.bGR.add(var24);
         }
      }
   }

   @Override
   public void reset() {
      this.bGS = null;
      this.bmz = false;
      this.bGT = false;
      bGQ = null;
      this.bGR.clear();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         bGP = false;
         if (db.minecraft.US() != null && db.minecraft.US().afN()) {
            this.bGS = (UZ)db.minecraft.UP().Zb();
            if (this.bGS.ZQ() != null) {
               String var2 = WY.getTextWithoutFormattingCodes(this.bGS.ZQ());
               bGP = var2.equals("Croesus");
            }

            if (++this.axv % 20 == 0 || this.bGU) {
               if (this.bGV) {
                  this.bGV = false;
                  if (this.bGS.ZQ() != null) {
                     String var9 = WY.getTextWithoutFormattingCodes(this.bGS.ZQ());
                     if ((var9.startsWith("The Catacombs -") || var9.startsWith("Master Mode The Catacombs - ")) && this.bGS.ZR() == 36) {
                        this.bGV = true;
                     }
                  }
               }

               if (this.bGV && !this.bmz) {
                  this.aTn();
               } else if (this.bGS != null && !this.bmz && !this.bGT) {
                  this.aTm();
               } else {
                  this.bGU = false;
               }
            }
         } else {
            this.bGR.clear();
            this.bGU = false;
            this.bGV = false;
         }
      }

      if (var1 instanceof net.badlion.a.fb) {
         this.reset();
         this.bGV = false;
      }

      if (var1 instanceof fd && ais.bhx.aGi()) {
         if (ais.bhx.aFK() == null || ais.bhx.aFK().isEmpty()) {
            return;
         }

         if (db.minecraft.US() != null && db.minecraft.US().afN()) {
            this.bGS = (UZ)db.minecraft.UP().Zb();
            if (this.bGS.ZQ() != null) {
               String var11 = WY.getTextWithoutFormattingCodes(this.bGS.ZQ());
               if (bGL.contains(var11)) {
                  this.bGU = true;
               }

               if (var11.startsWith("The Catacombs") || var11.startsWith("Master Mode The Catacombs")) {
                  this.bGV = true;
                  this.bGU = true;
               }

               return;
            }
         }
      }

      if (var1 instanceof fC || var1 instanceof fe && !db.jn.Mm()) {
         boolean var10 = db.getInstance().fD().isOpen();
         bk.b var3 = var10 ? bk.b.GUI_INGAME : bk.b.CONTAINER;
         List var4 = this.bGR;
         if (var10) {
            var4 = bGO;
         }

         this.aDY();
         if (var10 || var4.size() > 0) {
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);

            for (int var5 = 0; var5 < var4.size(); var5++) {
               int var6 = var5 * 12;
               String var7 = (String)var4.get(var5);
               MutableInt var8 = this.XI.get(var5);
               if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().fancyFont.isTrue()) {
                  db.badlionFontRenderer.a(0.0F, var6, var7, 12.0F, net.badlion.clientcommon.util.h.a.TEXT);
               } else if (db.jn.Mm()) {
                  db.jn.a(var3, var8, var7, 0, var6, -1, false);
               } else {
                  db.minecraft.UO().c(var7, 0.0F, var6, -1, false);
               }
            }
         }

         this.aDZ();
      }
   }

   private void aTn() {
      if (ais.bhx.aGi()) {
         this.bGU = false;
         String var1 = "";
         double var2 = 0.0;
         double var4 = 0.0;

         for (int var6 = 9; var6 <= 18; var6++) {
            Vg var7 = this.bGS.cJ(var6);
            if (var7.isEmpty()) {
               this.bGU = true;
            }

            if (!var7.isEmpty() && !WY.getTextWithoutFormattingCodes(var7.getDisplayName()).trim().equals("")) {
               String var8 = var7.getDisplayName();
               List var9 = var7.dB(false);
               boolean var10 = false;
               double var11 = 0.0;
               double var13 = 0.0;

               for (String var16 : var9) {
                  String var17 = WY.getTextWithoutFormattingCodes(var16);
                  if (var10) {
                     if (var17.equals("")) {
                        var10 = false;
                     } else {
                        double var18 = this.iK(var17);
                        var11 += var18;
                        var13 += var18;
                     }
                  }

                  if (var17.trim().equals("Contents")) {
                     var10 = true;
                  }

                  if (var17.trim().endsWith("Coins")) {
                     Matcher var24 = bGN.matcher(var17);
                     if (var24.matches()) {
                        String var19 = var24.group("coins").replace(",", "");

                        try {
                           int var20 = Integer.parseInt(var19);
                           var11 -= var20;
                        } catch (NumberFormatException var21) {
                           var11 = 0.0;
                        }
                     }
                  }
               }

               if (var11 >= var2) {
                  var1 = var8;
                  var2 = var11;
                  var4 = var13;
               }
            }
         }

         bGQ = var1;
         String var22 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var4);
         String var23 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.format(var2);
         this.bGR.clear();
         this.bGR.add(var1);
         this.bGR.add("Chest Value: " + var22);
         this.bGR.add(WY.GREEN + "Profit: " + var23);
      }
   }

   public static void a(float var0, float var1, Vg var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var3.isEnabled() && asw.isOnSkyblock() && var2 != null && var2.aaG()) {
         String var4 = var2.getDisplayName();
         if (bGQ != null && bGQ.equals(var4)) {
            gI.c(var0, var1, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, WY.RED.getModColor());
         }

         String var5 = WY.getTextWithoutFormattingCodes(var4);
         if (var3.highlightUnopenedCroesusChests.isTrue() && bGP && (var5.startsWith("The Catacombs") || var5.startsWith("Master Mode The Catacombs"))) {
            byte var6 = 0;

            for (String var9 : var2.dB(false)) {
               if (WY.getTextWithoutFormattingCodes(var9).trim().equals("No Chests Opened")) {
                  var6 = 0;
               }

               if (WY.getTextWithoutFormattingCodes(var9).trim().startsWith("Opened Chest: ")) {
                  var6 = 1;
               }

               if (WY.getTextWithoutFormattingCodes(var9).trim().equals("No more Chests to open!")) {
                  var6 = 2;
               }
            }

            if (var6 != 0) {
               aCN var10 = WY.RED.getModColor();
               if (var6 == 1) {
                  var10 = WY.YELLOW.getModColor();
               }

               gI.c(var0, var1, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, var10);
            }
         }
      }
   }

   private double iK(String var1) {
      Matcher var2 = bGM.matcher(var1);
      if (!var2.matches()) {
         return 0.0;
      } else {
         String var3 = var2.group("item");
         String var4 = var2.group("count");
         String var5 = var2.group("enchant");
         int var6 = 1;
         if (var4 != null) {
            try {
               var6 = Integer.parseInt(var4);
            } catch (NumberFormatException var12) {
            }
         }

         String var7 = var3;
         if (var3.equals("Enchanted Book")) {
            var7 = var3 + ";" + var5;
         }

         String var8 = ais.bhx.hb(var7);
         if (var8 != null && !var8.startsWith("ESSENCE_")) {
            double var9 = 0.0;
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C.a var11 = ais.bhx.aGk().get(var8);
            if (var11 != null) {
               switch (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().dungeonProfitCalculatorType) {
                  case LOWEST_BIN:
                     var9 += var11.lowestBinAverage > 0.0 && !var11.bazaar ? var11.lowestBinAverage : var11.lowestBin;
                     break;
                  case AVERAGE:
                     var9 += var11.average;
               }
            }

            return var9 * var6;
         } else {
            return 0.0;
         }
      }
   }

   static {
      bGO.add("Chest Cost: 10k");
      bGO.add("Chest Value: 10k");
      bGO.add(WY.GREEN + "Profit/Loss: 10k");
      bGL.add("Wood Chest");
      bGL.add("Gold Chest");
      bGL.add("Diamond Chest");
      bGL.add("Emerald Chest");
      bGL.add("Obsidian Chest");
      bGL.add("Bedrock Chest");
   }

   public static enum a {
      LOWEST_BIN(LC.cW("Lowest")),
      AVERAGE(LC.cW("Average"));

      private final String name;

      private a(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.b(this.name);
      }
   }
}
