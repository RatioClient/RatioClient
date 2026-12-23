package net.badlion.a;
import mc.*;

public class pX extends yM {
   public pX(String var1) {
      Ab var2 = (Ab)((Ab)new Ab().bT("poll-thank-you"))
         .d(
            new zu[]{
               new zt().bT("poll-thank-you-texture-anchor").d(new zu[]{new Ae(gP.wn).bT("poll-thank-you-texture")}),
               new Ah(var1).bT("poll-thank-you-title"),
               new Ah(LC.b("We will use this to improve the experience on the client.")).bT("poll-thank-you-description"),
               ((AO)((AO)new AO(LC.b("Close")).p(100.0F, 30.0F)).nX()).f(this::close)
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
