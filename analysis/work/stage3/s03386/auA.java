package net.badlion.a;
import mc.*;

import com.google.gson.JsonPrimitive;
import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class auA extends auv<auA.a> {
   @aBP
   private final MutableBoolean showDetectiveWins = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showKillsInfected = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showKillsSurvivor = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showTimeSurvivedInfected = new MutableBoolean(true);

   public auA() {
      super("MurderMystery");
      this.lastGameMode = auA.a.GENERAL;
   }

   @Override
   public String[] biq() {
      String[] var1 = new String[auA.b.values().length];

      for (auA.b var5 : auA.b.values()) {
         var1[var5.ordinal()] = var5.apiField;
      }

      return var1;
   }

   @Override
   public String[] bir() {
      String[] var1 = new String[auA.a.values().length];

      for (auA.a var5 : auA.a.values()) {
         var1[var5.ordinal()] = var5.postFix;
      }

      return var1;
   }

   @Override
   public void a(auD var1, boolean var2, aCN var3) {
      if (var2) {
         int var4 = var1.c(auA.b.LOSSES) - var1.c(auA.b.WINS);
         var1.chY[auA.b.LOSSES.ordinal()] = new JsonPrimitive(var4);
      }

      if (this.lastGameMode == auA.a.INFECTION) {
         this.chT.a(var1, var2, var3, false, false, false);
      } else {
         this.chT.a(var1, var2, var3, false);
      }

      if ((this.lastGameMode == auA.a.CLASSIC || this.lastGameMode == auA.a.DOUBLEUP) && this.showDetectiveWins.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Detective Wins") + ": ", var3, "" + var1.c(auA.b.DETECTIVEWINS));
      }

      if (this.lastGameMode == auA.a.INFECTION) {
         if (this.showKillsInfected.getValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Infected Kills") + ": ", var3, "" + var1.c(auA.b.KILLSINFECTED));
         }

         if (this.showKillsSurvivor.getValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Survivor Kills") + ": ", var3, "" + var1.c(auA.b.KILLSSURVIVOR));
         }

         if (this.showTimeSurvivedInfected.getValue()) {
            this.acc += 12;
            this.chT.a(2, LC.b("Time Survived Infected") + ": ", var3, "" + var1.c(auA.b.TIMESURVIVED));
         }
      }
   }

   @Override
   public void ahU() {
      this.showDetectiveWins.setValue(true);
      this.showKillsInfected.setValue(true);
      this.showKillsSurvivor.setValue(true);
      this.showTimeSurvivedInfected.setValue(true);
      this.lastGameMode = auA.a.GENERAL;
   }

   @Override
   public void b(YQ var1) {
      var1.a(
         new Zh(LC.b("Show Detective Wins"), this.showDetectiveWins),
         new Zh(LC.b("Show Kills As Infected"), this.showKillsInfected),
         new Zh(LC.b("Show Kills As Survivor"), this.showKillsSurvivor),
         new Zh(LC.b("Show Time Survived Infected"), this.showTimeSurvivedInfected)
      );
   }

   @Override
   public void c(YQ var1) {
   }

   @Override
   public void kQ(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);

      for (auA.a var5 : auA.a.values()) {
         if (var5 != auA.a.GENERAL) {
            String var6 = var5.postFix.substring(1);
            if (var1.contains(var6.toLowerCase(Locale.ROOT))) {
               this.lastGameMode = var5;
               break;
            }
         }
      }
   }

   @Override
   public String getPrefix() {
      return "";
   }

   @Override
   public String getSuffix() {
      return this.lastGameMode.postFix;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String a(auA.a var1) {
      switch (var1) {
         case ASSASSIN:
            return LC.b("Assassin");
         case CLASSIC:
            return LC.b("Classic");
         case DOUBLEUP:
            return LC.b("Double Up");
         case INFECTION:
            return LC.b("Infection");
         default:
            return LC.b("Murder Mystery");
      }
   }

   @Override
   public boolean hh(int var1) {
      return var1 <= auA.b.LOSSES.ordinal();
   }

   static enum a {
      GENERAL(""),
      ASSASSIN("_MURDER_ASSASSINS"),
      CLASSIC("_MURDER_CLASSIC"),
      DOUBLEUP("_MURDER_DOUBLE_UP"),
      INFECTION("_MURDER_INFECTION");

      String postFix;

      private a(String var3) {
         this.postFix = var3;
      }
   }

   static enum b {
      KILLS("kills"),
      DEATHS("deaths"),
      WINS("wins"),
      LOSSES("games"),
      COINS("coins"),
      DETECTIVEWINS("detective_wins"),
      KILLSINFECTED("kills_as_infected_MURDER_INFECTION"),
      KILLSSURVIVOR("kills_as_survivor_MURDER_INFECTION"),
      TIMESURVIVED("total_time_survived_seconds_MURDER_INFECTION");

      String apiField;

      private b(String var3) {
         this.apiField = var3;
      }
   }
}
