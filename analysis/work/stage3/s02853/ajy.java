package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class ajy extends ajE {
   public ajy() {
      super("Catacombs Stats", "catacombs", "cata");
   }

   @Override
   public void a(List<Xl> var1, Pair<String, UUID> var2, aIR var3) {
      aIR.i var4 = var3.dungeonStats;
      var1.add(this.a(LC.b("Catacombs"), var3.playerSkills.catacombs));
      var1.add(this.D(LC.b("Secrets Found: "), LC.b("" + var4.totalSecrets)));
      var1.add(net.badlion.clientcommon.util.ab.bBa());
      aIR.h var5 = var4.archer;
      aIR.h var6 = var4.berserk;
      aIR.h var7 = var4.healer;
      aIR.h var8 = var4.mage;
      aIR.h var9 = var4.tank;
      double var10 = (var5.level + var6.level + var7.level + var8.level + var9.level) / 5.0;
      var1.add(this.D(LC.b("Class Average Level: "), LC.b("" + var10)));
      var1.add(this.a("Archer", var5));
      var1.add(this.a("Berserk", var6));
      var1.add(this.a("Healer", var7));
      var1.add(this.a("Mage", var8));
      var1.add(this.a("Tank", var9));
      var1.add(net.badlion.clientcommon.util.ab.bBa());
      var1.add(this.a(var4));

      for (ajy.a var15 : ajy.a.values()) {
         var1.add(this.a(var4, var15));
      }
   }

   private Xl a(aIR.i var1) {
      return this.a(
         LC.b("Total Runs: "),
         "" + var1.totalRuns,
         net.badlion.clientcommon.util.ab.b(
            net.badlion.clientcommon.util.ab.a(LC.b("Runs Count Per Floor: {0}", "\n\n"), ajE.bje),
            this.D(LC.b("Floor {0}: ", 1), var1.bonzoKills + "\n"),
            this.D(LC.b("Floor {0}: ", 2), var1.scarfKills + "\n"),
            this.D(LC.b("Floor {0}: ", 3), var1.professorKills + "\n"),
            this.D(LC.b("Floor {0}: ", 4), var1.thornKills + "\n"),
            this.D(LC.b("Floor {0}: ", 5), var1.lividKills + "\n"),
            this.D(LC.b("Floor {0}: ", 6), var1.sadanKills + "\n"),
            this.D(LC.b("Floor {0}: ", 7), var1.necronKills + "\n"),
            this.D(LC.b("Floor {0}: ", "M1"), var1.bonzoMKills + "\n"),
            this.D(LC.b("Floor {0}: ", "M2"), var1.scarfMKills + "\n"),
            this.D(LC.b("Floor {0}: ", "M3"), var1.professorMKills + "\n"),
            this.D(LC.b("Floor {0}: ", "M4"), var1.thornMKills + "\n"),
            this.D(LC.b("Floor {0}: ", "M5"), var1.lividMKills + "\n"),
            this.D(LC.b("Floor {0}: ", "M6"), var1.sadanMKills + "\n"),
            this.D(LC.b("Floor {0}: ", "M7"), var1.necronMKills + "")
         )
      );
   }

   private Xl a(aIR.i var1, ajy.a var2) {
      Xl var3 = net.badlion.clientcommon.util.ab.a(LC.b("Best {0} Times: {1}", var2.getName(), "\n\n"), ajE.bje);

      for (int var4 = 0; var4 < var1.floorStats.length; var4++) {
         aIR.j var5 = var1.floorStats[var4];
         int var6 = var4 + 1;
         String var7 = var4 > 6 ? "M" + (var6 - 7) : "" + var6;
         String var8 = "";
         switch (var2) {
            case REGULAR:
               var8 = var5.bestTime == 0 ? "N/A" : this.fe(var5.bestTime);
               break;
            case S:
               var8 = var5.bestSTime == 0 ? "N/A" : this.fe(var5.bestSTime);
               break;
            case SS:
               var8 = var5.bestSSTime == 0 ? "N/A" : this.fe(var5.bestSSTime);
         }

         var3 = net.badlion.clientcommon.util.ab.a(var3, this.D(LC.b("Floor {0}: ", var7), var8));
         if (var4 != var1.floorStats.length - 1) {
            var3 = net.badlion.clientcommon.util.ab.a(var3, net.badlion.clientcommon.util.ab.mp("\n"));
         }
      }

      return this.a(LC.b("Best {0} Times", var2.getName()), LC.b(" (Hover)"), var3);
   }

   private Xl a(String var1, int var2, aIR.j var3) {
      Xl var4 = null;
      if (var3 != null) {
         var4 = net.badlion.clientcommon.util.ab.b(
            net.badlion.clientcommon.util.ab.a(LC.b("Best Time: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.fe(var3.bestTime) + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Best S Time: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.fe(var3.bestSTime) + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Best S+ Time: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.fe(var3.bestSSTime) + "", ajE.bjf)
         );
      }

      return this.a(var1 + ": ", var2 + "", var4);
   }

   private static enum a {
      REGULAR(LC.cW("Overall")),
      S("S"),
      SS("S+");

      private final String name;

      private a(String var3) {
         this.name = var3;
      }

      public String getName() {
         return this.name;
      }
   }
}
