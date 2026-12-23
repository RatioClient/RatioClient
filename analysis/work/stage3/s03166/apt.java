package net.badlion.a;
import mc.*;

public enum apt {
   PRIVATE_ISLAND("home", LC.cW("Home"), aps.PRIVATE_ISLAND, 0.2F, 0.2F),
   THE_GARDEN("garden", LC.cW("Garden"), aps.THE_GARDEN, 0.1F, 0.15F),
   HUB("hub", LC.cW("Spawn"), aps.HUB, 0.64F, 0.28F),
   CASTLE("castle", LC.cW("Castle"), aps.HUB, true, 0.13F, 0.15F),
   DARK_AUCTION("da", LC.cW("Sirius Shack"), aps.HUB, true, 0.38F, 0.65F),
   CRYPT("crypt", LC.cW("Crypts"), aps.HUB, true, 0.57F, 0.1F),
   MUSEUM("museum", LC.cW("Museum"), aps.HUB, true, 0.3F, 0.3F),
   WIZARD_TOWER("wizard", LC.cW("Wizard Tower"), aps.HUB, true, 0.45F, 0.26F),
   SPIDERS_DEN("spider", LC.cW("Spawn"), aps.SPIDERS_DEN, 0.55F, 0.6F),
   SPIDERS_DEN_NEST("nest", LC.cW("Top of Nest"), aps.SPIDERS_DEN, true, 0.7F, 0.02F),
   ARACHNE_SANCTUARY("arachne", LC.cW("Arachne's Sanctuary"), aps.SPIDERS_DEN, true, 0.2F, 0.3F),
   THE_PARK("park", LC.cW("Spawn"), aps.THE_PARK, 0.65F, 0.7F),
   HOWLING_CAVE("howl", LC.cW("Howling Cave"), aps.THE_PARK, true, 0.6F, 0.4F),
   THE_PARK_JUNGLE("jungle", LC.cW("Jungle"), aps.THE_PARK, true, 0.44F, 0.1F),
   THE_END("end", LC.cW("Spawn"), aps.THE_END, 0.72F, 0.53F),
   DRAGONS_NEST("drag", LC.cW("Dragon's Nest"), aps.THE_END, true, 0.4F, 0.37F),
   VOID_SEPULTURE("void", LC.cW("Void Sepulture"), aps.THE_END, true, 0.6F, 0.32F),
   BLAZING_FORTRESS("nether", LC.cW("Spawn"), aps.CRIMSON_ISLE, 0.1F, 0.68F),
   FORGOTTEN_SKULL("kuudra", LC.cW("Forgotten Skull"), aps.CRIMSON_ISLE, true, 0.6F, 0.2F),
   WASTELAND("wasteland", LC.cW("Wasteland"), aps.CRIMSON_ISLE, true, 0.43F, 0.55F),
   DRAGONTAIL("dragontail", LC.cW("Dragontail"), aps.CRIMSON_ISLE, true, 0.18F, 0.35F),
   SCARLETON("scarleton", LC.cW("Scarleton"), aps.CRIMSON_ISLE, true, 0.75F, 0.65F),
   SMOLDERING_TOMB("smold", LC.cW("Smoldering Tomb"), aps.CRIMSON_ISLE, true, 0.7F, 0.3F),
   THE_BARN("barn", LC.cW("Spawn"), aps.THE_BARN, 0.18F, 0.42F),
   MUSHROOM_DESERT("desert", LC.cW("Spawn"), aps.MUSHROOM_DESERT, 0.35F, 0.63F),
   TRAPPER("trapper", LC.cW("Trapper"), aps.MUSHROOM_DESERT, true, 0.42F, 0.25F),
   GOLD_MINE("gold", LC.cW("Spawn"), aps.GOLD_MINE, 0.2F, 0.6F),
   DEEP_CAVERNS("deep", LC.cW("Spawn"), aps.DEEP_CAVERNS, 0.22F, 0.4F),
   CRYSTAL_HOLLOWS("crystals", LC.cW("Crystal Hollows"), aps.DEEP_CAVERNS, true, 0.55F, 0.2F),
   CRYSTAL_NUCLEUS("nucleus", LC.cW("Crystal Nucleus"), aps.DEEP_CAVERNS, true, 0.8F, 0.5F),
   DWARVEN_MINES("mines", LC.cW("Dwarven Mines"), aps.DEEP_CAVERNS, true, 0.4F, 0.65F),
   FORGE("forge", LC.cW("Forge"), aps.DEEP_CAVERNS, true, 0.65F, 0.8F),
   DWARVEN_BASE("basecamp", LC.cW("Base Camp"), aps.DEEP_CAVERNS, true, 0.05F, 0.75F),
   DUNGEON_HUB("dungeon_hub", LC.cW("Spawn"), aps.DUNGEON_HUB, 0.0F, 0.2F);

   private final String warpName;
   private final String label;
   private final aps island;
   private final boolean advanced;
   private final float x;
   private final float y;

   private apt(String var3, String var4, aps var5, float var6, float var7) {
      this(var3, var4, var5, false, var6, var7);
   }

   private apt(String var3, String var4, aps var5, boolean var6, float var7, float var8) {
      this.warpName = var3;
      this.label = var4;
      this.island = var5;
      this.x = var7;
      this.y = var8;
      this.advanced = var6;
   }

   public static apt fromWarpName(String var0) {
      for (apt var4 : values()) {
         if (var4.warpName.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public String getWarpName() {
      return this.warpName;
   }

   public String getLabel() {
      return LC.translate(this.label);
   }

   public aps getIsland() {
      return this.island;
   }

   public boolean isAdvanced() {
      return this.advanced;
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }
}
