package net.badlion.a;
import mc.*;

import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableObject;

public class alj {
   private static final Map<alL, aCN> buD = new alk(alL.class);
   private static final Map<alL, aCN> buE = new all(alL.class);
   private static final aCN buF = new aCN(-10734578);
   @aBP
   public MutableBoolean renderMap = new MutableBoolean(true);
   @aBP
   public MutableObject<alu> mapStyle = new MutableObject(alu.LEGAL_MAP);
   @aBP
   public MutableObject<alt> showHeads = new MutableObject(alt.HEADS);
   @aBP
   public MutableObject<alp> headBorder = new MutableObject(alp.CLASS_COLORS);
   @aBP
   public MutableDouble headBorderThickness = new MutableDouble(1.0);
   @aBP
   public MutableDouble headScale = new MutableDouble(4.0);
   @aBP
   public MutableDouble tickScale = new MutableDouble(80.0);
   @aBP
   public MutableObject<alv> tickStyle = new MutableObject(alv.SECRETS);
   @aBP
   public MutableObject<alv> tickStyleSecondary = new MutableObject(alv.FANCY);
   @aBP
   public MutableObject<alv> tickStylePuzzle = new MutableObject(alv.ROOM_NAME);
   @aBP
   public MutableBoolean secondaryForCompleted = new MutableBoolean(true);
   @aBP
   public MutableBoolean tickOverHeads = new MutableBoolean(false);
   @aBP
   public MutableBoolean centerTicks = new MutableBoolean(true);
   @aBP
   public MutableObject<alq> playerNames = new MutableObject(alq.LEAP_HELD);
   @aBP
   public MutableObject<alr> currentRoomInfo = new MutableObject(alr.OFF);
   @aBP
   public MutableObject<als> scoreInfo = new MutableObject(als.SIMPLIFIED);
   @aBP
   public MutableBoolean scoreInfoSimplifiedShowMimicText = new MutableBoolean(true);
   @aBP
   public MutableBoolean showInBoss = new MutableBoolean(true);
   @aBP
   public MutableBoolean showTabs = new MutableBoolean(true);
   @aBP
   public MutableBoolean spinnyMap = new MutableBoolean(false);
   @aBP
   public MutableBoolean orientIcons = new MutableBoolean(true);
   @aBP
   public MutableBoolean centeredMap = new MutableBoolean(false);
   @aBP
   public aCN borderColor = new aCN(-16777216);
   @aBP
   public aCN backgroundColor = new aCN(1426063360);
   @aBP
   public aCN normalRoomColor = new aCN(-9288933);
   @aBP
   public aCN spawnRoomColor = new aCN(-16745472);
   @aBP
   public aCN puzzleRoomColor = new aCN(-5092136);
   @aBP
   public aCN minibossRoomColor = new aCN(-1710797);
   @aBP
   public aCN fairyRoomColor = new aCN(-884827);
   @aBP
   public aCN bloodRoomColor = new aCN(-65536);
   @aBP
   public aCN trapRoomColor = new aCN(-2588877);
   @aBP
   public aCN unknownRoomColor = new aCN(-12500671);
   @aBP
   public aCN witherRoomColor = new aCN(-16777216);
   @aBP
   public MutableDouble roomGapPercent = new MutableDouble(20.0);
   @aBP
   public MutableDouble mapBorderWidth = new MutableDouble(1.5);
   @aBP
   public MutableDouble doorWidthPercent = new MutableDouble(30.0);
   @aBP
   public aCN selfHeadColor = new aCN(-16777216);
   @aBP
   public aCN othersHeadColor = new aCN(-16777216);
   @aBP
   public aCN mageHeadColor = new aCN(-12135726);
   @aBP
   public aCN healerHeadColor = new aCN(-1030416);
   @aBP
   public aCN archerHeadColor = new aCN(-14767566);
   @aBP
   public aCN tankHeadColor = new aCN(-6908266);
   @aBP
   public aCN berzHeadColor = new aCN(-65536);
   private transient boolean buG = false;

