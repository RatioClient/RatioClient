package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Optional;
import java.util.stream.Stream;

public class ajj implements ajg {
   @Override
   public void k(String[] var1) {
      Optional var2 = ais.biq.aMJ();
      if (!var2.isPresent()) {
         Xl var10 = net.badlion.clientcommon.util.ab.mr(
            LC.b(
               "{0}[BLC] {1}✕ Failed to clone a route: Please select a route using {2}/route select [name]{1}, eg {2}/route select Soopyboo32-normal",
               WY.AQUA,
               WY.RED,
               WY.YELLOW
            )
         );
         db.minecraft.UP().f(var10);
      } else {
         Optional var3 = ais.biq.aMF();
         if (var3.isPresent() && ((alH)var3.get()).aLS()) {
            if (var1.length == 1) {
               Xl var12 = net.badlion.clientcommon.util.ab.mr(
                  LC.b("{0}[BLC] {1}✕ Failed to clone the route: Please give the route a name, eg {2}/route clone Normal", WY.AQUA, WY.RED, WY.YELLOW)
               );
               db.minecraft.UP().f(var12);
            } else {
               UP var11 = db.minecraft.UP();
               String var5 = var11.getName() + "-" + var1[1];
               amb var6 = new amb(((amh)var2.get()).aMW());

               try {
                  ais.biq.a(var6, ((alH)var3.get()).aLM(), var5);
                  ais.biq.f(var6.aMh().get(((amh)var2.get()).getIndex()));
               } catch (IOException var9) {
                  Xl var8 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to clone the route: {2}", WY.AQUA, WY.RED, var9.getMessage()));
                  db.minecraft.UP().f(var8);
                  return;
               }

               Xl var7 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ The route has been cloned to ", WY.AQUA, WY.GREEN));
               var7.s(aje.a(var6, var5, WY.GRAY));
               db.minecraft.UP().f(var7);
               ais.biq.f(var6.aMh().get(((amh)var2.get()).getIndex()));
            }
         } else {
            Xl var4 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to clone route: Current room id is unknown", WY.AQUA, WY.RED));
            db.minecraft.UP().f(var4);
         }
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return Stream.empty();
   }
}
