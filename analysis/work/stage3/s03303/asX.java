package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Map.Entry;

public class asX {
   private static final net.badlion.clientcommon.util.aY<XX> bYl = net.badlion.clientcommon.util.aY.v(() -> db.minecraft.UW().d(UX.OAK_PLANKS));
   private static final net.badlion.clientcommon.util.aY<XX> bYm = net.badlion.clientcommon.util.aY.v(() -> db.minecraft.UW().d(UX.STONE));
   private static final net.badlion.clientcommon.util.aY<XX> bYn = net.badlion.clientcommon.util.aY.v(() -> db.minecraft.UW().d(UX.DIRT));
   private static final net.badlion.clientcommon.util.aY<XX> bYo = net.badlion.clientcommon.util.aY.v(() -> db.minecraft.UW().d(UX.HAY_BLOCK));
   private static final net.badlion.clientcommon.util.aY<XX> bYp = net.badlion.clientcommon.util.aY.v(
      () -> db.minecraft.UW().d(db.getInstance().fr().is1_14AndUp() ? UX.SEAGRASS : UX.LEAVES)
   );
   private static final DecimalFormat bJk = new DecimalFormat("#.##");
   private asQ survival;

   public void c(asQ var1) {
      this.survival = var1;
   }

   public void d(Vg var1, List<Xl> var2) {
      boolean var3 = db.minecraft.getGameSettings().ahq();
      Wr var4 = db.minecraft.US();
      ArrayList var5 = new ArrayList();
      if (this.survival.bbI().isTrue() && var1.abf()) {
         int var6 = var1.abg();
         var5.add(net.badlion.clientcommon.util.ab.a(LC.b("{0} Harvest Level", " " + var6), WY.DARK_GREEN));
      }

      if (this.survival.bbJ().isTrue()) {
         float var12 = this.am(var1);
         if (var12 > 0.0F) {
            var5.add(net.badlion.clientcommon.util.ab.a(LC.b("{0} Mining Efficiency", " " + var12), WY.DARK_GREEN));
         }
      }

      if ((this.survival.bbD().isTrue() || var4 != null && var4.afJ() == Wk.ENCHANTMENT && this.survival.bbH().isTrue()) && !var1.aaR()) {
         int var13 = var1.kC().k(var1);
         if (var13 > 0) {
            var5.add(net.badlion.clientcommon.util.ab.a(LC.b("{0} Enchantability", " " + var13), WY.DARK_GREEN));
            if (this.survival.bbK().isTrue() && var4 != null && var4.afJ() == Wk.ENCHANTMENT) {
               for (int var7 = 0; var7 <= 2; var7++) {
                  var5.add(net.badlion.clientcommon.util.ab.mp(LC.b("Enchant Level {0}", "" + (var7 + 1))));
                  asO.b var8 = asO.b(var1, var7);

                  for (Entry var10 : var8.bbp().entrySet()) {
                     int var11 = ((asO.a)var10.getKey()).getLevel();
                     var5.add(net.badlion.clientcommon.util.ab.mp(((asO.a)var10.getKey()).bbo().cL(var11).ajq() + " " + bJk.format(var10.getValue()) + "%"));
                  }
               }
            }
         }
      }

      if (this.survival.bbE().isTrue() || var4 != null && var4.afJ() == Wk.ANVIL && this.survival.bbL().isTrue()) {
         int var14 = var1.abi();
         if (var14 > 0) {
            var5.add(net.badlion.clientcommon.util.ab.a(" " + LC.b("Repair Cost {0}", var14), WY.DARK_GREEN));
         }
      }

      if (this.survival.bbG().isTrue() && !var3 && var1.aaT() && (var1.aaS() || this.survival.bbF().isTrue())) {
         var5.add(net.badlion.clientcommon.util.ab.p("item.durability", var1.aaH() - var1.aaI(), var1.aaH(), WY.WHITE));
      }

      if (!var5.isEmpty()) {
         int var15 = this.a(var3, var2.size(), var1);
         var2.addAll(var15, var5);
      }
   }

   private float am(Vg var1) {
      Ve var2 = var1.kC();
      XX var3 = null;
      float var4 = 0.0F;
      if (var2.a(Vn.PICKAXE)) {
         var3 = bYm.get();
      } else if (var2.a(Vn.AXE)) {
         var3 = bYl.get();
      } else if (var2.a(Vn.HOE)) {
         var3 = bYo.get();
      } else if (var2.a(Vn.SHOVEL)) {
         var3 = bYn.get();
      } else if (var2.a(Vn.SHEARS)) {
         var3 = bYp.get();
      } else if (var2.a(Vn.TIERED_ITEM)) {
         var4 = var1.abh();
      }

      if (var3 != null) {
         var4 = var1.a(var3);
      }

      if (var4 > 1.0F) {
         int var5 = var1.b(UY.EFFICIENCY);
         if (var5 > 0) {
            var4 += var5 * var5 + 1;
         }
      }

      return var4;
   }

   private int a(boolean var1, int var2, Vg var3) {
      int var4 = 0;
      if (var1) {
         var4++;
         if (var3.aaM()) {
            var4++;
         }

         if (var3.aaS()) {
            var4++;
         }
      }

      return Math.max(0, var2 - var4);
   }
}
