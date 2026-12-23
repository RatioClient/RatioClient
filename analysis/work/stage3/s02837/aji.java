package net.badlion.a;
import mc.*;

import java.util.stream.Stream;

public class aji implements ajg {
   @Override
   public void k(String[] var1) {
      if (!ais.biq.aMB().aMP()) {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ You are not currently recording a route!", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var3);
      } else {
         ais.biq.aMB().aMK();
         ais.biq.aME();
         Xl var2 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ The route recording has been cancelled!", WY.AQUA, WY.YELLOW));
         db.minecraft.UP().f(var2);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return Stream.empty();
   }
}
