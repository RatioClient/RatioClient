package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.ajX;
import net.badlion.a.anO;
import net.badlion.a.asF;
import net.badlion.a.asf;
import net.badlion.a.ash;
import net.badlion.a.asw;
import net.badlion.a.asy;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class N extends ait {
   private static final aCN bIq = new aCN(-1);
   private final transient MutableInt[] bHL = new MutableInt[25];
   private final transient auh bFM = new auh(this);
   @aBP
   public final MutableBoolean showFishingUtilities = new MutableBoolean(false);
   private transient int bGG;
   private transient int bGH;

   public N() {
      super("Fishing Utilities", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.d(net.badlion.a.l.TOP_LEFT, 0.5F, 0.5F, 1.0F));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void reset() {
      this.showFishingUtilities.setValue(false);
      super.reset();
      this.graphicModeSettings.jh().setEnabled(false);
      this.graphicModeSettings.jg().setEnabled(false);
   }

   @Override
   public boolean isEnabled() {
      boolean var1 = db.getInstance().fD().isOpen();
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled()
         && this.showFishingUtilities.isTrue()
         && asw.isOnSkyblock()
         && (var1 || ais.bhK.aOe());
   }

   @Override
   public void setDisabled() {
      this.showFishingUtilities.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Fishing Utilities");
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         if (ais.bhA.getProfileName() != null) {
            if (this.graphicModeSettings.jp().isFalse()) {
               this.graphicModeSettings.jp().setValue(true);
            }

            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c var2 = ais.bhK;
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.a var3 = var2.aOh();
            boolean var4 = db.getInstance().fD().isOpen();
            if (var4 || var3 != null) {
               this.bn(this.bGG, this.bGH);
               int var5 = 0;
               double var6 = 0.0;
               double var8 = 0.0;
               List var10 = this.a(var3);
               byte var11 = 3;

               for (Pair var13 : var10) {
                  String var14 = (String)var13.getA();
                  double var15 = this.a(this.bHL[var5++], 3.0F, var11, var14, bIq);
                  if (var15 > var6) {
                     var6 = var15;
                  }

                  var11 += 10;
               }

               var11 = 3;

               for (Pair var20 : var10) {
                  String var22 = (String)var20.getB();
                  if (!var22.isEmpty()) {
                     double var23 = this.a(this.bHL[var5++], (float)(3.0 + var6), var11, var22, bIq);
                     if (var23 > var8) {
                        var8 = var23;
                     }
                  }

                  var11 += 10;
               }

               int var19 = (int)(var6 + 6.0 + var8) * 2;
               int var21 = var11 * 2 + 10;
               if (this.graphicModeSettings.jg().isEnabled()) {
                  this.bFM.c(0.0F, 0.0F, var19, var21, this.graphicModeSettings.jg());
               }

               this.aDZ();
               this.bGG = var19;
               this.bGH = var21;
            }
         }
      }
   }

   public List<Pair<String, String>> a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.c.a var1) {
      ArrayList var2 = new ArrayList();
      boolean var3 = !ais.bhK.aOi() && ais.bhK.aOj() + 240000L < System.currentTimeMillis();
      var2.add(Pair.of(WY.LIGHT_PURPLE + WY.BOLD.toString() + LC.b("Fishing Utilities"), ""));
      var2.add(
         Pair.of(
            WY.AQUA + LC.b("Fishing Time") + ": ",
            (var3 ? WY.RED : WY.AQUA) + (var1 == null ? "Preview" : asf.formatTime(System.currentTimeMillis() - var1.aOo()))
         )
      );
      var2.add(Pair.of(WY.YELLOW + LC.b("Sea Creatures") + ": ", WY.YELLOW + String.valueOf(var1 == null ? "Preview" : var1.aOn())));
      var2.add(
         Pair.of(WY.LIGHT_PURPLE + LC.b("Milestones") + ": ", WY.LIGHT_PURPLE + String.valueOf(var1 == null ? "Preview" : ais.bhq.aFe().seaCreaturesKilled))
      );
      var2.add(Pair.of(WY.GREEN + LC.b("Session XP") + ": ", WY.GREEN + (var1 == null ? "Preview" : net.badlion.clientcommon.util.cm.O(var1.aOp()))));
      var2.add(
         Pair.of(WY.DARK_GREEN + LC.b("Last Session XP") + ": ", WY.DARK_GREEN + (var1 == null ? "Preview" : net.badlion.clientcommon.util.cm.O(ais.bhK.aOk())))
      );
      anO var4 = ais.bhJ.aQf().orElse(null);
      String var5 = var4 == null ? "§cNone" : (!ais.bhK.a(var4) ? "§cNo fishing pet" : "§8[§7Lv." + var4.aQz() + "§8] " + var4.fH(false));
      var2.add(Pair.of(WY.GOLD + LC.b("Pet") + ": ", var1 == null ? "§6Preview" : var5));
      if (var1 == null || var4 != null && var4.aQB().gS("DOLPHIN")) {
         var2.add(Pair.of(WY.BLUE + LC.b("Dolphin Boost") + ": ", WY.BLUE + (var1 == null ? "Preview" : this.d(var4))));
      }

      ash.a var6 = ais.bhf.g(ajX.FISHING);
      String var7;
      if (var6.getLevel() == var6.bau().getMaxLevelCap()) {
         var7 = WY.RED + "MAX";
      } else {
         var7 = WY.DARK_AQUA + net.badlion.clientcommon.util.cm.O(var6.bay() / var6.baz() * 100.0) + "%";
      }

      var2.add(Pair.of(WY.DARK_AQUA + LC.b("Fishing {0}", var6.getLevel()) + ":", var7));
      if (ais.bhw.aEm() && !db.minecraft.UP().YF().abm().isEmpty()) {
         Vg var8 = db.minecraft.UP().YF().abm();
         Optional var9 = var8.aaO();
         if (var9.isPresent() && ((VN)var9.get()).m("expertise_kills", 3)) {
            int var10 = ((VN)var9.get()).ek("expertise_kills");
            Integer var11 = net.badlion.clientcommon.mods.misc.skyblockaddons.manager.K.boM.higher(var10);
            if (var11 == null) {
               return var2;
            }

            String var12 = var11 == 0
               ? "1"
               : (
                  var11 == 50
                     ? "2"
                     : (
                        var11 == 100
                           ? "3"
                           : (
                              var11 == 250
                                 ? "4"
                                 : (
                                    var11 == 500
                                       ? "5"
                                       : (
                                          var11 == 1000
                                             ? "6"
                                             : (var11 == 2500 ? "7" : (var11 == 5500 ? "8" : (var11 == 10000 ? "9" : (var11 == 15000 ? "10" : "0"))))
                                       )
                                 )
                           )
                     )
               );
            var2.add(Pair.of(WY.LIGHT_PURPLE + LC.b("Expertise {0}", var12) + ": ", WY.LIGHT_PURPLE + "" + var10 + " / " + var11));
         }
      }

      return var2;
   }

   public String d(anO var1) {
      double var2 = var1.aQz()
         * (
            var1.aQy() == asF.COMMON
               ? 0.03
               : (
                  var1.aQy() == asF.UNCOMMON
                     ? 0.04
                     : (var1.aQy() == asF.RARE ? 0.04 : (var1.aQy() == asF.EPIC ? 0.05 : (var1.aQy() == asF.LEGENDARY ? 0.05 : 0.03)))
               )
         );
      double var4 = var1.aQy() == asF.COMMON
         ? 15.0
         : (var1.aQy() == asF.UNCOMMON ? 20.0 : (var1.aQy() == asF.RARE ? 20.0 : (var1.aQy() == asF.EPIC ? 25.0 : (var1.aQy() == asF.LEGENDARY ? 25.0 : 15.0))));
      UP var6 = db.minecraft.UP();
      List var7 = db.minecraft.UP().kA().ang();
      int var8 = 0;

      for (UP var10 : var7) {
         if (!var10.lb() && var10.Wz() && !asy.Z(var10) && var10.c(var6) <= 100.0) {
            var8++;
         }
      }

      double var11 = var2 * var8;
      return var11 > var4 ? net.badlion.clientcommon.util.cm.O(var4) + "%" : net.badlion.clientcommon.util.cm.O(var11) + "%";
   }

   public MutableBoolean aUe() {
      return this.showFishingUtilities;
   }
}
