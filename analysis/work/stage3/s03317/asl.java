package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.commons.lang3.text.WordUtils;

public enum asl {
   WITHER,
   SPIDER,
   UNDEAD,
   DRAGON,
   GOLD,
   DIAMOND,
   ICE,
   CRIMSON;

   private final String niceName = WordUtils.capitalizeFully(this.name());
   private final WJ resourceLocation = db.jd.n("skyblockaddons", "essences/" + this.name().toLowerCase(Locale.US) + ".png");

   public static asl fromName(String var0) {
      for (asl var4 : values()) {
         if (var4.niceName.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public WJ getResourceLocation() {
      return this.resourceLocation;
   }
}
