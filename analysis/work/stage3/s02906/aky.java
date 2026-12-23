package net.badlion.a;
import mc.*;

import java.util.Locale;

public enum aky {
   PROTECTOR("Protector", WY.DARK_BLUE),
   OLD("Old", WY.GRAY),
   WISE("Wise", WY.BLUE),
   UNSTABLE("Unstable", WY.BLACK),
   YOUNG("Young", WY.WHITE),
   STRONG("Strong", WY.RED),
   SUPERIOR("Superior", WY.GOLD);

   private final String displayName;
   private final WY color;

   private aky(String var3, WY var4) {
      this.displayName = var3;
      this.color = var4;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public WY getColor() {
      return this.color;
   }

   public static aky fromName(String var0) {
      for (aky var4 : values()) {
         if (var4.name().equals(var0.toUpperCase(Locale.US))) {
            return var4;
         }
      }

      return null;
   }
}
