package net.badlion.a;
import mc.*;

public enum aww {
   BLOCKBREAK(LC.cW("Block Break"), LC.cW("Block broken by player."), false),
   MELEE(LC.cW("Sword + Bow"), LC.cW("Hitting a player or shooting fully drawn back bow.")),
   PORTAL(LC.cW("Nether Portal"), LC.cW("Shown around an active nether portal.")),
   REDSTONE(LC.cW("Redstone"), LC.cW("Shown around active redstone based blocks.")),
   POTION(LC.cW("Potion"), LC.cW("Shown on a player with active potion effects or splash potions."), false),
   EXPLOSION(LC.cW("Explosion"), LC.cW("Shown around explosions and a killed mob despawning.")),
   FLAME(LC.cW("Flame"), LC.cW("Shown on torches and mob spawners.")),
   SMALL_SMOKE(LC.cW("Small Smoke"), LC.cW("Shown around torches.")),
   SMOKE(LC.cW("Smoke"), LC.cW("Shown around fires.")),
   BUBBLE(LC.cW("Bubble"), LC.cW("Shown when entity hits the water."), false),
   SPLASH(LC.cW("Splash"), LC.cW("Shown when entity hits the water."), false),
   CAUGHT_FISH(LC.cW("Caught Fish"), LC.cW("Shown when a fish is about to be caught by a player."), false),
   BONEMEAL(LC.cW("Bonemeal"), LC.cW("Using bonemeal on crops or trading with villagers."), false),
   HEART(LC.cW("Heart"), LC.cW("Shown when breeding animals."), false),
   ENCHANT(LC.cW("Enchantment"), LC.cW("Shown when bookshelves are near an enchantment table.")),
   NOTE(LC.cW("Note"), LC.cW("Shown around noteblocks."), false),
   LAVA(LC.cW("Lava"), LC.cW("Shown as lava bits popping out of the lava."), false),
   DRIP(LC.cW("Water / Lava Dripping"), LC.cW("Shown when water / lava are above one single floating block."), false),
   TOTEM(LC.cW("Totem of Undying"), LC.cW("Shown when totem of undying is used."), aBS.v1_12),
   DRAGONBREATH(LC.cW("Dragon Breath"), LC.cW("Shown within certain ender dragon attacks."), aBS.v1_12),
   CAMPFIRE_SMOKE(LC.cW("Campfire Smoke"), LC.cW("Shown above campfires."), aBS.v1_16),
   ASH(LC.cW("Ash"), LC.cW("Shown as ash particles."), aBS.v1_16),
   ASH_BASALT(LC.cW("Basalt Delta"), LC.cW("Shown as dust particles in the basalt delta biomes."), aBS.v1_16),
   ASH_CRIMSON(LC.cW("Crimson Spores"), LC.cW("Shown as dust particles in the crimson forest biomes."), aBS.v1_16),
   ASH_WARPED(LC.cW("Warped Spores"), LC.cW("Shown as dust particles in the warped forest biomes."), aBS.v1_16),
   SOUL_WALKER(LC.cW("Soul Walker"), LC.cW("Player walking on soul sand with soul speed."), false, aBS.v1_16),
   SPORE_BLOSSOM(LC.cW("Spore Blossom"), LC.cW("Shown around spore blossom flowers."), aBS.v1_17);

   private final String displayName;
   private final String description;
   private final boolean overrideColor;
   private final aBS minimalVersion;

   private aww(String var3, String var4) {
      this(var3, var4, true, aBS.v1_8);
   }

   private aww(String var3, String var4, boolean var5) {
      this(var3, var4, var5, aBS.v1_8);
   }

   private aww(String var3, String var4, aBS var5) {
      this(var3, var4, true, var5);
   }

   private aww(String var3, String var4, boolean var5, aBS var6) {
      this.displayName = var3;
      this.description = var4;
      this.overrideColor = var5;
      this.minimalVersion = var6;
   }

   public String getDisplayName() {
      return LC.translate(this.displayName);
   }

   public String getDescription() {
      return LC.translate(this.description);
   }

   public boolean isOverrideColor() {
      return this.overrideColor;
   }

   public aBS getMinimalVersion() {
      return this.minimalVersion;
   }
}
