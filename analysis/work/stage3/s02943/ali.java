package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableObject;

public class ali {
   private final transient String[] bus = new String[]{"Primary Map", "Spirit Leap Overlay", "Secondary Map"};
   private transient int but = 0;
   private final transient MutableBoolean buu = new MutableBoolean(false);
   private final transient MutableBoolean buv = new MutableBoolean(false);
   private final transient MutableBoolean buw = new MutableBoolean(false);
   private final transient MutableBoolean bux = new MutableBoolean(false);
   private final transient MutableBoolean buy = new MutableBoolean(false);
   private final transient MutableBoolean buz = new MutableBoolean(false);
   private final transient MutableBoolean buA = new MutableBoolean(false);
   private final transient MutableBoolean buB = new MutableBoolean(false);
   @aBP
   public alj[] renderContexts = new alj[3];
   @aBP
   public MutableBoolean boxWitherDoors = new MutableBoolean(false);
   @aBP
   public MutableBoolean enableSpiritLeapOverlay = new MutableBoolean(false);
   @aBP
   public MutableBoolean leapMapSameAsPrimary = new MutableBoolean(true);
   @aBP
   public MutableBoolean clearedRoomInfo = new MutableBoolean(true);
   @aBP
   public MutableBoolean roomClearTime = new MutableBoolean(true);
   private transient boolean buC = false;

