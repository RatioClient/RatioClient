package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map.Entry;

public class pe extends ph {
   public pe(oZ var1) {
      super(var1);
   }

   @Override
   public List<zu<?>> a(aIR var1) {
      ArrayList var2 = new ArrayList();
      var2.add(((Ab)new Ab().bT("sba-stats-menu-overall-stats-container")).l(this.h(var1)));
      return var2;
   }

   private List<? extends zu<?>> h(aIR var1) {
      return Arrays.asList(this.i(var1), this.k(var1), this.j(var1), this.l(var1), this.m(var1), this.n(var1), this.o(var1), this.p(var1));
   }

   private zu<?> i(aIR var1) {
      return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box"))
         .d(
            new zu[]{
               new Ah(WY.AQUA + LC.b("Banking")).bT("sba-profile-viewer-title"),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.GOLD + LC.b("Bank Balance")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var1.overallStats.bankBalance)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.GOLD + LC.b("Purse")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var1.overallStats.coinPurse)).bT("sba-stats-menu-text-right")
                     }
                  )
            }
         );
   }

   private zu<?> j(aIR var1) {
      zu var2 = ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah(WY.AQUA + LC.b("Top Kills")).bT("sba-profile-viewer-title")});

      for (Entry var4 : var1.overallStats.topKills.entrySet()) {
         var2.d(
            new zt()
               .bT("sba-profile-viewer-text-wrapper-small")
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + (String)var4.getKey()).bT("sba-stats-menu-text"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(((Double)var4.getValue()).longValue())).bT("sba-stats-menu-text-right")
                  }
               )
         );
      }

      return var2;
   }

   private zu<?> k(aIR var1) {
      return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box"))
         .d(
            new zu[]{
               new Ah(WY.AQUA + LC.b("Auctions")).bT("sba-profile-viewer-title"),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Auction Bids")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.auctionBids)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Highest Bid")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var1.overallStats.highestBid)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Auctions Won")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.auctionsWon)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Auctions Made")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.auctionsCreated)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Gold Spent")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var1.overallStats.goldSpent)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Gold Earned")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var1.overallStats.goldEarned)).bT("sba-stats-menu-text-right")
                     }
                  )
            }
         );
   }

   private zu<?> l(aIR var1) {
      zu var2 = ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah(WY.AQUA + LC.b("Top Deaths")).bT("sba-profile-viewer-title")});

      for (Entry var4 : var1.overallStats.topDeaths.entrySet()) {
         var2.d(
            new zt()
               .bT("sba-profile-viewer-text-wrapper-small")
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + (String)var4.getKey()).bT("sba-stats-menu-text"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(((Double)var4.getValue()).longValue())).bT("sba-stats-menu-text-right")
                  }
               )
         );
      }

      return var2;
   }

   private zu<?> m(aIR var1) {
      zu var2 = ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box")).d(new zu[]{new Ah(WY.AQUA + LC.b("Top Crops")).bT("sba-profile-viewer-title")});

      for (Entry var4 : var1.overallStats.topCrops.entrySet()) {
         var2.d(
            new zt()
               .bT("sba-profile-viewer-text-wrapper-small")
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + (String)var4.getKey()).bT("sba-stats-menu-text"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(((Integer)var4.getValue()).longValue())).bT("sba-stats-menu-text-right")
                  }
               )
         );
      }

      return var2;
   }

   private zu<?> n(aIR var1) {
      return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box"))
         .d(
            new zu[]{
               new Ah(WY.AQUA + LC.b("Mining")).bT("sba-profile-viewer-title"),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Ores Mined")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.oresMined)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Sea Creatures")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.seaCreaturesKilled)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Items Fished")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.itemsFished)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Treasures")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.treasureFished)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Large Treasures")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.largeTreasures)).bT("sba-stats-menu-text-right")
                     }
                  )
            }
         );
   }

   private zu<?> o(aIR var1) {
      return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box"))
         .d(
            new zu[]{
               new Ah(WY.AQUA + LC.b("Jacob")).bT("sba-profile-viewer-title"),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Jacob's Contests")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.jacobContests)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Unique Golds")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.uniqueGoldMedals)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Current Gold")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.currentGold)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Current Silver")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.currentSilver)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Current Bronze")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.currentBronze)).bT("sba-stats-menu-text-right")
                     }
                  )
            }
         );
   }

   private zu<?> p(aIR var1) {
      return ((Ab)new Ab().bT("sba-stats-menu-overall-stats-box"))
         .d(
            new zu[]{
               new Ah(WY.AQUA + LC.b("Other")).bT("sba-profile-viewer-title"),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("Fairy Souls")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.aJ(var1.overallStats.fairySouls)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("AVG Skill Level")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var1.overallStats.averageSkillLevel)).bT("sba-stats-menu-text-right")
                     }
                  ),
               new zt()
                  .bT("sba-profile-viewer-text-wrapper-small")
                  .d(
                     new zu[]{
                        new Ah(WY.YELLOW + LC.b("AVG Slayer Level")).bT("sba-stats-menu-text"),
                        new Ah(net.badlion.clientcommon.util.bv.ax(var1.overallStats.averageSlayerLevel)).bT("sba-stats-menu-text-right")
                     }
                  )
            }
         );
   }
}
