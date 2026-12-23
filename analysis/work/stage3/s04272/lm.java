package net.badlion.a;
import mc.*;

import java.util.List;

public class lm extends qH {
   public lm(kW var1) {
      super(false);
      List var2 = db.minecraft.VM().Wn();
      zt var3;
      zu var4 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(new zu[]{new Ah(LC.b("Select Data Pack")).bT("popup-menu-header-title"), new AB("popup-menu").f(new ln(this, var1))}),
               var3 = new zt().bT("popup-menu-anchor data-pack-menu-select-popup"),
               ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Close")).bT("popup-menu-btn")).f(new lo(this, var1))})
            }
         );

      for (int var5 = 1; var5 < var2.size(); var5++) {
         UE var6 = (UE)var2.get(var5);
         var3.y(new AI("data-pack-menu-select-popup", gP.zd, var6.Wt().ajo()).f(new lp(this, var1, var6)));
      }

      this.p(var4);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
