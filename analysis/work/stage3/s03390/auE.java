package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class auE extends auv<auE.a> {
   @aBP
   protected MutableBoolean showHeadsStats = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showSoulsStats = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showLevelStats = new MutableBoolean(true);

   public auE() {
      super("SkyWars");
      this.lastGameMode = auE.a.GENERAL;
   }

   @Override
   public String[] biq() {
      String[] var1 = new String[auE.b.values().length];

      for (auE.b var5 : auE.b.values()) {
         var1[var5.ordinal()] = var5.fieldName;
      }

      return var1;
   }

   @Override
   public String[] bir() {
      String[] var1 = new String[auE.a.values().length];

      for (auE.a var5 : auE.a.values()) {
         var1[var5.ordinal()] = var5.gameModeName;
      }

      return var1;
   }

   @Override
   public void a(auD var1, boolean var2, aCN var3) {
      this.chT.b(var1, var2, var3);
      if (this.showLevelStats.getValue() && !var2) {
         this.acc += 12;
         Pair var5 = this.biG();
         this.chT.a((Integer)var5.getA(), (float)((Double)var5.getB()).doubleValue(), LC.b("Level") + ": ", LC.b("Progress") + ": ", 26, "%", var3, true);
      }

      if (this.showHeadsStats.getValue() && !var2) {
         this.acc += 12;
         this.chT.a(2.0F, LC.b("Total Heads") + ": ", var3);
         int var4 = this.chT.cq(LC.b("Total Heads") + ": ");
         this.chT.a(var4 + 2, String.valueOf(var1.e(auE.b.HEADS)), this.chT.numberColorText);
      }

      if (this.showSoulsStats.getValue() && !var2) {
         this.acc += 12;
         this.chT.a(2.0F, LC.b("Total Souls") + ": ", var3);
         int var6 = this.chT.cq(LC.b("Total Souls") + ": ");
         this.chT.a(var6 + 2, String.valueOf(var1.e(auE.b.SOULS)), this.chT.numberColorText);
      }
   }

   @Override
   public void ahU() {
      this.showHeadsStats.setValue(true);
      this.showSoulsStats.setValue(true);
      this.showLevelStats.setValue(true);
      this.lastGameMode = auE.a.GENERAL;
   }

   @Override
   public void b(YQ var1) {
      var1.a(
         new Zh(LC.b("Show Level Info"), this.showLevelStats),
         new Zh(LC.b("Show Heads Stats"), this.showHeadsStats),
         new Zh(LC.b("Show Souls Stats"), this.showSoulsStats)
      );
   }

   @Override
   public void c(YQ var1) {
   }

   @Override
   public void kQ(String var1) {
      if (var1.contains("solo_normal")) {
         this.lastGameMode = auE.a.SOLO_NORMAL;
      } else if (var1.contains("teams_normal")) {
         this.lastGameMode = auE.a.TEAMS_NORMAL;
      } else if (var1.contains("ranked_normal")) {
         this.lastGameMode = auE.a.RANKED;
      } else if (var1.contains("mega_normal")) {
         this.lastGameMode = auE.a.MEGA;
      } else if (var1.contains("solo_insane_rush")
         || var1.contains("solo_insane_slime")
         || var1.contains("solo_insane_tnt_madness")
         || var1.contains("solo_insane_lucky")) {
         this.lastGameMode = auE.a.LABS_SOLO;
      } else if (var1.contains("teams_insane_rush")
         || var1.contains("teams_insane_slime")
         || var1.contains("teams_insane_tnt_madness")
         || var1.contains("teams_insane_lucky")) {
         this.lastGameMode = auE.a.LABS_TEAMS;
      } else if (var1.contains("solo_insane")) {
         this.lastGameMode = auE.a.SOLO_INSANE;
      } else if (var1.contains("teams_insane")) {
         this.lastGameMode = auE.a.TEAMS_INSANE;
      }
   }

   @Override
   public String getPrefix() {
      return "";
   }

   @Override
   public String getSuffix() {
      return this.lastGameMode.gameModeName;
   }

   public String a(auE.a var1) {
      String var2 = LC.b("General");
      switch (var1) {
         case SOLO_NORMAL:
            return LC.b("Solo Normal");
         case SOLO_INSANE:
            return LC.b("Solo Insane");
         case TEAMS_NORMAL:
            return LC.b("Teams Normal");
         case TEAMS_INSANE:
            return LC.b("Teams Insane");
         case RANKED:
            return LC.b("Ranked");
         case MEGA:
            return LC.b("Mega");
         case LABS_SOLO:
            return LC.b("Solo Labs");
         case LABS_TEAMS:
            return LC.b("Teams Labs");
         default:
            return var2;
      }
   }

   @Override
   public boolean hh(int var1) {
      return var1 <= auE.b.WINSTREAK.ordinal();
   }

   private Pair<Integer, Double> biG() {
      if (this.chT.chD == null) {
         return Pair.of(0, 0.0);
      } else {
         JsonElement var1 = this.chT.chD.get(auE.b.EXPERIENCE.fieldName);
         if (var1 == null) {
            return Pair.of(0, 0.0);
         } else {
            int var2 = var1.getAsInt();
            double var3 = -1.0;
            int[] var5 = new int[]{0, 20, 70, 150, 250, 500, 1000, 2000, 3500, 6000, 10000, 15000};
            if (var2 >= 15000) {
               var3 = (var2 - 15000.0) / 10000.0 + 12.0;
            } else {
               for (int var6 = 0; var6 < var5.length; var6++) {
                  if (var2 < var5[var6]) {
                     var3 = var6;
                     var3 += (double)(var2 - var5[var6 - 1]) / (var5[var6] - var5[var6 - 1]);
                     break;
                  }
               }
            }

            return new Pair<>((int)var3, (var3 - (int)var3) * 100.0);
         }
      }
   }

   static enum a {
      GENERAL(""),
      SOLO_NORMAL("_solo_normal"),
      SOLO_INSANE("_solo_insane"),
      TEAMS_NORMAL("_team_normal"),
      TEAMS_INSANE("_team_insane"),
      RANKED("_ranked"),
      MEGA("_mega"),
      LABS_SOLO("_lab"),
      LABS_TEAMS("_lab_team");

      public String gameModeName;

      private a(String var3) {
         this.gameModeName = var3;
      }
   }

   static enum b {
      KILLS("kills"),
      DEATHS("deaths"),
      WINS("wins"),
      LOSSES("losses"),
      COINS("coins"),
      WINSTREAK("win_streak"),
      HEADS("heads"),
      SOULS("souls"),
      EXPERIENCE("skywars_experience");

      public transient String fieldName;

      private b(String var3) {
         this.fieldName = var3;
      }
   }
}
