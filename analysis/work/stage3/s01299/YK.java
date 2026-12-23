package net.badlion.a;
import mc.*;

public enum YK {
   ALL("", LC.cW("All Mods")),
   PVP("PVP", LC.cW("PVP")),
   MINIGAME("Minigame", LC.cW("Minigame")),
   PVE("PVE", LC.cW("PVE")),
   UHC("UHC", LC.cW("UHC")),
   FACTIONS("Factions", LC.cW("Factions")),
   SKYWARS("Skywars", LC.cW("Skywars")),
   SKYBLOCK("Skyblock", LC.cW("Skyblock")),
   POTPVP("PotPvP", LC.cW("PotPvP")),
   BEDWARS("Bedwars", LC.cW("Bedwars"));

   private final String internalName;
   private final String tagName;

   private YK(String var3, String var4) {
      this.internalName = var3;
      this.tagName = var4;
   }

   public String getInternalName() {
      return this.internalName;
   }

   public String getTagName() {
      return LC.translate(this.tagName);
   }
}
