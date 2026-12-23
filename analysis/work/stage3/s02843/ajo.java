package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.stream.Stream;

public class ajo implements ajg {
   @Override
   public void k(String[] var1) {
      Optional var2 = ais.biq.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         Xl var4 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Routes in current room:", WY.AQUA, WY.GREEN));
         ais.biq
            .fv(true)
            .forEach(
               var2x -> {
                  var4.s(net.badlion.clientcommon.util.ab.mr(LC.b("\n{0} - ", WY.GRAY)));
                  boolean var3x = ais.biq.aMy().anyMatch(var1xx -> var1xx == var2x);
                  boolean var4x = false;
                  if (!var3x) {
                     var4.s(net.badlion.clientcommon.util.ab.a("[B]", WY.YELLOW).b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Builtin!"))));
                     var4x = true;
                  }

                  if (var2x.aMo().hidden) {
                     var4.s(net.badlion.clientcommon.util.ab.a("[H]", WY.YELLOW).b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Hidden!"))));
                     var4x = true;
                  }

                  if (var4x) {
                     var4.s(net.badlion.clientcommon.util.ab.mr(LC.b(" ", WY.GRAY)));
                  }

                  var4.s(aje.a(var2x, ((alH)var2.get()).aLL(), WY.GREEN));
                  var4.s(net.badlion.clientcommon.util.ab.mr(LC.b(" ", WY.GRAY)));
                  var4.s(
                     net.badlion.clientcommon.util.ab.a(LC.b("[SELECT]"), WY.YELLOW)
                        .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to select this route!")))
                        .b(UV.a.RUN_COMMAND, "/route select " + var2x.aMm())
                  );
               }
            );
         db.minecraft.UP().f(var4);
      } else {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: Current room id is unknown", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var3);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return Stream.empty();
   }
}
