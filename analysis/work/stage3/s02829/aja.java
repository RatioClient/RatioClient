package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import org.jetbrains.annotations.NotNull;

public class aja implements Vq.a {
   @Override
   public String getCommandName() {
      return "price";
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return "/" + this.getCommandName();
   }

   @Override
   public List<String> abM() {
      return Collections.singletonList("worth");
   }

   @Override
   public void i(String[] var1) {
      UP var2 = db.minecraft.UP();
      Vg var3 = var2.YD();
      if (var3.isEmpty()) {
         Xl var15 = net.badlion.clientcommon.util.ab.a(WY.AQUA + "[BLC] " + WY.WHITE + "You must be holding an item to use this command!", WY.WHITE);
         db.minecraft.UP().f(var15);
      } else {
         aRh var4 = ais.bgX.a(var3.aaN(), new aRe().id(true));
         if (var4 == null) {
            Xl var18 = net.badlion.clientcommon.util.ab.a(WY.AQUA + "[BLC] " + WY.WHITE + "Failed to calculate item's worth!", WY.WHITE);
            db.minecraft.UP().f(var18);
         } else {
            Xl var5 = net.badlion.clientcommon.util.ab.a(
               WY.AQUA + "[BLC] " + WY.GRAY + "Price Analysis (Total: $" + WY.GOLD + String.format(Locale.ROOT, "%,.0f", var4.ceJ) + WY.GRAY + ")", WY.WHITE
            );
            db.minecraft.UP().f(var5);
            int var6 = var3.getStackSize();
            if (var6 > 1) {
               var5 = net.badlion.clientcommon.util.ab.a(
                  WY.AQUA + "[BLC] " + WY.GRAY + "Stack Price (Total: $" + WY.GOLD + String.format(Locale.ROOT, "%,.0f", var4.ceJ * var6) + WY.GRAY + ")",
                  WY.WHITE
               );
               db.minecraft.UP().f(var5);
            }

            ArrayList var7 = new ArrayList<>(var4.cZe.keySet());
            EnumMap var8 = new EnumMap<>(aRg.class);

            for (aRg var10 : var7) {
               double var11 = 0.0;

               for (aRh.a var14 : var4.cZe.get(var10)) {
                  var11 += var14.cZh;
               }

               var8.put(var10, var11);
            }

            var7.sort((var1x, var2x) -> {
               double var3x = (Double)var8.get(var1x);
               double var5x = (Double)var8.get(var2x);
               return Double.compare(var5x, var3x);
            });

            for (aRg var20 : var7) {
               var5 = net.badlion.clientcommon.util.ab.a(
                  WY.LIGHT_PURPLE + asA.kg(var20.name()) + WY.GRAY + ": $" + WY.GOLD + String.format(Locale.ROOT, "%,.0f", var8.get(var20)), WY.WHITE
               );
               List var21 = var4.cZe.get(var20);
               var21.sort((var0, var1x) -> Double.compare(var1x.cZh, var0.cZh));
               StringBuilder var12 = new StringBuilder();

               for (aRh.a var23 : var21) {
                  if (var12.length() > 0) {
                     var12.append("\n");
                  }

                  var12.append(WY.WHITE);
                  var12.append(asA.kg(var23.cZg));
                  var12.append(WY.GRAY);
                  if (var23.count != 1) {
                     var12.append(" x");
                     var12.append(var23.count);
                  }

                  var12.append(": $");
                  var12.append(WY.GOLD);
                  var12.append(String.format(Locale.ROOT, "%,.0f", var23.cZh));
               }

               var5.c(var5.ajw().c(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(var12.toString())));
               db.minecraft.UP().f(var5);
            }
         }
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return new ArrayList<>();
   }

   @Override
   public boolean isEnabled() {
      return asw.isOnSkyblock();
   }
}
