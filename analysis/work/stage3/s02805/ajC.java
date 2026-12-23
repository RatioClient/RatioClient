package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class ajC extends ajE {
   public ajC() {
      super("General Player Stats", "playeroverview", "pov");
   }

   @Override
   public void a(List<Xl> var1, Pair<String, UUID> var2, aIR var3) {
      aIR.x var4 = var3.playerSkills;
      aIR.s var5 = var3.overallStats;
      aIR.o var6 = var3.levelingStats;
      var1.add(
         this.a(
            LC.b("Skyblock Level: "),
            "" + var6.totalLevel,
            net.badlion.clientcommon.util.ab.a(
               net.badlion.clientcommon.util.ab.a(LC.b("Total Experience: "), ajE.bje),
               net.badlion.clientcommon.util.ab.a(this.F(var6.totalExperience) + "", ajE.bjf)
            )
         )
      );
      var1.add(this.a(var4));
      var1.add(this.a(LC.b("Catacombs"), var4.catacombs));
      var1.add(this.b(var4));
      var1.add(this.D(LC.b("Bestiary Milestone: "), this.F(var3.bestiaryStats.milestone)));
      var1.add(net.badlion.clientcommon.util.ab.bBa());
      var1.add(
         this.a(
            LC.b("Total Coins: "),
            this.F((long)(var5.coinPurse + var5.bankBalance)),
            net.badlion.clientcommon.util.ab.a(
               net.badlion.clientcommon.util.ab.a(LC.b("Bank: "), ajE.bje),
               net.badlion.clientcommon.util.ab.a(this.F(var3.overallStats.bankBalance) + "\n", ajE.bjf),
               net.badlion.clientcommon.util.ab.a(LC.b("Purse: "), ajE.bje),
               net.badlion.clientcommon.util.ab.a(this.F(var3.overallStats.coinPurse), ajE.bjf)
            )
         )
      );
      var1.add(
         this.a(
            LC.b("Net Worth: "),
            this.F(var3.generalStats.skyhelperAverageNetworth),
            net.badlion.clientcommon.util.ab.a(
               net.badlion.clientcommon.util.ab.a(LC.b("Lowest BIN: "), ajE.bje),
               net.badlion.clientcommon.util.ab.a(this.F(var3.generalStats.skyhelperLowestBinNetworth), ajE.bjf)
            )
         )
      );
   }

   private Xl a(aIR.x var1) {
      aIR.w var2 = var1.runecrafting;
      aIR.w var3 = var1.combat;
      aIR.w var4 = var1.mining;
      aIR.w var5 = var1.alchemy;
      aIR.w var6 = var1.farming;
      aIR.w var7 = var1.taming;
      aIR.w var8 = var1.enchanting;
      aIR.w var9 = var1.fishing;
      aIR.w var10 = var1.foraging;
      aIR.w var11 = var1.carpentry;
      aIR.w var12 = var1.social;
      double var13 = (var3.level + var4.level + var5.level + var6.level + var7.level + var8.level + var9.level + var10.level + var11.level) / 9.0;
      return this.a(
         LC.b("Average Skill Level: "),
         "" + net.badlion.clientcommon.util.bv.ax(var13),
         net.badlion.clientcommon.util.ab.b(
            net.badlion.clientcommon.util.ab.b(LC.b("All Skill Levels: {0}", "\n\n"), ajE.bje, 2),
            net.badlion.clientcommon.util.ab.a(LC.b("Runecrafting: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var2.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Social: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var12.level + "\n\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Combat: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var3.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Mining: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var4.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Alchemy: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var5.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Farming: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var6.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Taming: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var7.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Enchanting: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var8.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Fishing: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var9.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Foraging: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var10.level + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Carpentry: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a("" + var11.level, ajE.bjf)
         )
      );
   }

   private Xl b(aIR.x var1) {
      aIR.w var2 = var1.zombieSlayer;
      aIR.w var3 = var1.spiderSlayer;
      aIR.w var4 = var1.wolfSlayer;
      aIR.w var5 = var1.endermanSlayer;
      aIR.w var6 = var1.blazeSlayer;
      String var7 = this.F(var2.totalExperience + var3.totalExperience + var4.totalExperience + var5.totalExperience + var6.totalExperience);
      return this.a(
         LC.b("Slayer Experience: "),
         var7,
         net.badlion.clientcommon.util.ab.b(
            net.badlion.clientcommon.util.ab.b(LC.b("All Slayers: {0}", "\n\n"), ajE.bje, 2),
            net.badlion.clientcommon.util.ab.a(LC.b("Revenant: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.F(var2.totalExperience) + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Tarantula: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.F(var3.totalExperience) + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Sven: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.F(var4.totalExperience) + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Enderman: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.F(var5.totalExperience) + "\n", ajE.bjf),
            net.badlion.clientcommon.util.ab.a(LC.b("Blaze: "), ajE.bje),
            net.badlion.clientcommon.util.ab.a(this.F(var6.totalExperience), ajE.bjf)
         )
      );
   }
}
