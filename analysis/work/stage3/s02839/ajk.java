package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Optional;
import java.util.stream.Stream;

public class ajk implements ajg {
   @Override
   public void k(String[] var1) {
      if (var1.length == 1) {
         Xl var11 = net.badlion.clientcommon.util.ab.mr(
            LC.b(
               "{0}[BLC] {1}✕ Failed to delete the route: Please specify the name of the route to delete, try doing {2}/route show{1} or {2}/route list{1} if you are unsure!",
               WY.AQUA,
               WY.RED,
               WY.YELLOW
            )
         );
         db.minecraft.UP().f(var11);
      } else {
         Optional var2 = ais.biq.aMF();
         if (var2.isPresent() && ((alH)var2.get()).aLS()) {
            UP var12 = db.minecraft.UP();
            String var4 = var1[1];
            String var5 = var12.getName() + "-" + var1[1];
            String var6 = ((alH)var2.get()).aLM();
            Optional var7 = ais.biq.aMy().filter(var2x -> var2x.aMm().equals(var4) || var2x.aMm().equals(var5)).findFirst();
            var7.ifPresent(
               var2x -> ais.biq
                  .aMy()
                  .forEach(
                     var3x -> {
                        if (var3x.aMo().aNb() != null && var3x.aMo().aNb().stream().anyMatch(var1xxx -> var1xxx.a(ais.biq).map(amh::aMW).orElse(null) == var2x)
                           )
                         {
                           Xl var4x = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}! WARNING: Route ", WY.AQUA, WY.YELLOW));
                           var4x.s(aje.a(var3x, var6, WY.GRAY));
                           var4x.s(net.badlion.clientcommon.util.ab.mr(LC.b("{0} includes the deleted route in its swapOnComplete (", WY.YELLOW)));
                           var4x.s(aje.a(var3x.aMo().swapOnComplete, (alH)var2.get()));
                           var4x.s(net.badlion.clientcommon.util.ab.mr(LC.b("{0})", WY.YELLOW)));
                           db.minecraft.UP().f(var4x);
                        }

                        for (amh var5x : var3x.aMh()) {
                           amq var6x = var5x.aMX();
                           if (var6x.aNc() != null && var6x.aNc().stream().anyMatch(var1xxx -> var1xxx.a(ais.biq).map(amh::aMW).orElse(null) == var2x)) {
                              Xl var7x = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}! WARNING: Route ", WY.AQUA, WY.YELLOW));
                              var7x.s(aje.a(var3x, var6, WY.GRAY));
                              var7x.s(
                                 net.badlion.clientcommon.util.ab.mr(
                                    LC.b("{0} section {1} includes the deleted route in its swapOnLocked (", WY.YELLOW, var5x.getIndex() + 1)
                                 )
                              );
                              var7x.s(net.badlion.clientcommon.util.ab.mr(LC.b("{0})", WY.YELLOW)));
                              db.minecraft.UP().f(var7x);
                           }
                        }
                     }
                  )
            );

            try {
               boolean var8 = ais.biq.I(var6, var4);
               if (!var8) {
                  var8 = ais.biq.I(var6, var5);
               }

               if (!var8) {
                  Xl var14 = net.badlion.clientcommon.util.ab.mr(
                     LC.b(
                        "{0}[BLC] {1}✕ Failed to delete the route: No route exists under that name in this room, try doing {2}/route show{1} or {2}/route list{1} to see all the routes!",
                        WY.AQUA,
                        WY.RED,
                        WY.YELLOW
                     )
                  );
                  db.minecraft.UP().f(var14);
                  return;
               }

               ais.biq.aME();
               Xl var13 = net.badlion.clientcommon.util.ab.mr(
                  LC.b("{0}[BLC] {1}✔ Successfully deleted the route {2}{3}{1} in the room {2}{4}", WY.AQUA, WY.GREEN, WY.YELLOW, var4, var6)
               );
               db.minecraft.UP().f(var13);
            } catch (IOException var10) {
               Xl var9 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to delete the route: {2}", WY.AQUA, WY.RED, var10.getMessage()));
               db.minecraft.UP().f(var9);
            }
         } else {
            Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to delete the route: Current room id is unknown", WY.AQUA, WY.RED));
            db.minecraft.UP().f(var3);
         }
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return var1.length == 2 ? ais.biq.fv(true).map(amb::aMm) : Stream.empty();
   }
}
