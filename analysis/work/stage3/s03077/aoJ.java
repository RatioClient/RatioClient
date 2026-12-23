package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;

public enum aoJ {
   WEAPON(LC.cW("Weapons"), new aoK()),
   ARMOR(LC.cW("Armor"), new aoL()),
   ACCESSORY(LC.cW("Accessory"), new aoM()),
   PET(LC.cW("Pets"), new aoN()),
   DUNGEON(LC.cW("Dungeon"), new aoO()),
   COSMETIC(LC.cW("Cosmetic"), new aoP()),
   REFORGE(LC.cW("Reforge"), new aoQ()),
   ALL(LC.cW("All Items"), new aoR());

   public static final Set<aoJ> SET_ALL = EnumSet.of(ALL);
   private static final aoJ[] VALUES = values();
   private final String name;
   private final Function<List<String>, Boolean> filter;

   private aoJ(String var3, Function<List<String>, Boolean> var4) {
      this.name = var3;
      this.filter = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   private boolean matches(List<String> var1) {
      return (Boolean)this.filter.apply(var1);
   }

   public static int fromLore(List<String> var0) {
      int var1 = 1 << ALL.ordinal();
      if (var0.isEmpty()) {
         return var1;
      } else {
         for (aoJ var5 : VALUES) {
            if (var5.matches(var0)) {
               var1 |= 1 << var5.ordinal();
            }
         }

         return var1;
      }
   }

   public static boolean has(int var0, aoJ var1) {
      return (var0 & 1 << var1.ordinal()) != 0;
   }

   public static Set<aoJ> fromMask(int var0) {
      EnumSet var1 = EnumSet.of(ALL);

      for (aoJ var5 : VALUES) {
         if (has(var0, var5)) {
            var1.add(var5);
         }
      }

      return var1;
   }
}
