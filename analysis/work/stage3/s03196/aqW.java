package net.badlion.a;
import mc.*;

import java.util.Optional;

public enum aqW {
   LIFE("Life"),
   POWER("Power"),
   STONE("Stone"),
   WISDOM("Wisdom"),
   TIME("Time");

   private final String displayName;

   private aqW(String var3) {
      this.displayName = var3;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public static Optional<aqW> getByDisplayName(String var0) {
      for (aqW var4 : values()) {
         if (var4.displayName.equals(var0)) {
            return Optional.of(var4);
         }
      }

      return Optional.empty();
   }
}