   public double aKz() {
      return this.mapBorderWidth.getValue();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private double aKA() {
      switch ((alu)this.mapStyle.getValue()) {
         case HYPIXEL:
            return 25.0;
         case LEGAL_MAP:
            return 23.0;
         default:
            return this.roomGapPercent.getValue();
      }
   }

   public double c(alw var1) {
      double var2 = this.aKA();
      return (100.0 - this.aKz() * 2.0) / Math.max(var1.aKT(), var1.aKU()) * (100.0 - var2) / 100.0;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public double d(alw var1) {
      double var2;
      switch ((alu)this.mapStyle.getValue()) {
         case HYPIXEL:
            var2 = 42.0;
            break;
         case LEGAL_MAP:
            var2 = 33.0;
            break;
         default:
            var2 = this.doorWidthPercent.getValue();
      }

      return this.c(var1) * var2 / 100.0;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void tickColors() {
      this.borderColor.awq();
      this.backgroundColor.awq();
      switch ((alu)this.mapStyle.getValue()) {
         case HYPIXEL:
            for (aCN var4 : buD.values()) {
               var4.awq();
            }
            break;
         case LEGAL_MAP:
            for (aCN var2 : buE.values()) {
               var2.awq();
            }

            buF.awq();
            break;
         case CUSTOM:
            this.normalRoomColor.awq();
            this.spawnRoomColor.awq();
            this.puzzleRoomColor.awq();
            this.minibossRoomColor.awq();
            this.fairyRoomColor.awq();
            this.bloodRoomColor.awq();
            this.trapRoomColor.awq();
            this.unknownRoomColor.awq();
            this.witherRoomColor.awq();
      }

      this.selfHeadColor.awq();
      this.othersHeadColor.awq();
      this.mageHeadColor.awq();
      this.healerHeadColor.awq();
      this.archerHeadColor.awq();
      this.tankHeadColor.awq();
      this.berzHeadColor.awq();
   }

   public double e(alw var1) {
      double var2 = this.aKA();
      return (100.0 - this.aKz() * 2.0) / Math.max(var1.aKT(), var1.aKU()) * var2 / 100.0;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public aCN a(alL var1, boolean var2) {
      switch ((alu)this.mapStyle.getValue()) {
         case HYPIXEL:
            return buD.get(var1);
         case LEGAL_MAP:
            if (var2 && var1 == alL.NORMAL) {
               return buF;
            }

            return buE.get(var1);
         case CUSTOM:
            switch (var1) {
               case SPAWN:
                  return this.spawnRoomColor;
               case NORMAL:
                  return this.normalRoomColor;
               case PUZZLE:
                  return this.puzzleRoomColor;
               case MINIBOSS:
                  return this.minibossRoomColor;
               case FAIRY:
                  return this.fairyRoomColor;
               case BLOOD:
                  return this.bloodRoomColor;
               case TRAP:
                  return this.trapRoomColor;
               case UNKNOWN:
                  return this.unknownRoomColor;
               case WITHER:
                  return this.witherRoomColor;
            }
         default:
            return null;
      }
   }

   public boolean aKB() {
      if (this.playerNames.getValue() != alq.LEAP_HELD) {
         return this.playerNames.getValue() == alq.ALWAYS;
      } else {
         UP var1 = db.minecraft.UP();
         if (var1 == null) {
            return false;
         } else {
            Vg var2 = var1.YD();
            if (var2 == null) {
               return false;
            } else {
               String var3 = asA.ad(var2);
               return "SPIRIT_LEAP".equals(var3) || "INFINITE_SPIRIT_LEAP".equals(var3);
            }
         }
      }
   }

   public boolean aKC() {
      return this.tickStyle.getValue() != alv.SECRETS && this.tickStyle.getValue() != alv.ROOM_NAME && this.tickStyle.getValue() != alv.SECRETS_AND_NAME
         || this.tickStyleSecondary.getValue() != alv.NONE;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public alh f(alH var1) {
      alv var2;
      if (var1.aLA() != alL.PUZZLE) {
         boolean var3 = this.aKD();
         if (var3 && var1.aLJ() != -1 && (var1.aLJ() != var1.aLI() || !this.secondaryForCompleted.isTrue())) {
            return null;
         }

         var2 = var3 ? (alv)this.tickStyleSecondary.getValue() : (alv)this.tickStyle.getValue();
      } else {
         var2 = (alv)this.tickStylePuzzle.getValue();
      }

      switch (var2) {
         case FANCY:
            switch (var1.aLG()) {
               case COMPLETED:
                  return alh.FANCY_GREEN;
               case CLEARED:
                  return alh.FANCY_WHITE;
               case ADJACENT:
                  return alh.FANCY_UNKNOWN;
               case FAILED:
                  return alh.FANCY_CROSS;
            }
         case HIGHRES:
            switch (var1.aLG()) {
               case COMPLETED:
                  return alh.HIGHRES_GREEN;
               case CLEARED:
                  return alh.HIGHRES_WHITE;
               case ADJACENT:
                  return alh.HIGHRES_UNKNOWN;
               case FAILED:
                  return alh.HIGHRES_CROSS;
            }
         case HYPIXEL_OLD:
            switch (var1.aLG()) {
               case COMPLETED:
                  return alh.HYPIXEL_OLD_GREEN;
               case CLEARED:
                  return alh.HYPIXEL_OLD_WHITE;
               case ADJACENT:
                  return alh.HYPIXEL_OLD_UNKNOWN;
               case FAILED:
                  return alh.HYPIXEL_OLD_CROSS;
            }
         case HYPIXEL_NEW:
            switch (var1.aLG()) {
               case COMPLETED:
                  return alh.HYPIXEL_NEW_GREEN;
               case CLEARED:
                  return alh.HYPIXEL_NEW_WHITE;
               case ADJACENT:
                  return alh.HYPIXEL_NEW_UNKNOWN;
               case FAILED:
                  return alh.HYPIXEL_NEW_CROSS;
            }
         default:
            return null;
      }
   }

   public double f(alw var1) {
      return this.c(var1) * this.tickScale.getValue() / 100.0;
   }

   public boolean aKD() {
      return this.tickStyle.getValue() == alv.ROOM_NAME || this.tickStyle.getValue() == alv.SECRETS || this.tickStyle.getValue() == alv.SECRETS_AND_NAME;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public aCN b(alB var1) {
      if (this.headBorder.getValue() == alp.CLASS_COLORS) {
         akA var2 = var1.aJD();
         if (var2 != null) {
            switch (var2) {
               case MAGE:
                  return this.mageHeadColor;
               case TANK:
                  return this.tankHeadColor;
               case ARCHER:
                  return this.archerHeadColor;
               case HEALER:
                  return this.healerHeadColor;
               case BERSERKER:
                  return this.berzHeadColor;
            }
         }
      }

      return var1.lb() ? this.selfHeadColor : this.othersHeadColor;
   }

   public boolean aKE() {
      return this.buG;
   }

   public void aKF() {
      this.buG = true;
   }

   public alj aKG() {
      alj var1 = new alj();
      var1.renderMap = this.renderMap;
      var1.mapStyle = this.mapStyle;
      var1.showHeads = this.showHeads;
      var1.headBorder = this.headBorder;
      var1.headBorderThickness = this.headBorderThickness;
      var1.headScale = this.headScale;
      var1.tickScale = this.tickScale;
      var1.tickStyle = this.tickStyle;
      var1.tickStyleSecondary = this.tickStyleSecondary;
      var1.tickStylePuzzle = this.tickStylePuzzle;
      var1.secondaryForCompleted = this.secondaryForCompleted;
      var1.tickOverHeads = this.tickOverHeads;
      var1.centerTicks = this.centerTicks;
      var1.playerNames = this.playerNames;
      var1.currentRoomInfo = this.currentRoomInfo;
      var1.scoreInfo = this.scoreInfo;
      var1.scoreInfoSimplifiedShowMimicText = this.scoreInfoSimplifiedShowMimicText;
      var1.showInBoss = this.showInBoss;
      var1.showTabs = this.showTabs;
      var1.spinnyMap = this.spinnyMap;
      var1.orientIcons = this.orientIcons;
      var1.centeredMap = this.centeredMap;
      var1.borderColor = this.borderColor;
      var1.backgroundColor = this.backgroundColor;
      var1.normalRoomColor = this.normalRoomColor;
      var1.spawnRoomColor = this.spawnRoomColor;
      var1.puzzleRoomColor = this.puzzleRoomColor;
      var1.minibossRoomColor = this.minibossRoomColor;
      var1.fairyRoomColor = this.fairyRoomColor;
      var1.bloodRoomColor = this.bloodRoomColor;
      var1.trapRoomColor = this.trapRoomColor;
      var1.unknownRoomColor = this.unknownRoomColor;
      var1.witherRoomColor = this.witherRoomColor;
      var1.roomGapPercent = this.roomGapPercent;
      var1.mapBorderWidth = this.mapBorderWidth;
      var1.doorWidthPercent = this.doorWidthPercent;
      var1.selfHeadColor = this.selfHeadColor;
      var1.othersHeadColor = this.othersHeadColor;
      var1.mageHeadColor = this.mageHeadColor;
      var1.healerHeadColor = this.healerHeadColor;
      var1.archerHeadColor = this.archerHeadColor;
      var1.tankHeadColor = this.tankHeadColor;
      var1.berzHeadColor = this.berzHeadColor;
      return var1;
   }
}
