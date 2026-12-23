package net.badlion.a;
import mc.*;

import java.util.stream.Stream;

public class ajw implements ajg {
   @Override
   public void k(String[] var1) {
      Xl var2 = net.badlion.clientcommon.util.ab.mr(
         LC.b("{0}[BLC] {1}Please dont use spirit scepter as it will be detected as a superboom usage!", WY.AQUA, WY.YELLOW)
      );
      if (ais.biq.aMB().aMP()) {
         ais.biq.aMB().aMK();
         ais.biq.aME();
         ais.biq.aMB().startRecording();
         Xl var4 = net.badlion.clientcommon.util.ab.mr(
            LC.b("{0}[BLC] {1}✔ Reset current route recording, you are free to record the route now!", WY.AQUA, WY.GREEN)
         );
         db.minecraft.UP().f(var4);
         db.minecraft.UP().f(var2);
      } else {
         ais.biq.aMB().startRecording();
         ais.biq.aME();
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ You are free to record the route now!", WY.AQUA, WY.GREEN));
         db.minecraft.UP().f(var3);
         db.minecraft.UP().f(var2);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return Stream.empty();
   }
}
