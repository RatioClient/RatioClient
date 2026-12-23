package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Optional;
import java.util.stream.Stream;

public class ajr implements ajg {
   @Override
   public void k(String[] var1) {
      if (var1.length == 1) {
         Xl var10 = net.badlion.clientcommon.util.ab.mr(
            LC.b(
               "{0}[BLC] {1}✕ Failed to save the route: Please give the route a name, eg {2}/route save Normal{1} or {2}/route save Alternate{1} or {2}/route save AotvLess{1} ect",
               WY.AQUA,
               WY.RED,
               WY.YELLOW
            )
         );
         db.minecraft.UP().f(var10);
      } else {
         Optional var2 = ais.biq.aMF();
         if (var2.isPresent() && ((alH)var2.get()).aLS()) {
            UP var11 = db.minecraft.UP();
            String var4 = var11.getName() + "-" + var1[1];
            String var5 = ((alH)var2.get()).aLM();

            Optional var6;
            try {
               var6 = ais.biq.aMB().J(var5, var4);
            } catch (IOException var9) {
               Xl var8 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to save the route: {2}", WY.AQUA, WY.RED, var9.getMessage()));
               db.minecraft.UP().f(var8);
               return;
            }

            if (!var6.isPresent()) {
               Xl var12 = net.badlion.clientcommon.util.ab.mr(
                  LC.b("{0}[BLC] {1}✕ Failed to save the route: No route currently being recorded!", WY.AQUA, WY.RED)
               );
               db.minecraft.UP().f(var12);
            } else {
               ais.biq.aME();
               amb var7 = (amb)var6.get();
               Xl var13 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ The route has been saved to ", WY.AQUA, WY.GREEN));
               var13.s(aje.a(var7, var5, WY.GRAY));
               db.minecraft.UP().f(var13);
            }
         } else {
            Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to save the route: Current room id is unknown", WY.AQUA, WY.RED));
            db.minecraft.UP().f(var3);
         }
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return Stream.empty();
   }
}
