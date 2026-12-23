package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class ajB extends ajE {
   public ajB() {
      super("Networth", "networth", "nw");
   }

   @Override
   public void a(List<Xl> var1, Pair<String, UUID> var2, aIR var3) {
      double var4 = 0.0;
      double var6 = 0.0;
      double var8 = 0.0;
      if (var3.profileId != null) {
         Optional var10 = oG.b(UUID.fromString(var3.profileId), (UUID)var2.getB());
         if (var10.isPresent()) {
            var4 = ((aiA.b)var10.get()).skyhelperMuseumNw;
            var6 = ((aiA.b)var10.get()).averageMuseumNw;
            var8 = ((aiA.b)var10.get()).binMuseumNw;
         }
      }

      var1.add(this.D(LC.b("Skyhelper: "), this.F(var3.generalStats.skyhelperSkyhelperNetworth + var4)));
      var1.add(this.D(LC.b("Average: "), this.F(var3.generalStats.skyhelperAverageNetworth + var6)));
      var1.add(this.D(LC.b("Lowest BIN: "), this.F(var3.generalStats.skyhelperLowestBinNetworth + var8)));
   }
}
