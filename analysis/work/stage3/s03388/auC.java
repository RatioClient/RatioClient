package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class auC extends auv<auC.a> {
   @aBP
   private final MutableBoolean showBowStats = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showBowAccuracy = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showAssists = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showDamageDealt = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showCashEarned = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showMaxStreak = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showTimePlayed = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showRamboKills = new MutableBoolean(true);
   @aBP
   private final MutableBoolean showBounties = new MutableBoolean(true);

   public auC() {
      super("Pit");
      this.lastGameMode = auC.a.PIT;
   }

   @Override
   public String[] biq() {
      String[] var1 = new String[auC.b.values().length];

      for (auC.b var5 : auC.b.values()) {
         var1[var5.ordinal()] = var5.fieldName;
      }

      return var1;
   }

   @Override
   public String[] bir() {
      return new String[]{""};
   }

   @Override
   public void a(auD var1, boolean var2, aCN var3) {
      this.chT.a(var2, var3);
      this.chT.e(var1, var2, var3);
      int var4 = var1.c(auC.b.ARROWHIT);
      int var5 = var1.c(auC.b.ARROWFIRED);
      if (this.showBowStats.getValue()) {
         this.acc += 12;
         this.chT.a(var4, var5, LC.b("Bow Hits") + ": ", LC.b("Shots") + ": ", var3, true);
      }

      if (this.showBowAccuracy.getValue()) {
         this.acc += 12;
         float var6 = (float)var4 / var5;
         this.chT.a(2, LC.b("Bow Accuracy") + ": ", var3, this.chT.dx(var6 * 100.0F) + "%");
      }

      if (this.showAssists.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Assists") + ": ", var3, "" + var1.c(auC.b.ASSISTS));
      }

      if (this.showDamageDealt.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Damage Dealt") + ": ", var3, "" + var1.c(auC.b.DAMAGEDEALTH));
      }

      if (this.showCashEarned.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Cash Earned") + ": ", var3, "" + var1.c(auC.b.CASHEARNED));
      }

      if (this.showMaxStreak.getValue() && !var2) {
         this.acc += 12;
         this.chT.a(2, LC.b("Max Streak") + ": ", var3, "" + var1.c(auC.b.MAXSTREAK));
      }

      if (this.showTimePlayed.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Time Played Minutes") + ": ", var3, "" + var1.c(auC.b.PLAYMINUTES));
      }

      if (this.showRamboKills.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("Rambo Kills") + ": ", var3, "" + var1.c(auC.b.RAMBOKILLS));
      }

      if (this.showBounties.getValue()) {
         this.acc += 12;
         this.chT.a(2, LC.b("500g Bounties") + ": ", var3, "" + var1.c(auC.b.BOUNTIES500));
      }
   }

   @Override
   public void ahU() {
      this.showBowStats.setValue(true);
      this.showBowAccuracy.setValue(true);
      this.showAssists.setValue(true);
      this.showDamageDealt.setValue(true);
      this.showCashEarned.setValue(true);
      this.showMaxStreak.setValue(true);
      this.showTimePlayed.setValue(true);
      this.showRamboKills.setValue(true);
      this.showBounties.setValue(true);
      this.lastGameMode = auC.a.PIT;
   }

   @Override
   public void b(YQ var1) {
      var1.a(
         new Zh(LC.b("Show Bow Stats"), this.showBowStats),
         new Zh(LC.b("Show Bow Accuracy"), this.showBowAccuracy),
         new Zh(LC.b("Show Assists"), this.showAssists),
         new Zh(LC.b("Show Damage Dealt"), this.showDamageDealt),
         new Zh(LC.b("Show Cash Earned"), this.showCashEarned),
         new Zh(LC.b("Show Max Streak"), this.showMaxStreak),
         new Zh(LC.b("Show Time Played"), this.showTimePlayed),
         new Zh(LC.b("Show Rambo Kills"), this.showRamboKills),
         new Zh(LC.b("Show Bounties"), this.showBounties)
      );
   }

   @Override
   public void c(YQ var1) {
   }

   @Override
   public void kQ(String var1) {
   }

   @Override
   public String getPrefix() {
      return "";
   }

   public String a(auC.a var1) {
      return LC.b("Pit");
   }

   @Override
   public boolean hh(int var1) {
      return false;
   }

   static enum a {
      PIT("");

      String apiPrefix;

      private a(String var3) {
         this.apiPrefix = var3;
      }
   }

   static enum b {
      KILLS("kills"),
      DEATHS("deaths"),
      ARROWFIRED("arrows_fired"),
      ARROWHIT("arrow_hits"),
      ASSISTS("assists"),
      DAMAGEDEALTH("damage_dealt"),
      CASHEARNED("cash_earned"),
      MAXSTREAK("max_streak"),
      PLAYMINUTES("playtime_minutes"),
      RAMBOKILLS("rambo_kills"),
      BOUNTIES500("bounties_of_500g_with_bh");

      String fieldName;

      private b(String var3) {
         this.fieldName = var3;
      }
   }
}
