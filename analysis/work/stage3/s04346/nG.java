package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

public class nG extends qH {
   public static final int WIDTH = 800;
   public static final int HEIGHT = 950;
   private final String Hm;
   private final boolean Hn;

   public nG() {
      this.aM(true);
      this.Hm = ais.bhA.getProfileName();
      this.Hn = asw.isOnSkyblock() && this.Hm != null;
      zu var1 = ((Ab)new Ab().bT("sba-challenge-popup"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("sba-challenge-popup-header"))
                  .d(new zu[]{new Ah(LC.b("Skyblock Challenges")).bT("sba-challenge-popup-header-title"), new AB("sba-challenge-popup-header").f(new nH(this))}),
               new zt().bT("sba-challenge-popup-anchor").l(this.sT())
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private Collection<zu<?>> sT() {
      ArrayList var1 = new ArrayList();
      if (!this.Hn) {
         var1.add(new Ah(WY.BOLD + LC.b("You must be on Skyblock!")).bT("sba-challenge-popup-anchor-nosb"));
         return var1;
      } else {
         ajY.a var2 = ajY.a.HARDCORE;

         for (ajY var6 : ajY.values()) {
            ajY.a var7 = var6.getCategory();
            StringBuilder var8 = new StringBuilder();

            for (String var12 : var6.getRules()) {
               var8.append(var12).append(var12.equals(var6.getRules()[var6.getRules().length - 1]) ? "" : "\n");
            }

            Ah var14 = (Ah)((Ah)new Ah(var6.getName()).bT("sba-challenge-popup-anchor-challenge-text")).d(new zu[]{new II(var8.toString())});
            Map var15 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().profileEnabledChallenges;
            Set var16 = (Set)var15.get(this.Hm);
            Ar var17 = new Ar(new nI(this, var16, var15, var6), var16 != null && var16.contains(var6)).bT("sba-challenge-popup-anchor-challenge-check");
            zt var13 = new zt().bT("sba-challenge-popup-anchor-challenge").d(new zu[]{var14, var17});
            if (var7 != var2) {
               var13.bT("sba-challenge-popup-anchor-category");
            }

            var1.add(var13);
            var2 = var7;
         }

         return var1;
      }
   }
}
