package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class afj extends aiP {
   @aBP
   @aiM
   private List<afl> overrides = new ArrayList<>();
   @aBP
   @aiM
   private MutableBoolean makeHypermaxBold = new MutableBoolean(true);
   @aBP
   @aiM
   private MutableBoolean affectUltimateEnchants = new MutableBoolean(false);
   private transient List<afk> baZ = new ArrayList<>();

   @Override
   public YN<?, ?> B(Runnable var1) {
      ais var2 = aiP.getSkyblockAddons();
      alo var3 = new alo(new Zh(LC.b("Custom Enchant Colors"), var2.useCustomEnchantColors, var1x -> var1.run()), this.aDV(), var1)
         .b(
            var2.useCustomEnchantColors.isTrue(),
            new Zj(LC.b("Normal Enchant Color"), var2.globalColor).aoK(),
            new Zj(LC.b("Max Enchant Color"), var2.globalMaxColor).aoK(),
            new Zj(LC.b("HyperMax Enchant Color"), var2.globalHyperMaxColor).aoK(),
            new Zh(LC.b("Make HyperMax Bold"), this.makeHypermaxBold),
            new Zh(LC.b("Include Ultimate Enchants In Default Colors"), this.affectUltimateEnchants)
         )
         .b(var2.useCustomEnchantColors.isTrue(), LC.b("Add User Custom Color Override"), () -> {
            this.awW();
            var1.run();
         });
      if (var2.useCustomEnchantColors.isTrue()) {
         int var4 = 0;

         for (afl var6 : this.overrides) {
            var3.b(
               new alo(new Zh(LC.b("Enchant Override - {0}", var6.getName()), var6.getEnabled()), this.gv("override-" + var4), var1)
                  .b(new Ze<>(LC.b("Enchant"), var6.awZ(), asu.values(), var2x -> {
                     var6.a(var2x);
                     var1.run();
                  }, asu::getDisplayName))
                  .b(var6.awZ() == asu.CUSTOM, new Zr(LC.b("Custom Enchant Name"), var6.axj(), var6::fN))
                  .b(
                     new Zl(LC.b("Max Level"), (var1x, var2x) -> var6.axg().setValue((int)var2x), var6.axg().floatValue(), 1.0F, 11.0F, 1.0F),
                     new Zl(LC.b("HyperMax Level"), (var1x, var2x) -> var6.axh().setValue((int)var2x), var6.axh().floatValue(), 1.0F, 11.0F, 1.0F),
                     new Zh(LC.b("Custom Default Color"), var6.axd()),
                     new Zj(LC.b("Default Color"), var6.axa()),
                     new Zh(LC.b("Custom Max Color"), var6.axe()),
                     new Zj(LC.b("Max Color"), var6.axb()),
                     new Zh(LC.b("Custom HyperMax Color"), var6.axf()),
                     new Zj(LC.b("HyperMax Color"), var6.axc()),
                     new Zh(LC.b("Make HyperMax Bold"), var6.axi())
                  )
                  .c(LC.b("Delete Override"), () -> {
                     this.overrides.remove(var6);
                     var1.run();
                  })
            );
            var4++;
         }
      }

      return var3;
   }

   private void awW() {
      this.overrides.add(new afl(asu.EFFICIENCY));
   }

   public List<afk> awX() {
      return this.baZ;
   }

   @aiK(
      aDT = 100
   )
   private void awY() {
      ais var1 = aiP.getSkyblockAddons();
      ArrayList var2 = new ArrayList();
      HashSet var3 = new HashSet();
      HashSet var4 = new HashSet();

      for (afl var6 : this.overrides) {
         if (!var6.getEnabled().isFalse()) {
            if (var6.awZ() == asu.CUSTOM) {
               if (var4.contains(var6.axj())) {
                  continue;
               }

               var4.add(var6.axj());
            } else {
               if (var3.contains(var6.awZ())) {
                  continue;
               }

               var3.add(var6.awZ());
            }

            var2.add(
               new afk(
                  var6.awZ(),
                  var6.axj(),
                  var6.axd().isTrue() ? var6.axa() : var1.globalColor,
                  var6.axe().isTrue() ? var6.axb() : var1.globalMaxColor,
                  var6.axf().isTrue() ? var6.axc() : var1.globalHyperMaxColor,
                  var6.axg().intValue(),
                  var6.axh().intValue(),
                  var6.axi().isTrue()
               )
            );
         }
      }

      for (asu var8 : asu.values()) {
         if (var8 != asu.CUSTOM && !var3.contains(var8) && (!this.affectUltimateEnchants.isFalse() || !var8.isUltimate())) {
            var2.add(
               new afk(
                  var8,
                  "",
                  var1.globalColor,
                  var1.globalMaxColor,
                  var1.globalHyperMaxColor,
                  var8.getMaxLevel(),
                  var8.getHypermaxLevel(),
                  this.makeHypermaxBold.isTrue()
               )
            );
         }
      }

      this.baZ = var2;
   }
}
