package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class pg extends ph {
   private final Map<aoU, EJ> JL = new HashMap<>();

   public pg(oZ var1) {
      super(var1);
   }

   @Override
   public void uY() {
      this.JL.clear();
   }

   @Override
   public List<zu<?>> a(aIR var1) {
      ArrayList var2 = new ArrayList();
      var2.addAll(this.a(aoU.REVENANT, LC.b("Revenant"), var1.playerSkills.zombieSlayer, var1.slayerStats.zombieSlayerExperienceTable, true));
      var2.addAll(this.a(aoU.TARANTULA, LC.b("Tarantula"), var1.playerSkills.spiderSlayer, var1.slayerStats.spiderSlayerExperienceTable));
      var2.addAll(this.a(aoU.SVEN, LC.b("Sven"), var1.playerSkills.wolfSlayer, var1.slayerStats.svenSlayerExperienceTable));
      var2.addAll(this.a(aoU.VOIDGLOOM, LC.b("Enderman"), var1.playerSkills.endermanSlayer, var1.slayerStats.svenSlayerExperienceTable));
      var2.addAll(this.a(aoU.INFERNO_DEMONLORD, LC.b("Blaze"), var1.playerSkills.blazeSlayer, var1.slayerStats.svenSlayerExperienceTable));
      return Arrays.asList(
         ((Ab)new Ab().bT("sba-stats-menu-slayer-container"))
            .d(
               new zu[]{
                  this.a(
                     LC.b("Revenant Slayer"),
                     var1.playerSkills.zombieSlayer,
                     var1.slayerStats.zombieKilled1,
                     var1.slayerStats.zombieKilled2,
                     var1.slayerStats.zombieKilled3,
                     var1.slayerStats.zombieKilled4,
                     var1.slayerStats.zombieKilled5
                  ),
                  this.a(
                     LC.b("Tarantula Slayer"),
                     var1.playerSkills.spiderSlayer,
                     var1.slayerStats.spiderKilled1,
                     var1.slayerStats.spiderKilled2,
                     var1.slayerStats.spiderKilled3,
                     var1.slayerStats.spiderKilled4
                  )
               }
            ),
         ((Ab)new Ab().bT("sba-stats-menu-slayer-container"))
            .d(
               new zu[]{
                  this.a(
                     LC.b("Sven Slayer"),
                     var1.playerSkills.wolfSlayer,
                     var1.slayerStats.wolfKilled1,
                     var1.slayerStats.wolfKilled2,
                     var1.slayerStats.wolfKilled3,
                     var1.slayerStats.wolfKilled4
                  ),
                  this.a(
                     LC.b("Enderman Slayer"),
                     var1.playerSkills.endermanSlayer,
                     var1.slayerStats.endermanKilled1,
                     var1.slayerStats.endermanKilled2,
                     var1.slayerStats.endermanKilled3,
                     var1.slayerStats.endermanKilled4
                  ),
                  this.a(
                     LC.b("Blaze Slayer"),
                     var1.playerSkills.blazeSlayer,
                     var1.slayerStats.blazeKilled1,
                     var1.slayerStats.blazeKilled2,
                     var1.slayerStats.blazeKilled3,
                     var1.slayerStats.blazeKilled4
                  )
               }
            ),
         ((Ab)new Ab().bT("sba-stats-menu-container-33-wrapper")).l(var2)
      );
   }

   private zu<?> a(String var1, aIR.w var2, int... var3) {
      Ab var4 = (Ab)((Ab)new Ab().bT("sba-stats-menu-slayer-50"))
         .d(
            new zu[]{
               new zt()
                  .bT("sba-profile-viewer-text-wrapper")
                  .d(new zu[]{new Ah(WY.GOLD + var1).bT("sba-stats-menu-text"), new Ah(Integer.toString(var2.level)).bT("sba-stats-menu-text-right")}),
               new zt().bT("sba-profile-viewer-text-wrapper-exp").d(new zu[]{new Ig(var2).bT("sba-profile-viewer-exp-bar")})
            }
         );

      for (int var5 = 0; var5 < var3.length; var5++) {
         var4.y(
            new zt()
               .bT("sba-profile-viewer-text-wrapper" + (var5 >= 4 ? "-small" : ""))
               .d(
                  new zu[]{
                     new Ah(WY.YELLOW + LC.b("Tier {0}", var5 + 1)).bT("sba-stats-menu-text"),
                     new Ah(net.badlion.clientcommon.util.bv.aJ(var3[var5])).bT("sba-stats-menu-text-right")
                  }
               )
         );
      }

      return var4;
   }

   private List<zu<?>> a(aoU var1, String var2, aIR.w var3, List<Integer> var4) {
      return this.a(var1, var2, var3, var4, false);
   }

   private List<zu<?>> a(aoU var1, String var2, aIR.w var3, List<Integer> var4, boolean var5) {
      double var9 = Math.max(0.0, var3.requiredExperience - var3.currentExperience);
      Ah var6;
      Ah var7;
      II var8;
      zt var11 = new zt()
         .bT("sba-profile-viewer-text-wrapper")
         .d(
            new zu[]{
               var6 = (Ah)new Ah(WY.YELLOW + LC.b("For {0} {1}", var2, var3.level + 1, 9)).bT("sba-stats-menu-text"),
               var7 = (Ah)new Ah(net.badlion.clientcommon.util.bv.ax(var9)).bT("sba-stats-menu-text-right"),
               var8 = new II("", "sba-profile-viewer")
            }
         );
      EJ var12 = this.JL.get(var1);
      if (var12 == null) {
         this.JL.put(var1, var12 = new EJ(null, "sba-player-viewer-calculator", var9x -> {
            var6.ca(WY.YELLOW + LC.b("For {0} {1}", var2, var9x));
            int var10 = var3.level;
            if (var9x >= 0 && !var4.isEmpty() && var4.size() > var10) {
               if (var9x >= var4.size()) {
                  var9x = var4.size() - 1;
                  this.JL.get(var1).cl(Integer.toString(var9x));
               }

               int var11x = (Integer)var4.get(var9x);
               int var12x = (Integer)var4.get(var10);
               double var13x = Math.max(0.0, var11x - var12x - var3.currentExperience);
               var7.ca(net.badlion.clientcommon.util.bv.ax(var13x));
               oG.a(var8, var13x, var5);
               this.JM.uS();
            }
         }).cl(Integer.toString(Math.min(var3.level + 1, 9))).g(var3.level).h(9).bT("sba-profile-viewer-calculator-input-extra-space"));
      }

      zt var13 = new zt().bT("sba-profile-viewer-text-wrapper-big").d(new zu[]{var12});
      oG.a(var8, var9, var5);
      return Arrays.asList(var11, var13);
   }
}
