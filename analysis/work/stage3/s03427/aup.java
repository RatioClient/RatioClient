package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class aup extends auv<aup.a> {
   @aBP
   private final MutableBoolean showArrowsFired = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showDamageTaken = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showGamesPlayed = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showDeaths = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showDamageGiven = new MutableBoolean(true);

   public aup() {
      super("HungerGames");
      this.lastGameMode = aup.a.SOLO;
   }

   @Override
   public String[] biq() {
      String[] var1 = new String[aup.b.values().length];

      for (aup.b var5 : aup.b.values()) {
         var1[var5.ordinal()] = var5.fieldName;
      }

      return var1;
   }

   @Override
   public String[] bir() {
      return new String[]{aup.a.SOLO.apiSuffix, aup.a.TEAMS.apiSuffix};
   }

   @Override
   public void a(auD var1, boolean var2, aCN var3) {
      var3 = var2 ? this.chT.sessionLabelColor : this.chT.generalLabelColor;
      boolean var4 = this.chT.showKillStats.getValue() && !var2 || this.chT.showKillStatsSession.getValue() && var2 || this.chT.showWinStats.getValue();
      if (var4) {
         this.chT.a(var2, var3);
         if (this.chT.showKillStats.getValue() && !var2 || this.chT.showKillStatsSession.getValue() && var2) {
            this.acc += 12;
            this.chT.a(2, LC.b("Kills") + ": ", var3, "" + var1.c(aup.b.KILLS));
         }

         if (this.chT.showWinStats.getValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Wins") + ": ", var3, "" + var1.c(aup.b.WINS));
         }

         this.acc += 12;
      }

      this.chT.a(2.0F, var2 ? LC.b("Session Stats") : "General Stats", var3);
      if (this.showDeaths.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Deaths") + ": ", var3, "" + var1.c(aup.b.DEATHS));
      }

      if (!var2 && this.chT.showCoins.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Total Coins") + ": ", var3, "" + var1.c(aup.b.COINS));
      }

      if (this.showArrowsFired.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Arrows Fired") + ": ", var3, "" + var1.c(aup.b.ARROWS_FIRED));
      }

      if (this.showDamageTaken.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Damage Taken") + ": ", var3, "" + var1.c(aup.b.DAMAGE_TAKEN));
      }

      if (this.showDamageGiven.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Damage Given") + ": ", var3, "" + var1.c(aup.b.DAMAGE_GIVEN));
      }

      if (this.showGamesPlayed.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Games Played") + ": ", var3, "" + var1.c(aup.b.GAMES_PLAYED));
      }
   }

   @Override
   public void ahU() {
      this.showArrowsFired.setValue(true);
      this.showDamageTaken.setValue(true);
      this.showGamesPlayed.setValue(true);
      this.showDeaths.setValue(true);
      this.lastGameMode = aup.a.SOLO;
   }

   @Override
   public void b(YQ var1) {
      var1.a(
         new Zh(LC.b("Show Arrows Fired"), this.showArrowsFired),
         new Zh(LC.b("Show Damage Taken"), this.showDamageTaken),
         new Zh(LC.b("Show Games Played"), this.showGamesPlayed),
         new Zh(LC.b("Show Deaths"), this.showDeaths)
      );
   }

   @Override
   public void c(YQ var1) {
   }

   @Override
   public void kQ(String var1) {
      if (var1.equals("solo_normal")) {
         this.lastGameMode = aup.a.SOLO;
      } else if (var1.equals("teams_normal")) {
         this.lastGameMode = aup.a.TEAMS;
      }
   }

   @Override
   public String getPrefix() {
      return "";
   }

   @Override
   public String getSuffix() {
      return this.lastGameMode.apiSuffix;
   }

   @Override
   public boolean hh(int var1) {
      return var1 == 0 || var1 == 2;
   }

   public String a(aup.a var1) {
      return var1 == aup.a.TEAMS ? LC.b("Teams") : LC.b("Solo");
   }

   static enum a {
      SOLO("_solo_normal"),
      TEAMS("_teams_normal");

      String apiSuffix;

      private a(String var3) {
         this.apiSuffix = var3;
      }
   }

   static enum b {
      KILLS("kills"),
      DEATHS("deaths"),
      WINS("wins"),
      COINS("coins"),
      ARROWS_FIRED("arrows_fired"),
      DAMAGE_TAKEN("damage_taken"),
      GAMES_PLAYED("games_played"),
      DAMAGE_GIVEN("damage");

      public String fieldName;

      private b(String var3) {
         this.fieldName = var3;
      }
   }
}
