package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;

public enum app {
   RUBY("Ruby", "❤", WY.RED),
   AMETHYST("Amethyst", "❈", WY.DARK_PURPLE),
   JADE("Jade", "☘", WY.GREEN),
   SAPPHIRE("Sapphire", "✎", WY.AQUA),
   AMBER("Amber", "⸕", WY.GOLD),
   TOPAZ("Topaz", "✧", WY.YELLOW),
   JASPER("Jasper", "❁", WY.LIGHT_PURPLE),
   OPAL("Opal", "❂", WY.WHITE),
   ONYX("Onyx", "☣", WY.BLACK),
   CITRINE("Citrine", "☘", WY.DARK_RED),
   PERIDOT("Peridot", "☘", WY.DARK_GREEN),
   AQUAMARINE("Aquamarine", "α", WY.DARK_AQUA);

   private final String name;
   private final String character;
   private final WY color;

   private app(String var3, String var4, WY var5) {
      this.name = var3;
      this.character = var4;
      this.color = var5;
   }

   public String getName() {
      return this.name;
   }

   public String getCharacter() {
      return this.character;
   }

   public WY getColor() {
      return this.color;
   }

   public static double getGemstoneStats(app var0, apo var1, asF var2) {
      if (var2 == null) {
         return -1.0;
      } else {
         Map var3 = ais.bhM.aPg();
         if (var3 != null && !var3.isEmpty()) {
            Map var4 = (Map)var3.get(var1);
            if (var4 != null && !var3.isEmpty()) {
               List var5 = (List)var4.get(var0);
               String var6 = null;
               if (var5 != null) {
                  for (String var8 : var5) {
                     if (var8.startsWith(var2.name())) {
                        var6 = var8.split(":")[1];
                     }
                  }
               }

               if (var6 == null) {
                  return -1.0;
               } else {
                  try {
                     return Double.parseDouble(var6);
                  } catch (NumberFormatException var9) {
                     return -1.0;
                  }
               }
            } else {
               return -1.0;
            }
         } else {
            return -1.0;
         }
      }
   }
}
