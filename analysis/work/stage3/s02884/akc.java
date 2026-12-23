package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

public class akc {
   public static final List<ajZ> biL = new ArrayList<>();

   public static Xl c(Xl var0, int var1) {
      return a(var0, var1, biL);
   }

   public static Xl a(Xl var0, int var1, List<ajZ> var2) {
      AtomicReference var3 = new AtomicReference<>(var0);
      String var4 = var0.ajq();
      String var5 = var0.ajo();
      var2.stream().filter(fs(var1)).filter(akc::b).filter(var2x -> a(var2x, var5, var4)).forEach(var1x -> {
         BiFunction var2x = var1x.aHN();
         aka var3x = new aka();
         var3x.qE = (Xl)var3.get();
         var3x.bqz = var1x.aHR();
         if (var2x != null) {
            var3.set(var2x.apply(var3x, var1x.aHP()));
         } else {
            var1x.aHO().accept(var3x, var1x.aHP());
         }
      });
      return (Xl)var3.get();
   }

   @NotNull
   private static Predicate<ajZ> fs(int var0) {
      return var1 -> var1.getType() == var0;
   }

   private static boolean a(ajZ var0, String var1, String var2) {
      if (var0.aHS()) {
         return true;
      } else {
         boolean var3 = false;
         String var4 = var1;
         if (var0.aHM()) {
            var4 = var2;
         }

         if (var0.aHQ()) {
            var4 = WY.getTextWithoutFormattingCodes(var4);
         }

         if (var0.aHT()) {
            var4 = var4.trim();
         }

         var0.hp(var4);
         String var5 = var0.getString();
         List var6 = var0.aHJ();
         boolean var7 = var5 != null || var6 != null;
         ake var8 = var0.aHK();
         if (var5 != null) {
            var3 = a(var8, var5, var4);
         } else if (var6 != null) {
            for (String var10 : var6) {
               var3 = a(var8, var10, var4);
               if (var3) {
                  break;
               }
            }
         }

         Pattern var11 = var0.getPattern();
         if (var11 != null) {
            Matcher var12 = var11.matcher(var4);
            var0.a(var12);
            var3 = var7 ? var3 && var12.matches() : var12.matches();
         }

         return var3;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static boolean a(ake var0, String var1, String var2) {
      boolean var3 = false;
      switch (var0) {
         case EQUALS:
            var3 = var1.equals(var2);
            break;
         case EQUALS_IGNORE_CASE:
            var3 = var1.equalsIgnoreCase(var2);
            break;
         case STARTS_WITH:
            var3 = var2.startsWith(var1);
            break;
         case ENDS_WITH:
            var3 = var2.endsWith(var1);
            break;
         case CONTAINS:
            var3 = var2.contains(var1);
      }

      return var3;
   }

   private static boolean b(ajZ var0) {
      return var0.aHL().stream().allMatch(Supplier::get);
   }
}
