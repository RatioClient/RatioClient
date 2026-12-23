package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public enum asJ {
   CREEPER_PRIMED("mob.creeper.primed", "creeper.primed");

   public static final Map<String, asJ> FIXED_SOUND_MAPPING = new HashMap<>();
   protected final String oldResourceName;
   protected final String fixedResourceName;

   private asJ(String var3, String var4) {
      this.oldResourceName = var3;
      this.fixedResourceName = var4;
   }

   public static String getCorrectMapping(String var0) {
      asJ var1 = FIXED_SOUND_MAPPING.get(var0);
      return var1 != null ? var1.fixedResourceName : var0;
   }

   static {
      for (asJ var3 : values()) {
         FIXED_SOUND_MAPPING.put(var3.oldResourceName, var3);
      }
   }
}
