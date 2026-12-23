package net.badlion.a;
import mc.*;

import java.util.Locale;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class auk extends auv<auk.a> {
   @aBP
   protected MutableBoolean showLevelStats = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showFinalKillStats = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showFinalKillStatsSession = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showBedStats = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showBedStatsSession = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showBedsRatio = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showFKDRatio = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showFKDRationSession = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showBedsRatioSession = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showLevelsGained = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showExperiencedGained = new MutableBoolean(true);
   private final transient String chg = LC.cW("Show Level Info");
   private final transient String chh = LC.cW("Show Final Kill Stats");
   private final transient String chi = LC.cW("Show FKDR");
   private final transient String chj = LC.cW("Show Bed Stats");
   private final transient String chk = LC.cW("Show B/L Ratio");
   private final transient String chl = LC.cW("Show Levels Gained");
   private final transient String chm = LC.cW("Show Experience Gained");

   public auk() {
      super("Bedwars");
      this.lastGameMode = auk.a.GENERAL;
   }

   @Override
   public String[] biq() {
      String[] var1 = new String[auk.b.values().length];

      for (auk.b var5 : auk.b.values()) {
         var1[var5.ordinal()] = var5.fieldName;
      }

      return var1;
   }

   @Override
   public String[] bir() {
      String[] var1 = new String[auk.a.values().length];

      for (auk.a var5 : auk.a.values()) {
         var1[var5.ordinal()] = var5.gameModeName;
      }

      return var1;
   }

   @Override
   public void a(auD var1, boolean var2, aCN var3) {
      int var5 = var1.c(auk.b.BEDSLOST);
      float var6 = var1.d(auk.b.BEDSBROKEN) / var5;
      if (Float.isInfinite(var6)) {
         var6 = var1.d(auk.b.BEDSBROKEN);
      }

      int var7 = var1.c(auk.b.FINALDEATHS);
      float var8 = var1.d(auk.b.FINALKILLS) / var7;
      if (Float.isInfinite(var8)) {
         var8 = var1.d(auk.b.FINALKILLS);
      }

      String var9 = auk.b.EXPERIENCE.fieldName;
      this.chT.b(var1, var2, var3);
      if (this.showFinalKillStats.getValue() && !var2 || var2 && this.showFinalKillStatsSession.getValue()) {
         this.acc += 12;
         this.chT
            .a(
               var1.c(auk.b.FINALKILLS),
               var8,
               LC.b("Final Kills") + ": ",
               " FK/D: ",
               this.chT.cq("F"),
               "",
               var3,
               var2 ? this.showFKDRationSession.getValue() : this.showFKDRatio.getValue()
            );
      }

      if (this.showBedStats.getValue() && !var2 || var2 && this.showBedStatsSession.getValue()) {
         this.acc += 12;
         this.chT
            .a(
               var1.c(auk.b.BEDSBROKEN),
               var6,
               LC.b("Beds Broken") + ": ",
               " B/L: ",
               var3,
               var2 ? this.showBedsRatioSession.getValue() : this.showBedsRatio.getValue()
            );
      }

      if (this.showLevelStats.getValue() && !var2) {
         this.acc += 12;
         if (this.chT.chD.has(var9)) {
            Pair var10 = this.hj(this.chT.chD.get(var9).getAsInt());
            this.chT.a((Integer)var10.getA(), (float)((Double)var10.getB()).doubleValue(), LC.b("Level") + ": ", LC.b("Progress") + ": ", 26, "%", var3, true);
         }
      }

      if (var2 && this.chU.has(var9) && this.chT.chD.has(var9)) {
         int var18 = this.chU.get(var9).getAsInt();
         int var11 = this.chT.chD.get(var9).getAsInt();
         Pair var12 = this.hj(var18);
         Pair var13 = this.hj(var11);
         int var14 = (Integer)var13.getA() - (Integer)var12.getA();
         int var15 = var11 - var18;
         if (this.showLevelsGained.getValue()) {
            this.acc += 12;
            String var16 = LC.b("Levels Gained");
            this.chT.a(2.0F, var16 + ": ", var3);
            int var4 = this.chT.cq(var16 + ": ");
            this.chT.a(var4 + 2, String.valueOf(var14), this.chT.numberColorText);
         }

         if (this.showExperiencedGained.getValue()) {
            this.acc += 12;
            String var19 = LC.b("Experience Gained");
            this.chT.a(2.0F, var19 + ": ", var3);
            int var17 = this.chT.cq(var19 + ": ");
            this.chT.a(var17 + 2, String.valueOf(var15), this.chT.numberColorText);
         }
      }
   }

   @Override
   public void ahU() {
      this.showLevelStats.setValue(true);
      this.showFinalKillStats.setValue(true);
      this.showFKDRatio.setValue(true);
      this.showBedStats.setValue(true);
      this.showBedsRatio.setValue(true);
      this.showLevelsGained.setValue(true);
      this.showExperiencedGained.setValue(true);
      this.showBedStatsSession.setValue(true);
      this.showFinalKillStatsSession.setValue(true);
      this.showBedsRatioSession.setValue(true);
      this.showFKDRationSession.setValue(true);
      this.lastGameMode = auk.a.GENERAL;
   }

   @Override
   public void b(YQ var1) {
      var1.a(new Zh(LC.translate(this.chg), this.showLevelStats), new Zh(LC.translate(this.chh), this.showFinalKillStats, this.chT.chy));
      if (this.showFinalKillStats.getValue()) {
         var1.a(new Zh(LC.translate(this.chi), this.showFKDRatio));
      }

      var1.a(new Zh(LC.translate(this.chj), this.showBedStats, this.chT.chy));
      if (this.showBedStats.getValue()) {
         var1.a(new Zh(LC.translate(this.chk), this.showBedsRatio));
      }
   }

   @Override
   public void c(YQ var1) {
      var1.a(new Zh(LC.translate(this.chh), this.showFinalKillStatsSession, this.chT.chy));
      if (this.showFinalKillStatsSession.getValue()) {
         var1.a(new Zh(LC.translate(this.chi), this.showFKDRationSession));
      }

      var1.a(new Zh(LC.translate(this.chj), this.showBedStatsSession, this.chT.chy));
      if (this.showBedStats.getValue()) {
         var1.a(new Zh(LC.translate(this.chk), this.showBedsRatioSession));
      }

      var1.a(new Zh(LC.translate(this.chl), this.showLevelsGained), new Zh(LC.translate(this.chm), this.showExperiencedGained));
   }

   @Override
   public void kQ(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);
      if (var1.contains("eight_one")) {
         this.lastGameMode = auk.a.SOLO;
      } else if (var1.contains("eight_two")) {
         this.lastGameMode = auk.a.DOUBLES;
      } else if (var1.contains("four_three")) {
         this.lastGameMode = auk.a.TRIPLES;
      } else if (var1.contains("four_four")) {
         this.lastGameMode = auk.a.QUADS;
      }
   }

   @Override
   public String getPrefix() {
      return this.lastGameMode.gameModeName;
   }

   public String a(auk.a var1) {
      String var2 = LC.b("General");
      switch (var1) {
         case SOLO:
            return LC.b("Solo");
         case DOUBLES:
            return LC.b("Doubles");
         case TRIPLES:
            return "3v3v3v3";
         case QUADS:
            return "4v4v4v4";
         default:
            return var2;
      }
   }

   @Override
   public boolean hh(int var1) {
      return var1 != auk.b.EXPERIENCE.ordinal();
   }

   private double hi(int var1) {
      if (var1 == 0) {
         return 0.0;
      } else {
         double var2 = this.av(var1);
         if (var2 > 4.0) {
            return 5000.0;
         } else {
            switch ((int)var2) {
               case 1:
                  return 500.0;
               case 2:
                  return 1000.0;
               case 3:
                  return 2000.0;
               case 4:
                  return 3500.0;
               default:
                  return 5000.0;
            }
         }
      }
   }

   private double av(double var1) {
      return var1 > 1000.0 ? var1 - 1000.0 : var1 % 100.0;
   }

   protected Pair<Integer, Double> hj(int var1) {
      int var2 = (int)Math.floor(var1 / 487000.0F);
      int var3 = var2 * 100;
      double var4 = var1 - var2 * 487000;

      for (int var6 = 1; var6 <= 4; var6++) {
         double var7 = this.hi(var6);
         if (var4 < var7) {
            break;
         }

         var3++;
         var4 -= var7;
      }

      return new Pair<>(var3 + (int)Math.floor(var4 / 5000.0), var4 % 5000.0 / 50.0);
   }

   static enum a {
      GENERAL(""),
      SOLO("eight_one_"),
      DOUBLES("eight_two_"),
      TRIPLES("four_three_"),
      QUADS("four_four_");

      public String gameModeName;

      private a(String var3) {
         this.gameModeName = var3;
      }
   }

   static enum b {
      KILLS("kills_bedwars"),
      DEATHS("deaths_bedwars"),
      WINS("wins_bedwars"),
      LOSSES("losses_bedwars"),
      COINS("coins"),
      WINSTREAK("winstreak"),
      EXPERIENCE("Experience"),
      BEDSBROKEN("beds_broken_bedwars"),
      BEDSLOST("beds_lost_bedwars"),
      FINALKILLS("final_kills_bedwars"),
      FINALDEATHS("final_deaths_bedwars");

      public transient String fieldName;

      private b(String var3) {
         this.fieldName = var3;
      }
   }
}