   public void a(YQ var1, ais var2) {
      if (this.renderContexts[0] == null) {
         this.reset();
      }

      if (this.but == 1 && this.enableSpiritLeapOverlay.isFalse()) {
         this.but = 0;
      }

      alo var3;
      var1.a(
         var3 = new alo(
            new Ze<>(
               LC.b("Dungeon Map Options For: "), this.but, this.enableSpiritLeapOverlay.isTrue() ? new Integer[]{0, 1, 2} : new Integer[]{0, 2}, var2x -> {
                  this.but = var2x;
                  var2.refreshSettingsPage();
               }, var1x -> this.bus[var1x]
            ),
            (MutableBoolean)null,
            null
         )
      );
      alj var4 = this.fx(this.but);
      if (!var4.aKE()) {
         String var5 = this.but == 0 ? LC.b("Enable Map") : LC.b("Enable Secondary Map");
         var3.b(new Zh(var5, var4.renderMap, var2.refreshSettings));
      } else {
         var3.b(new Zh(LC.b("Spirit Leap Matches Primary"), this.leapMapSameAsPrimary, var2.refreshSettings));
      }

      if (var4.aKE() && this.leapMapSameAsPrimary.isFalse() || !var4.aKE() && var4.renderMap.isTrue()) {
         alo var11;
         var3.b(var11 = new alo(new Ze<>(LC.b("Map Style"), var4.mapStyle.getValue(), alu.values(), var2x -> {
            var4.mapStyle.setValue(var2x);
            var2.refreshSettingsPage();
         }), this.buu, var2::refreshSettingsPage));
         alo var6;
         var11.b(var6 = new alo(new Zj(LC.b("Border Color"), var4.borderColor).aoK(), this.buA, var2::refreshSettingsPage));
         var6.b(new Zl(LC.b("Border Width"), var4.mapBorderWidth, 0.0F, 5.0F, 0.5F));
         var11.b(new Zj(LC.b("Background Color"), var4.backgroundColor).aoK());
         if (var4.mapStyle.getValue() == alu.CUSTOM) {
            var11.b(
               new Zl(LC.b("Room Gap"), var4.roomGapPercent, 0.0F, 100.0F, 5.0F),
               new Zl(LC.b("Door width"), var4.doorWidthPercent, 0.0F, 100.0F, 5.0F),
               new Zj(LC.b("Room Color - Normal"), var4.normalRoomColor).aoK(),
               new Zj(LC.b("Room Color - Spawn"), var4.spawnRoomColor).aoK(),
               new Zj(LC.b("Room Color - Puzzle"), var4.puzzleRoomColor).aoK(),
               new Zj(LC.b("Room Color - Miniboss"), var4.minibossRoomColor).aoK(),
               new Zj(LC.b("Room Color - Fairy"), var4.fairyRoomColor).aoK(),
               new Zj(LC.b("Room Color - Blood"), var4.bloodRoomColor).aoK(),
               new Zj(LC.b("Room Color - Trap"), var4.trapRoomColor).aoK(),
               new Zj(LC.b("Room Color - Unknown"), var4.unknownRoomColor).aoK(),
               new Zj(LC.b("Door Color - Wither"), var4.witherRoomColor).aoK()
            );
         }

         alo var7;
         var3.b(var7 = new alo(new Ze<>(LC.b("Tick Style"), var4.tickStyle.getValue(), alv.knownRoomValues(), var2x -> {
            var4.tickStyle.setValue(var2x);
            var2.refreshSettingsPage();
         }), this.buv, var2::refreshSettingsPage));
         if (var4.tickStyle.getValue() == alv.ROOM_NAME || var4.tickStyle.getValue() == alv.SECRETS || var4.tickStyle.getValue() == alv.SECRETS_AND_NAME) {
            alo var8;
            var7.b(
               var8 = new alo(
                  new Ze<>(
                     LC.b("Secondary Tick Style"),
                     var4.tickStyleSecondary.getValue(),
                     alv.unknownRoomValues(),
                     var1x -> var4.tickStyleSecondary.setValue(var1x),
                     LC.b("Secondary style is used when the exact room has not been identified yet.")
                  ),
                  this.buw,
                  var2::refreshSettingsPage
               )
            );
            var8.b(new Zh(LC.b("Use Secondary Tick Style For Completed Rooms"), var4.secondaryForCompleted));
         }

         var7.b(new Ze<>(LC.b("Puzzle Tick Style"), var4.tickStylePuzzle.getValue(), alv.knownRoomValues(), var1x -> var4.tickStylePuzzle.setValue(var1x)));
         var7.hC(LC.b("Advanced"));
         var7.b(
            new Zh(LC.b("Center Checkmarks"), var4.centerTicks),
            new Zh(LC.b("Show Over Heads"), var4.tickOverHeads),
            new Zl(LC.b("Tick Scale"), var4.tickScale, 0.0F, 100.0F, 10.0F)
         );
         alo var12;
         var3.b(var12 = new alo(new Ze<>(LC.b("Player Heads"), var4.showHeads.getValue(), alt.values(), var2x -> {
            var4.showHeads.setValue(var2x);
            var2.refreshSettingsPage();
         }), this.bux, var2::refreshSettingsPage));
         var12.b(new Zl(LC.b("Head Scale"), var4.headScale, 1.0F, 6.0F, 0.5F));
         if (var4.showHeads.getValue() != alt.ICONS && var4.showHeads.getValue() != alt.OFF) {
            alo var9;
            var12.b(var9 = new alo(new Ze<>(LC.b("Head Border"), var4.headBorder.getValue(), alp.values(), var2x -> {
               var4.headBorder.setValue(var2x);
               var2.refreshSettingsPage();
            }), this.buy, var2::refreshSettingsPage));
            if (var4.headBorder.getValue() != alp.NONE) {
               var9.b(new Zl(LC.b("Head Border Thickness"), var4.headBorderThickness, 0.0F, 2.0F, 0.25F));
            }

            if (var4.headBorder.getValue() == alp.SINGLE_COLOR) {
               if (var4.showHeads.getValue() != alt.SELF_ICON) {
                  var9.b(new Zj(LC.b("Self Border Color"), var4.selfHeadColor).aoK());
               }

               var9.b(new Zj(LC.b("Others Border Color"), var4.othersHeadColor).aoK());
            }

            if (var4.headBorder.getValue() == alp.CLASS_COLORS) {
               var9.b(
                  new Zj(LC.b("Archer Border Color"), var4.archerHeadColor).aoK(),
                  new Zj(LC.b("Mage Border Color"), var4.mageHeadColor).aoK(),
                  new Zj(LC.b("Berserk Border Color"), var4.berzHeadColor).aoK(),
                  new Zj(LC.b("Tank Border Color"), var4.tankHeadColor).aoK(),
                  new Zj(LC.b("Healer Border Color"), var4.healerHeadColor).aoK()
               );
            }
         }

         if (!var4.aKE()) {
            var12.b(new Ze<>(LC.b("Player Names On Map"), var4.playerNames.getValue(), alq.values(), var2x -> {
               var4.playerNames.setValue(var2x);
               var2.refreshSettingsPage();
            }));
            alo var13;
            var3.b(var13 = new alo(new Ze<>(LC.b("Score Under Map Style"), var4.scoreInfo.getValue(), als.values(), var2x -> {
               var4.scoreInfo.setValue(var2x);
               var2.refreshSettingsPage();
            }), this.buz, var2::refreshSettingsPage));
            if (var4.scoreInfo.getValue() == als.SIMPLIFIED) {
               var13.b(new Zh(LC.b("Show 'Mimic:' Before Tick/Cross"), var4.scoreInfoSimplifiedShowMimicText));
            }

            var3.hC("Other");
            alo var10 = new alo(new Zh(LC.b("Spinny Map"), var4.spinnyMap, var2.refreshSettings), this.buB, var2::refreshSettingsPage);
            if (var4.spinnyMap.isTrue()) {
               var10.b(new Zh(LC.b("Orient Icons"), var4.orientIcons));
            }

            var3.b(
               new Zh(LC.b("Show Map In Boss"), var4.showInBoss),
               new Zh(LC.b("Show Tabs On Map"), var4.showTabs),
               var10,
               new Zh(LC.b("Centered Map"), var4.centeredMap),
               new Ze<>(LC.b("Current Room Info"), var4.currentRoomInfo.getValue(), alr.values(), var1x -> var4.currentRoomInfo.setValue(var1x))
            );
         }
      }

      var1.a(
         new Zh(LC.b("Spirit Leap Overlay"), this.enableSpiritLeapOverlay, var2.refreshSettings),
         new Zh(LC.b("Box Wither Doors"), this.boxWitherDoors),
         new Zh(LC.b("Room Clear Time (Puzzle/Trap/Blood/MiniBoss)"), this.roomClearTime),
         new Zh(LC.b("Dungeon Clear Breakdown"), LC.b("Gives info about how much each person contributed at the end of the run."), this.clearedRoomInfo)
      );
   }

