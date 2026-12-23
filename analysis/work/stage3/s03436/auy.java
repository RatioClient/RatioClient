package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class auy extends auv<auy.a> {
   @aBP
   protected MutableBoolean showFinalKillStats = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showFinalKillStatsSession = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showFKDRatio = new MutableBoolean(true);
   @aBP
   protected MutableBoolean showFKDRationSession = new MutableBoolean(true);
   private final transient String chh = LC.cW("Show Final Kill Stats");
   private final transient String chi = LC.cW("Show FKDR");

   public auy() {
      super("Walls3");
      this.lastGameMode = auy.a.GENERAL;
   }

   @Override
   public String[] biq() {
      auy.b[] var1 = auy.b.values();
      String[] var2 = new String[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3].fieldName;
      }

      return var2;
   }

   @Override
   public String[] bir() {
      auy.a[] var1 = auy.a.values();
      String[] var2 = new String[var1.length];

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2[var3] = var1[var3].name;
      }

      return var2;
   }

   @Override
   public void a(auD var1, boolean var2, aCN var3) {
      this.chT.a(var1, var2, var3, false, true, true);
      if (var2 ? this.showFinalKillStatsSession.booleanValue() : this.showFinalKillStats.booleanValue()) {
         int var4 = var1.c(auy.b.FINAL_DEATHS);
         int var5 = var1.c(auy.b.FINAL_KILLS);
         float var6 = (float)var5 / var4;
         if (Float.isInfinite(var6)) {
            var6 = var5;
         }

         this.acc += 12;
         this.chT
            .a(
               var1.c(auy.b.FINAL_KILLS),
               var6,
               LC.b("Final Kills") + ": ",
               " FK/D: ",
               this.chT.cq("F"),
               "",
               var3,
               var2 ? this.showFKDRationSession.getValue() : this.showFKDRatio.getValue()
            );
      }
   }

   @Override
   public void ahU() {
      this.showFinalKillStats.setValue(true);
      this.showFinalKillStatsSession.setValue(true);
      this.showFKDRatio.setValue(true);
      this.showFKDRationSession.setValue(true);
      this.lastGameMode = auy.a.GENERAL;
   }

   @Override
   public void b(YQ var1) {
      var1.a(new Zh(LC.translate(this.chh), this.showFinalKillStats, this.chT.chy));
      if (this.showFinalKillStats.getValue()) {
         var1.a(new Zh(LC.translate(this.chi), this.showFKDRatio, this.chT.chy));
      }
   }

   @Override
   public void c(YQ var1) {
   }

   @Override
   public void kQ(String var1) {
      switch (var1) {
         case "face_off":
            this.lastGameMode = auy.a.FACEOFF;
            break;
         case "standard":
            this.lastGameMode = auy.a.STANDARD;
            break;
         case "challenge":
            this.lastGameMode = auy.a.CHALLENGE;
      }
   }

   @Override
   public String getPrefix() {
      return "";
   }

   @Override
   public String getSuffix() {
      return this.lastGameMode.name;
   }

   public String a(auy.a var1) {
      switch (var1) {
         case FACEOFF:
            return LC.b("Face Off");
         case STANDARD:
            return LC.b("Standard");
         case CHALLENGE:
            return LC.b("Challenge");
         default:
            return LC.b("General");
      }
   }

   @Override
   public boolean hh(int var1) {
      return var1 <= auy.a.GENERAL.ordinal();
   }

   static enum a {
      FACEOFF("_face_off"),
      STANDARD("_standard"),
      CHALLENGE("_challenge"),
      GENERAL("");

      final String name;

      private a(String var3) {
         this.name = var3;
      }
   }

   static enum b {
      KILLS("kills"),
      DEATHS("deaths"),
      WINS("wins"),
      LOSSES("losses"),
      COINS("coins"),
      FINAL_KILLS("final_kills"),
      FINAL_DEATHS("final_deaths");

      final String fieldName;

      private b(String var3) {
         this.fieldName = var3;
      }
   }
}
