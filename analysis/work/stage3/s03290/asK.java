package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public enum asK {
   GAME_PLAYER("game.player", "entity.player", aBS.v1_12),
   GAME_PLAYER_DIE("game.player.die", "entity.player.death", aBS.v1_12),
   GAME_PLAYER_HURT_FALL_SMALL("game.player.hurt.fall.small", "entity.player.small_fall", aBS.v1_12),
   GAME_PLAYER_HURT_FALL_BIG("game.player.hurt.fall.big", "entity.player.big_fall", aBS.v1_12),
   GAME_PLAYER_SWIN_SPLASH("game.player.swim.splash", "entity.player.splash", aBS.v1_12),
   MOB("mob", "entity", aBS.v1_12),
   ENDERDRAGON("enderdragon", "ender_dragon", aBS.v1_16),
   ZOMBIE_PIG("zombie_pig", "zombified_piglin", aBS.v1_16),
   ZOMBIEPIG("zombiepig", "zombified_piglin", aBS.v1_12),
   ZPIGANGRY("zpigangry", "angry", aBS.v1_12),
   ZPIGDEATH("zpigdeath", "death", aBS.v1_12),
   ZPIGHURT("zpighurt", "hurt", aBS.v1_12),
   HIT("hit", "hurt", aBS.v1_12),
   HITT("hitt", "hurt", aBS.v1_12),
   ZPIG("zpig", "ambient", aBS.v1_12),
   SAY("say", "ambient", aBS.v1_12),
   IDLE("idle", "ambient", aBS.v1_12),
   MEOW("meow", "ambient", aBS.v1_12),
   DIE("die", "death", aBS.v1_12);

   public static final Map<String, asK> OLD_MAPPINGS = new HashMap<>();
   public static final Map<String, asK> NEW_MAPPINGS = new HashMap<>();
   protected final String oldMapping;
   protected final String newMapping;
   protected final aBS mcVersion;

   private asK(String var3, String var4, aBS var5) {
      this.oldMapping = var3;
      this.newMapping = var4;
      this.mcVersion = var5;
   }

   public static String getUniversalNameForSound(String var0) {
      String var1 = var0;
      asK var2 = OLD_MAPPINGS.get(var0);
      if (var2 != null && db.getInstance().fr().ordinal() < var2.mcVersion.ordinal()) {
         var1 = var0.replace(var0, var2.newMapping);
      } else {
         for (String var6 : var0.split("\\.")) {
            var2 = OLD_MAPPINGS.get(var6);
            if (var2 != null && db.getInstance().fr().ordinal() < var2.mcVersion.ordinal()) {
               var1 = var1.replace(var6, var2.newMapping);
            }
         }
      }

      return var1;
   }

   static {
      for (asK var3 : values()) {
         OLD_MAPPINGS.put(var3.oldMapping, var3);
         NEW_MAPPINGS.put(var3.newMapping, var3);
      }
   }
}
