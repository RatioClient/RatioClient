package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.badlion.clientcommon.util.Pair;

public class ajA extends ajE {
   public ajA() {
      super("HOTM Stats", "hotmdata");
   }

   @Override
   public void a(List<Xl> var1, Pair<String, UUID> var2, aIR var3) {
      aIR.q var4 = var3.miningStats;
      var1.add(this.a("HOTM", var4.heartOfTheMountain));
      var1.add(net.badlion.clientcommon.util.ab.bBa());
      if (var4.treePerks != null) {
         var1.add(this.r(var4.treePerks));
      }

      var1.add(this.D(LC.b("Nucleus Runs Completed: "), "" + var4.nucleusRuns));
      var1.add(this.D(LC.b("Mithril Powder: "), this.F(var4.mithrilPowder) + "/" + this.F(var4.totalMithrilPowder)));
      var1.add(this.D(LC.b("Gemstone Powder: "), this.F(var4.gemstonePowder) + "/" + this.F(var4.totalGemstonePowder)));
      var1.add(this.D(LC.b("Glacite Powder: "), this.F(var4.glacitePowder) + "/" + this.F(var4.totalGlacitePowder)));
   }

   private Xl r(Map<String, Object> var1) {
      Xl var2 = net.badlion.clientcommon.util.ab.a(LC.b("Unlocked Perks:{0}", "\n\n"), ajE.bje);
      if (!var1.isEmpty()) {
         int var3 = 0;

         for (net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.c var7 : net.badlion.clientcommon.mods.misc.skyblockaddons.mods.O.c.values()) {
            Object var8 = var1.get(var7.getId());
            if (var8 != null) {
               String var9 = var7.getName();
               Xl var10 = net.badlion.clientcommon.util.ab.a(var9 + ": ", ajE.bje);
               if (var8 instanceof Boolean) {
                  boolean var11 = (Boolean)var8;
                  var2 = net.badlion.clientcommon.util.ab.a(
                     var2, var10, net.badlion.clientcommon.util.ab.a((var11 ? LC.b("Enabled") : LC.b("Disabled")) + "\n", ajE.bjf)
                  );
               } else if (var8 instanceof Double) {
                  double var13 = (Double)var8;
                  var2 = net.badlion.clientcommon.util.ab.a(
                     var2, var10, net.badlion.clientcommon.util.ab.a(net.badlion.clientcommon.util.bv.aJ((int)var13) + "\n", ajE.bjf)
                  );
               }

               if (var3++ >= 16) {
                  break;
               }
            }
         }
      } else {
         var2 = net.badlion.clientcommon.util.ab.a(var2, net.badlion.clientcommon.util.ab.a(LC.b("No Perks Unlocked."), WY.RED));
      }

      return this.a(LC.b("Tree Perks "), LC.b("(Hover)"), var2);
   }
}
