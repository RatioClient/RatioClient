package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map.Entry;

public class on extends yM {
   public on(afK var1) {
      this.g(os.class);
      this.aM(true);
      zt var2 = new zt()
         .bT("quickplay-anchor")
         .d(
            new zu[]{
               new Ac(LC.b("Quickplay")).BV(),
               new zt()
                  .bT("quickplay-game-title")
                  .d(new zu[]{new Ae(var1.axZ()).bT("quickplay-game-title-icon"), new Ah(var1.getName()).bT("quickplay-game-title-text")}),
               new zt().bT("quickplay-game-buttons").l(this.a(var1))
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private Collection<zu<?>> a(afK var1) {
      ArrayList var2 = new ArrayList();

      for (Entry var4 : var1.axY().entrySet()) {
         gm var5 = ((afL)var4.getValue()).aye();
         Ay var6 = (Ay)new AC("quickplay-game-buttons-reset", gP.vL).bj(!var5.mn());
         var6.f(new oo(this, var5, var6));
         var2.add(
            new zt()
               .bT("quickplay-game-buttons-anchor")
               .d(
                  new zu[]{
                     ((AO)new AO((String)var4.getKey()).bT("quickplay-game-buttons-btn")).f(new op(this, var4)),
                     new Fe(var5, LC.b("QuickPlay")).bT("quickplay-game-buttons-keybind").C(new oq(this, var6)),
                     var6
                  }
               )
         );
      }

      return var2;
   }
}
