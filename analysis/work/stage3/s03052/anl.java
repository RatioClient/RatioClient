package net.badlion.a;
import mc.*;

public enum anl {
   EMPTY,
   UNKNOWN,
   FOSSIL;

   public static anl from(Vg var0) {
      if (var0 == null) {
         return UNKNOWN;
      } else if (var0.isEmpty()) {
         return EMPTY;
      } else if (var0.aaG()) {
         String var1 = WY.getTextWithoutFormattingCodes(var0.getDisplayName());
         if (var1.startsWith("Dirt")) {
            return UNKNOWN;
         } else {
            return var1.startsWith("Fossil") && !var1.contains("Dust") && !var1.contains("Fish") ? FOSSIL : EMPTY;
         }
      } else {
         return UNKNOWN;
      }
   }
}