   public void reset() {
      this.enableSpiritLeapOverlay.setValue(false);
      this.boxWitherDoors.setValue(false);
      this.roomClearTime.setValue(true);
      this.leapMapSameAsPrimary.setValue(true);
      this.clearedRoomInfo.setValue(true);
      this.renderContexts[0] = this.aKw();
      this.renderContexts[1] = this.aKx();
      this.renderContexts[2] = this.aKy();
   }

   private alj aKw() {
      return new alj();
   }

   private alj aKx() {
      alj var1 = new alj();
      if (this.leapMapSameAsPrimary.isTrue()) {
         var1 = this.renderContexts[0].aKG();
      }

      this.a(var1);
      return var1;
   }

   private alj aKy() {
      alj var1 = new alj();
      var1.spinnyMap.setValue(true);
      var1.centeredMap.setValue(true);
      var1.renderMap.setValue(false);
      var1.scoreInfo.setValue(als.NONE);
      var1.showTabs.setValue(false);
      var1.showInBoss.setValue(false);
      return var1;
   }

   private void a(alj var1) {
      var1.showTabs = new net.badlion.clientcommon.util.az(false);
      var1.scoreInfo = new MutableObject(als.NONE);
      var1.playerNames = new MutableObject(alq.ALWAYS);
      var1.spinnyMap = new net.badlion.clientcommon.util.az(false);
      var1.centeredMap = new net.badlion.clientcommon.util.az(false);
      var1.aKF();
   }

   public alj fx(int var1) {
      if (this.renderContexts[0] == null) {
         this.reset();
      }

      if (this.renderContexts[0].mapStyle.getValue() == null) {
         this.renderContexts[0].mapStyle.setValue(alu.LEGAL_MAP);
      }

      if (!this.buC && var1 == 1 && this.leapMapSameAsPrimary.isTrue()) {
         this.buC = true;
         this.aKx();
      }

      if (var1 == 1) {
         this.renderContexts[1].aKF();
      }

      return this.renderContexts[var1];
   }
}
