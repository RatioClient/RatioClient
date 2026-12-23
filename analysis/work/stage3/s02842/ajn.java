package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.stream.Stream;

public class ajn implements ajg {
   @Override
   public void k(String[] var1) {
      if (var1.length == 1) {
         Xl var9 = net.badlion.clientcommon.util.ab.mr(
            LC.b("{0}[BLC] {1}✕ Failed to find route: Please specify the name of the route to find!", WY.AQUA, WY.RED, WY.YELLOW)
         );
         db.minecraft.UP().f(var9);
      } else {
         Optional var2 = ais.biq.aMF();
         if (var2.isPresent() && ((alH)var2.get()).aLS()) {
            UP var10 = db.minecraft.UP();
            String var4 = var1[1];
            String var5 = var10.getName() + "-" + var1[1];
            Optional var6 = ais.biq.hH(var4);
            if (!var6.isPresent()) {
               var6 = ais.biq.hH(var5);
            }

            if (var6.isPresent()) {
               amb var7 = (amb)var6.get();
               Xl var8 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Route found: ", WY.AQUA, WY.GREEN));
               var8.s(aje.a(var7, ((alH)var2.get()).aLM(), WY.GRAY));
               db.minecraft.UP().f(var8);
            } else {
               Xl var11 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to find route: No route found with that name!", WY.AQUA, WY.RED));
               db.minecraft.UP().f(var11);
            }
         } else {
            Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to find route: Current room id is unknown", WY.AQUA, WY.RED));
            db.minecraft.UP().f(var3);
         }
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return Stream.empty();
   }
}
