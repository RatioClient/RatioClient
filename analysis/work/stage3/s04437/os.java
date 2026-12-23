package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class os extends yM {
   private final CY HS;

   public os() {
      this.aM(true);
      zt var1 = new zt().bT("quickplay-anchor").d(new zu[]{new Ac(LC.b("Quickplay")), this.HS = new CY().bT("quickplay-games").c(new ot(this)).o(this.tr())});
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private Collection<Da> tr() {
      ArrayList var1 = new ArrayList();

      for (afK var3 : db.getInstance().getActiveModProfile().getQuickPlay().axM()) {
         or var4 = new or(var3).f(new ou(this, var3));
         var1.add(new Da(var4));
      }

      Da var5 = new Da(new or().f(new ov(this))).bT(false).bW(true);
      var1.add(var5);
      return var1;
   }
}
