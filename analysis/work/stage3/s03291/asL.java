package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public enum asL {
   UI("ui", "UI"),
   GUI("gui", "UI"),
   MOB("mob", "entity"),
   ENDER_DRAGON("enderdragon", "ender dragon"),
   IRON_GOLEM("irongolem", "iron golem"),
   MAGMA_CUBE("magmacube", "magma cube"),
   ZOMBIE_PIG("zombiepig", "zombie pig"),
   WOODBREAK("woodbreak", "wood break"),
   ZPIGHURT("hurt", "zombie pig hurt", "zombie_pig"),
   ZPIGANGRY("angry", "zombie pig angry", "zombie_pig"),
   ZPIG("zpig", "ambient", "zombie_pig"),
   ZPIGDEATH("death", "zombie pig death", "zombie_pig"),
   FIRE_CHARGE("firecharge", "fire charge"),
   FLINTANDSTEEL("flintandsteel", "flint and steel"),
   TNT("tnt", "TNT"),
   CHEST_CLOSED("chestclosed", "chest closed"),
   CHEST_OPEN("chestopen", "chest opened"),
   LEVELUP("levelup", "level up"),
   BOWHIT("bowhit", "bow hit"),
   LAVAPOP("lavapop", "lava pop"),
   LARGEBLAST_FAR("largeblast_far", "large blast far"),
   LARGEBLAST("largeblast", "large blast"),
   BASSATTACK("bassattack", "bass attack");

   public static final Map<String, asL> OLD_NAME_TO_NEW_NAME = new HashMap<>();
   protected final String oldName;
   protected final String newName;
   protected final String parentCategory;

   private asL(String var3, String var4) {
      this.oldName = var3;
      this.newName = var4;
      this.parentCategory = "";
   }

   private asL(String var3, String var4, String var5) {
      this.oldName = var3;
      this.newName = var4;
      this.parentCategory = var5;
   }

   static {
      for (asL var3 : values()) {
         OLD_NAME_TO_NEW_NAME.put(var3.oldName, var3);
      }
   }
}
