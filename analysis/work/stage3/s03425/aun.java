package net.badlion.a;
import mc.*;

import java.util.Locale;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class aun extends auv<aun.b> {
   @aBP
   private final MutableBoolean showBowStats = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showBowAccuracy = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showMeleeStats = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showMeleeAccuracy = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showBridgeGoals = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showAverageGoalPerGame = new MutableBoolean(true);
   @aBP
   private final MutableBoolean renderTotalShots = new MutableBoolean(true);
   @aBP
   private final MutableBoolean renderTotalMelee = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showRankInfo = new MutableBoolean(true);

   public aun() {
      super("Duels");
      this.lastGameMode = aun.b.UHCDEATHMATCH;
   }

   @Override
   public String[] biq() {
      String[] var1 = new String[aun.a.values().length];

      for (aun.a var5 : aun.a.values()) {
         var1[var5.ordinal()] = var5.fieldName;
      }

      return var1;
   }

   @Override
   public String[] bir() {
      String[] var1 = new String[aun.b.values().length];

      for (aun.b var5 : aun.b.values()) {
         var1[var5.ordinal()] = var5.fieldName;
      }

      return var1;
   }

   @Override
   public void a(auD var1, boolean var2, aCN var3) {
      if (this.lastGameMode == aun.b.BOWSPLEEF) {
         this.chT.a(var1, var2, var3, true, false, true);
      } else {
         this.chT.a(var1, var2, var3, false);
      }

      if (this.lastGameMode.tracksBow) {
         int var4 = var1.c(aun.a.BOWHITS);
         int var5 = var1.c(aun.a.BOWSHOTS) - var4;
         if (this.showBowStats.getValue()) {
            this.acc += 12;
            this.chT.a(var4, var5, LC.b("Bow Hits") + ": ", LC.b("Bow Misses") + ": ", var3, this.renderTotalShots.getValue());
         }

         if (this.showBowAccuracy.getValue()) {
            this.acc += 12;
            float var6 = (float)var4 / (var4 + var5);
            this.chT.a(2, LC.b("Bow Accuracy") + ": ", var3, this.chT.dx(var6 * 100.0F) + "%");
         }
      }

      if (this.lastGameMode.tracksMelee) {
         int var7 = var1.c(aun.a.MELEEHITS);
         int var10 = var1.c(aun.a.MELEESWINGS) - var7;
         if (this.showMeleeStats.getValue()) {
            this.acc += 12;
            this.chT.a(var7, var10, LC.b("Melee Hits") + ": ", LC.b("Melee Misses") + ": ", var3, this.renderTotalMelee.getValue());
         }

         if (this.showMeleeAccuracy.getValue()) {
            this.acc += 12;
            float var16 = (float)var7 / (var7 + var10);
            this.chT.a(2, LC.b("Melee Accuracy") + ": ", var3, this.chT.dx(var16 * 100.0F) + "%");
         }
      }

      if (this.lastGameMode == aun.b.BRIDGE) {
         int var8 = var1.c(aun.a.GOALS);
         if (this.showBridgeGoals.getValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Bridge Goals") + ": ", var3, "" + var8);
         }

         if (this.showAverageGoalPerGame.getValue()) {
            this.acc += 12;
            int var11 = var1.c(net.badlion.a.aum.WINS) + var1.c(net.badlion.a.aum.LOSSES);
            float var17 = (float)var8 / var11;
            this.chT.a(2, LC.b("Average Goals Per game") + ": ", var3, this.chT.dx(var17));
         }
      }

      if (this.lastGameMode != aun.b.GENERAL && this.showRankInfo.getValue() && !var2) {
         Pair var9 = this.hk(var1.c(net.badlion.a.aum.WINS));
         this.acc += 12;
         float var12 = this.chT.a(2.0F, LC.b("Current Rank:") + " ", var3);
         var12 += this.chT.a(2.0F + var12, (String)var9.getA(), this.chT.numberColorText);
         this.chT.width = Math.max((int)var12, this.chT.width);
         this.acc += 12;
         var12 = this.chT.a(2.0F, LC.b("Rank Progress:") + " ", var3);
         var12 += this.chT.a(2.0F + var12, this.chT.dx((float)((Double)var9.getB() * 100.0)) + "%", this.chT.numberColorText);
         this.chT.width = Math.max((int)var12, this.chT.width);
      }
   }

   @Override
   public void ahU() {
      this.showBowStats.setValue(true);
      this.showBowAccuracy.setValue(true);
      this.showMeleeStats.setValue(true);
      this.showMeleeAccuracy.setValue(true);
      this.showBridgeGoals.setValue(true);
      this.showAverageGoalPerGame.setValue(true);
      this.renderTotalShots.setValue(true);
      this.renderTotalMelee.setValue(true);
      this.showRankInfo.setValue(true);
      this.lastGameMode = aun.b.UHCDEATHMATCH;
   }

   @Override
   public void b(YQ var1) {
      var1.a(
         new Zh(LC.b("Show Bow Stats"), this.showBowStats),
         new Zh(LC.b("Show Bow Accuracy"), this.showBowAccuracy),
         new Zh(LC.b("Show Bow Misses"), this.renderTotalShots),
         new Zh(LC.b("Show Melee Stats"), this.showMeleeStats),
         new Zh(LC.b("Show Melee Accuracy"), this.showMeleeAccuracy),
         new Zh(LC.b("Show Melee Misses"), this.renderTotalMelee),
         new Zh(LC.b("Show Bridge Goals"), this.showBridgeGoals),
         new Zh(LC.b("Show Rank Info"), this.showRankInfo)
      );
   }

   @Override
   public void c(YQ var1) {
   }

   @Override
   public void kQ(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);

      for (aun.b var5 : aun.b.values()) {
         if (var5 != aun.b.GENERAL) {
            String var6 = var5.fieldName.substring(0, var5.fieldName.length() - 1);
            if (var1.contains(var6)) {
               this.lastGameMode = var5;
               break;
            }
         }
      }
   }

   @Override
   public String getPrefix() {
      return this.lastGameMode.fieldName;
   }

   public String a(aun.b var1) {
      String var2 = LC.b("Duels");
      switch (var1) {
         case BOW:
            return LC.b("Bow Duels");
         case CLASSIC:
            return LC.b("Classic");
         case OPDUELS:
            return LC.b("OP Duels");
         case OPDOUBLES:
            return LC.b("OP Doubles");
         case NODEBUFF:
            return LC.b("No Debuff");
         case BLITZ:
            return LC.b("Blitz");
         case BOWSPLEEF:
            return LC.b("Bow Spleef");
         case BRIDGE:
            return LC.b("Bridge");
         case COMBO:
            return LC.b("Combo");
         case MEGAWALLS:
            return LC.b("Mega Walls");
         case SKYWARS:
            return LC.b("Skywars");
         case SUMO:
            return LC.b("Sumo");
         case UHC:
            return LC.b("UHC");
         case UHCDEATHMATCH:
            return LC.b("UHC Deathmatch");
         default:
            return var2;
      }
   }

   public Pair<String, Double> hk(int var1) {
      String var2 = "";
      int[] var3 = new int[]{50, 100, 250, 500, 1000, 2000, 5000, 10000};
      int var4 = -1;

      label34:
      for (int var5 = var3.length - 1; var5 > -1; var5--) {
         int var6 = var3[var5];
         if (var1 >= var6) {
            var4 = var5;
            switch (var5) {
               case 0:
                  var2 = var2 + LC.b("Rookie");
                  break label34;
               case 1:
                  var2 = var2 + LC.b("Iron");
                  break label34;
               case 2:
                  var2 = var2 + LC.b("Gold");
                  break label34;
               case 3:
                  var2 = var2 + LC.b("Diamond");
                  break label34;
               case 4:
                  var2 = var2 + LC.b("Master");
                  break label34;
               case 5:
                  var2 = var2 + LC.b("Legend");
                  break label34;
               case 6:
                  var2 = var2 + LC.b("Grandmaster");
                  break label34;
               case 7:
                  var2 = var2 + LC.b("Godlike");
               default:
                  break label34;
            }
         }
      }

      int[] var12 = new int[]{10, 30, 50, 100, 200, 600, 1000, 2000};
      String[] var13 = new String[]{"II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X"};
      double var7;
      if (var4 != -1) {
         int var9 = var12[var4];
         int var10 = var1 - var3[var4];
         var7 = (double)(var10 % var9) / var9;
         int var11 = var10 / var9 - 1;
         if (var11 >= 0) {
            var2 = var2 + " " + var13[var11];
         }
      } else {
         var2 = var2 + LC.b("Unranked");
         var7 = var1 / 50.0;
      }

      return Pair.of(var2, var7);
   }

   @Override
   public boolean hh(int var1) {
      if (var1 == aun.a.BOWHITS.ordinal() || var1 == aun.a.BOWSHOTS.ordinal()) {
         return this.lastGameMode.tracksBow;
      } else {
         return var1 == aun.a.MELEEHITS.ordinal() || var1 == aun.a.MELEESWINGS.ordinal()
            ? this.lastGameMode.tracksMelee
            : var1 <= aun.a.LOSSES.ordinal() || var1 == aun.a.WINSTREAK.ordinal();
      }
   }

   static enum a {
      KILLS("kills"),
      DEATHS("deaths"),
      WINS("wins"),
      LOSSES("losses"),
      COINS("coins"),
      WINSTREAK("current_winstreak"),
      BOWHITS("bow_hits"),
      BOWSHOTS("bow_shots"),
      MELEEHITS("melee_hits"),
      MELEESWINGS("melee_swings"),
      GOALS("goals");

      public String fieldName;

      private a(String var3) {
         this.fieldName = var3;
      }
   }

   static enum b {
      GENERAL("", true, false),
      BOW("bow_duel_", true, false),
      CLASSIC("classic_duel_", true, true),
      OPDUELS("op_duel_", false, true),
      OPDOUBLES("op_doubles_", false, true),
      NODEBUFF("potion_duel_", false, true),
      BLITZ("blitz_duel_", false, true),
      COMBO("combo_duel_", false, true),
      SUMO("sumo_duel_", false, true),
      UHC("uhc_duel_", true, true),
      SKYWARS("sw_duel_", false, true),
      MEGAWALLS("mw_duel_", true, true),
      BOWSPLEEF("bowspleef_duel_", false, false),
      BRIDGE("bridge_duel_", true, true),
      UHCDEATHMATCH("uhc_meetup_", true, true);

      String fieldName;
      boolean tracksBow;
      boolean tracksMelee;

      private b(String var3, boolean var4, boolean var5) {
         this.fieldName = var3;
         this.tracksBow = var4;
         this.tracksMelee = var5;
      }
   }
}
