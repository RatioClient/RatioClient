package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.stream.Stream;

public class ajv implements ajg {
   @Override
   public void k(String[] var1) {
      if (var1.length == 2) {
         this.gx(var1[1]);
      } else {
         boolean var2 = ais.biq.aMG();
         Xl var3;
         if (var2) {
            var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Showing all routes in the current room!", WY.AQUA, WY.YELLOW));
         } else {
            var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ No longer showing all routes!", WY.AQUA, WY.YELLOW));
         }

         db.minecraft.UP().f(var3);
      }
   }

   private void gx(String var1) {
      Optional var2 = ais.biq.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         UP var8 = db.minecraft.UP();
         String var4 = var8.getName() + "-" + var1;
         Optional var5 = ais.biq.hH(var1);
         if (!var5.isPresent()) {
            var5 = ais.biq.hH(var4);
         }

         if (var5.isPresent()) {
            amb var6 = (amb)var5.get();
            ais.biq.b(var6);
            Xl var7 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Route found, showing: ", WY.AQUA, WY.GREEN));
            var7.s(aje.a(var6, ((alH)var2.get()).aLM(), WY.GRAY));
            db.minecraft.UP().f(var7);
         } else {
            Xl var9 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to find route: No route found with that name!", WY.AQUA, WY.RED));
            db.minecraft.UP().f(var9);
         }
      } else {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to find route: Current room id is unknown", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var3);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return var1.length == 2 ? ais.biq.fv(true).map(amb::aMm) : Stream.empty();
   }
}
