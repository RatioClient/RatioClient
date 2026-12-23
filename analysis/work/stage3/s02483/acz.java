package net.badlion.a;
import mc.*;

import java.util.Locale;

public enum acz {
   DEBUG(LC.cW("Debug")),
   SHOWN(LC.cW("Shown")),
   COMPACT(LC.cW("Compact")),
   HIDDEN(LC.cW("Hidden"));

   private final String format;

   private acz(String var3) {
      this.format = var3;
   }

   public static acz valueOfIgnoreCase(String var0) {
      return valueOf(var0.toUpperCase(Locale.ROOT));
   }

   public acz next() {
      switch (this) {
         case DEBUG:
            return SHOWN;
         case SHOWN:
            return COMPACT;
         case COMPACT:
            return HIDDEN;
         case HIDDEN:
            return SHOWN;
         default:
            return null;
      }
   }

   @Override
   public String toString() {
      return LC.b(this.format);
   }
}
