package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class oA extends yM {
   public oA() {
      this.g(os.class);
      this.aM(true);
      zt var1 = new zt()
         .bT("quickplay-anchor")
         .d(
            new zu[]{
               new Ac(LC.b("Quickplay")).BV(),
               new zt()
                  .bT("quickplay-game-title")
                  .d(new zu[]{new Ae(gP.xr).bT("quickplay-game-title-icon"), new Ah(LC.b("Party Mode")).bT("quickplay-game-title-text")}),
               new zt().bT("quickplay-game-buttons").l(this.tt())
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private Collection<zu<?>> tt() {
      ArrayList var1 = new ArrayList();
      var1.add(((AO)new AO(LC.cW("Configuration")).bT("quickplay-game-party-buttons")).f(new oB(this)));
      var1.add(((AO)new AO(LC.cW("Launch")).bT("quickplay-game-party-buttons")).f(new oC(this)));
      return var1;
   }
}
