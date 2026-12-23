package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class ajF extends ajE {
   public ajF() {
      super("Slayer Stats", "slayer");
   }

   @Override
   public void a(List<Xl> var1, Pair<String, UUID> var2, aIR var3) {
      aIR.A var4 = var3.slayerStats;
      aIR.x var5 = var3.playerSkills;
      var1.add(
         this.b(
            LC.b("Revenant"), var5.zombieSlayer, new int[]{var4.zombieKilled1, var4.zombieKilled2, var4.zombieKilled3, var4.zombieKilled4, var4.zombieKilled5}
         )
      );
      var1.add(this.b(LC.b("Tarantula"), var5.spiderSlayer, new int[]{var4.spiderKilled1, var4.spiderKilled2, var4.spiderKilled3, var4.spiderKilled4}));
      var1.add(this.b(LC.b("Sven"), var5.wolfSlayer, new int[]{var4.wolfKilled1, var4.wolfKilled2, var4.wolfKilled3, var4.wolfKilled4}));
      var1.add(this.b(LC.b("Enderman"), var5.endermanSlayer, new int[]{var4.endermanKilled1, var4.endermanKilled2, var4.endermanKilled3, var4.endermanKilled4}));
      var1.add(this.b(LC.b("Blaze"), var5.blazeSlayer, new int[]{var4.blazeKilled1, var4.blazeKilled2, var4.blazeKilled3, var4.blazeKilled4}));
   }
}
