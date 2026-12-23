package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.stream.Stream;

public class ajl implements ajg {
   @Override
   public void k(String[] var1) {
      Optional var2 = ais.biq.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         Optional var5 = ais.biq.aMJ();
         if (!var5.isPresent()) {
            Xl var6 = net.badlion.clientcommon.util.ab.mr(
               LC.b("{0}[BLC] {1}✕ Failed to deselect the route: No route currently selected", WY.AQUA, WY.RED, WY.YELLOW)
            );
            db.minecraft.UP().f(var6);
         } else {
            ais.biq.f(null);
            Xl var4 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Successfully deselected the route ", WY.AQUA, WY.GREEN));
            var4.s(aje.a(((amh)var5.get()).aMW(), ((alH)var2.get()).aLM(), WY.GRAY));
            db.minecraft.UP().f(var4);
         }
      } else {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to deselect route: Current room id is unknown", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var3);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return Stream.of();
   }
}
