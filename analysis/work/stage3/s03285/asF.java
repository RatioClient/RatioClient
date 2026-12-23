package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public enum asF {
   COMMON("COMMON", WY.WHITE),
   UNCOMMON("UNCOMMON", WY.GREEN),
   RARE("RARE", WY.BLUE),
   EPIC("EPIC", WY.DARK_PURPLE),
   LEGENDARY("LEGENDARY", WY.GOLD),
   MYTHIC("MYTHIC", WY.LIGHT_PURPLE),
   DIVINE("DIVINE", WY.AQUA),
   SUPREME("SUPREME", WY.DARK_RED),
   SPECIAL("SPECIAL", WY.RED),
   VERY_SPECIAL("VERY SPECIAL", WY.RED),
   ULTIMATE("ULTIMATE", WY.DARK_RED),
   ADMIN("ADMIN", WY.DARK_RED);

   private static final Pattern RARITY_PATTERN = Pattern.compile("(§[0-9a-f]§l§ka§r )?([§0-9a-fk-or]+)(?<rarity>[A-Z]+( [A-Z]+)*)");
   private static final Pattern PET_RARITY_PATTERN = Pattern.compile("§7\\[Lvl \\d+] (§\\w)*\\w+");
   private static final asF[] VALUES = values();
   private static final Cache<Vg, Optional<asF>> RARITY_CACHE = Caffeine.newBuilder().expireAfterWrite(5000L, TimeUnit.MILLISECONDS).build();
   private final String loreName;
   private final WY colorCode;

   private asF(String var3, WY var4) {
      this.loreName = var3;
      this.colorCode = var4;
   }

   public static asF getRarityColorFromString(String var0) {
      if (var0.contains("§a")) {
         return UNCOMMON;
      } else if (var0.contains("§9")) {
         return RARE;
      } else if (var0.contains("§5")) {
         return EPIC;
      } else if (var0.contains("§6")) {
         return LEGENDARY;
      } else if (var0.contains("§d")) {
         return MYTHIC;
      } else if (var0.contains("§b")) {
         return DIVINE;
      } else if (var0.contains("§4")) {
         return ULTIMATE;
      } else {
         return var0.contains("§c") ? SPECIAL : COMMON;
      }
   }

   public static asF fromItem(Vg var0) {
      if (var0 == null) {
         return null;
      } else {
         Optional var1 = (Optional)RARITY_CACHE.get(var0, var0x -> {
            if (var0x.aaG() && var0x.getDisplayName().contains("Auto-Craft Slot")) {
               List var1x = var0x.dB(false);
               if (var1x.size() > 1) {
                  String var2 = (String)var1x.get(1);
                  if (var2.contains("Item: ")) {
                     return Optional.of(getRarityColorFromString(var2.split("Item: ")[1]));
                  }
               }
            }

            if (var0x.aaG()) {
               Matcher var3 = PET_RARITY_PATTERN.matcher(var0x.getDisplayName());
               if (var3.find()) {
                  return Optional.of(getRarityColorFromString(var3.group(0)));
               }
            }

            List var4 = var0x.dB(false);
            return Optional.ofNullable(fromLore(var4));
         });
         return (asF)var1.orElse(null);
      }
   }

   public static asF fromLore(List<String> var0) {
      for (int var1 = var0.size() - 1; var1 >= 0; var1--) {
         Matcher var2 = RARITY_PATTERN.matcher((CharSequence)var0.get(var1));
         if (var2.find()) {
            String var3 = var2.group("rarity");
            if (var3.startsWith("SHINY ")) {
               var3 = var3.replace("SHINY ", "");
            }

            for (asF var7 : VALUES) {
               if (var3.startsWith(var7.loreName)) {
                  return var7;
               }
            }
         }
      }

      return null;
   }

   public static asF fromColorCode(WY var0) {
      for (asF var4 : VALUES) {
         if (var4.getColorCode() == var0) {
            return var4;
         }
      }

      return null;
   }

   public WY getColorCode() {
      return this.colorCode;
   }
}
