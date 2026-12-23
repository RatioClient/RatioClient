package net.badlion.a;
import mc.*;

@aBN
public enum afh {
   FIREBALL_FIGHT(LC.cW("Fireball Fight"), "fireballfight"),
   BRIDGE(LC.cW("Bridge"), "bridge"),
   BEDWARS(LC.cW("Bedwars"), "bedwars"),
   BEDFIGHT(LC.cW("Bed Fight"), "bedfight"),
   SUMO(LC.cW("Sumo"), "sumo"),
   SKYWARS(LC.cW("Skywars"), "skywars"),
   SWORD(LC.cW("Sword (1.9+)"), "sword"),
   CRYSTAL(LC.cW("Crystal (1.9+)"), "crystal"),
   SMP(LC.cW("SMP (1.9+)"), "smp"),
   DIAPOT(LC.cW("Diamond Pot (1.9+)"), "diapot"),
   NETHPOT(LC.cW("Netherite Pot (1.9+)"), "nethpot"),
   NEWUHC(LC.cW("UHC (1.9+)"), "newuhc");

   private final String displayName;
   private final String apiName;

   private afh(String var3, String var4) {
      this.displayName = var3;
      this.apiName = var4;
   }

   public String getDisplayName() {
      return LC.translate(this.displayName);
   }

   public String getApiName() {
      return this.apiName;
   }
}
