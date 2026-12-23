package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

public class aju implements ajg {
   @Override
   public void k(String[] var1) {
      if (var1.length == 1) {
         Xl var7 = net.badlion.clientcommon.util.ab.mr(
            LC.b(
               "{0}[BLC] {1}✕ Failed to select the route: Please specify the name of the route to select, try doing {2}/route show{1} or {2}/route list{1} if you are unsure!",
               WY.AQUA,
               WY.RED,
               WY.YELLOW
            )
         );
         db.minecraft.UP().f(var7);
      } else {
         Optional var2 = ais.biq.aMF();
         if (var2.isPresent() && ((alH)var2.get()).aLS()) {
            UP var8 = db.minecraft.UP();
            String var4 = var1[1];
            Optional var5;
            if (var4.contains(":")) {
               List var6 = amr.hN(var4);
               var5 = ais.biq.ah(var6);
            } else {
               String var9 = var8.getName() + "-" + var1[1];
               var5 = ais.biq.hH(var4).map(amb::aMf);
               if (!var5.isPresent()) {
                  var5 = ais.biq.hH(var9).map(amb::aMf);
               }
            }

            if (!var5.isPresent()) {
               Xl var11 = net.badlion.clientcommon.util.ab.mr(
                  LC.b(
                     "{0}[BLC] {1}✕ Failed to select the route: No route exists under that name in this room, try doing {2}/route show{1} or {2}/route list{1} to see all the routes!",
                     WY.AQUA,
                     WY.RED,
                     WY.YELLOW
                  )
               );
               db.minecraft.UP().f(var11);
            } else {
               ais.biq.f((amh)var5.get());
               Xl var10 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Successfully selected the route ", WY.AQUA, WY.GREEN));
               var10.s(aje.a(((amh)var5.get()).aMW(), ((alH)var2.get()).aLM(), WY.GRAY));
               db.minecraft.UP().f(var10);
            }
         } else {
            Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to select the route: Current room id is unknown", WY.AQUA, WY.RED));
            db.minecraft.UP().f(var3);
         }
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return var1.length == 2 ? ais.biq.fv(true).map(amb::aMm) : Stream.empty();
   }
}
