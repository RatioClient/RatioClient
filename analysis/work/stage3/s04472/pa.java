package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public class pa extends ph {
   private static final Map<String, String> JK = new pb();

   public pa(oZ var1) {
      super(var1);
   }

   @Override
   public List<zu<?>> a(aIR var1) {
      ArrayList var2 = new ArrayList();
      var2.add(
         ((Ab)new Ab().bT("skyblock-mod-menu-stats-crimsonisle-scroll-container"))
            .d(new zu[]{c(var1).N(120.0F), d(var1).N(210.0F), e(var1).N(170.0F), f(var1).N(170.0F)})
      );
      var2.add(g(var1).bT("skyblock-mod-menu-stats-crimsonisle-trophyfish-container"));
      return var2;
   }

   public static List<? extends zu<?>> b(aIR var0) {
      return Arrays.asList(
         ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column")).d(new zu[]{c(var0), d(var0)}),
         ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-column")).d(new zu[]{e(var0), f(var0)}),
         g(var0)
      );
   }

   public static zu<?> c(aIR var0) {
      String var1;
      if ("mages".equals(var0.crimsonIsleStats.selectedFaction)) {
         var1 = LC.translate("Mages");
      } else if ("barbarians".equals(var0.crimsonIsleStats.selectedFaction)) {
         var1 = LC.translate("Barbarians");
      } else {
         var1 = LC.translate("None");
      }

      return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
         .d(
            new zu[]{
               new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Factions")).bT("sba-profile-viewer-title")}),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(new zu[]{new Ah(WY.YELLOW + LC.b("Selected")).bT("sba-profile-viewer-text"), new Ah(var1).bT("sba-profile-viewer-text-right")}),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Mage Rep")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var0.crimsonIsleStats.magesReputation)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Barb Rep")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var0.crimsonIsleStats.barbarianReputation)).bT("sba-profile-viewer-text-right")
                     }
                  )
            }
         );
   }

   public static zu<?> d(aIR var0) {
      return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
         .d(
            new zu[]{
               new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Dojo")).bT("sba-profile-viewer-title")}),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Force")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(var0.crimsonIsleStats.dojoStats.forcePoints)).bT("sba-profile-viewer-text-right"),
                        new Ah(ax(var0.crimsonIsleStats.dojoStats.forcePoints)).bT("sba-profile-viewer-text-right-dojo")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Stamina")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(var0.crimsonIsleStats.dojoStats.staminaPoints)).bT("sba-profile-viewer-text-right"),
                        new Ah(ax(var0.crimsonIsleStats.dojoStats.staminaPoints)).bT("sba-profile-viewer-text-right-dojo")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Mastery")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(var0.crimsonIsleStats.dojoStats.masteryPoints)).bT("sba-profile-viewer-text-right"),
                        new Ah(ax(var0.crimsonIsleStats.dojoStats.masteryPoints)).bT("sba-profile-viewer-text-right-dojo")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Discipline")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(var0.crimsonIsleStats.dojoStats.disciplinePoints)).bT("sba-profile-viewer-text-right"),
                        new Ah(ax(var0.crimsonIsleStats.dojoStats.disciplinePoints)).bT("sba-profile-viewer-text-right-dojo")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Swiftness")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(var0.crimsonIsleStats.dojoStats.swiftnessPoints)).bT("sba-profile-viewer-text-right"),
                        new Ah(ax(var0.crimsonIsleStats.dojoStats.swiftnessPoints)).bT("sba-profile-viewer-text-right-dojo")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Control")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(var0.crimsonIsleStats.dojoStats.controlPoints)).bT("sba-profile-viewer-text-right"),
                        new Ah(ax(var0.crimsonIsleStats.dojoStats.controlPoints)).bT("sba-profile-viewer-text-right-dojo")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Tenacity")).bT("sba-profile-viewer-text"),
                        new Ah(Integer.toString(var0.crimsonIsleStats.dojoStats.tenacityPoints)).bT("sba-profile-viewer-text-right"),
                        new Ah(ax(var0.crimsonIsleStats.dojoStats.tenacityPoints)).bT("sba-profile-viewer-text-right-dojo")
                     }
                  )
            }
         );
   }

   public static zu<?> e(aIR var0) {
      return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
         .d(
            new zu[]{
               new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Kuudra")).bT("sba-profile-viewer-title")}),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Basic")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.kuudraStats.basicCompletions)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Hot")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.kuudraStats.hotCompletions)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Burning")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.kuudraStats.burningCompletions)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Fiery")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.kuudraStats.fieryCompletions)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Infernal")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.kuudraStats.infernalCompletions)).bT("sba-profile-viewer-text-right")
                     }
                  )
            }
         );
   }

   public static zu<?> f(aIR var0) {
      return ((Ab)new Ab().bT("sba-profile-viewer-overall-stats-container"))
         .d(
            new zu[]{
               new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Boss kills")).bT("sba-profile-viewer-title")}),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Bladesoul")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.bladeSoulKills)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Mage Outlaw")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.mageOutlawKills)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Barb. Duke X")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.barbarianDukeKills)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Magma Boss")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.magmaBossKills)).bT("sba-profile-viewer-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Ashfang")).bT("sba-profile-viewer-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var0.crimsonIsleStats.ashfangKills)).bT("sba-profile-viewer-text-right")
                     }
                  )
            }
         );
   }

   public static zu<?> g(aIR var0) {
      Ab var1 = (Ab)((Ab)new Ab().bT("sba-profile-viewer-container-50"))
         .d(new zu[]{new zt().bT("sba-profile-viewer-title-wrapper").d(new zu[]{new Ah(WY.AQUA + LC.b("Trophy Fish")).bT("sba-profile-viewer-title")})});

      for (Entry var3 : JK.entrySet()) {
         aIR.C var4 = var0.crimsonIsleStats.trophyFish.get(var3.getKey());
         long var5;
         String var7;
         if (var4 == null) {
            var5 = 0L;
            var7 = WY.RED + "None";
         } else {
            var5 = var4.bronzeCount + var4.silverCount + var4.goldCount + var4.diamondCount;
            if (var4.diamondCount > 0) {
               var7 = WY.AQUA + "Diamond";
            } else if (var4.goldCount > 0) {
               var7 = WY.GOLD + "Gold";
            } else if (var4.silverCount > 0) {
               var7 = WY.GRAY + "Silver";
            } else if (var4.bronzeCount > 0) {
               var7 = WY.DARK_GRAY + "Bronze";
            } else {
               var7 = WY.RED + "None";
            }
         }

         var1.y(
            new zt()
               .bT("sba-profile-viewer-text-wrapper-trophy-fish")
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + LC.translate((String)var3.getValue())).bT("sba-profile-viewer-text-left-trophy-fish"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(var5)).bT("sba-profile-viewer-text-middle-trophy-fish"),
                     new zt().bT("sba-profile-viewer-text-wrapper-right-trophy-fish").d(new zu[]{new Ah(var7).bT("sba-profile-viewer-text-right-trophy-fish")})
                  }
               )
         );
      }

      return var1;
   }

   private static String ax(int var0) {
      if (var0 < 200) {
         return WY.RED + "F";
      } else if (var0 < 400) {
         return WY.YELLOW + "D";
      } else if (var0 < 600) {
         return WY.GREEN + "C";
      } else if (var0 < 800) {
         return WY.BLUE + "B";
      } else {
         return var0 < 1000 ? WY.LIGHT_PURPLE + "A" : WY.GOLD + "S";
      }
   }
}
