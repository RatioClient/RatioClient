package net.badlion.a;
import mc.*;

public class yH extends net.badlion.a.yv {
   public yH(String var1) {
      short var2 = 355;
      short var3 = 157;
      Ab var4 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN)))
               .s(355.0F, 157.0F))
            .nx())
         .d(
            new zu[]{
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                  .K(1.0F)
                  .N(38.0F)
                  .v(8.0F, 8.0F)
                  .Bb()
                  .y(((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                  .K(1.0F)
                  .r(0.0F, 157.0F)
                  .Bb()
                  .y((zu<?>)((Ah)((Ah)((Ah)((Ah)new Ah(var1).bT("voice-text-content-style")).N(true)).a(Ah.a.HALF, Ah.a.ZERO)).R(66.0F)).P(66.0F)),
               new zt().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END)).K(1.0F).N(38.0F)
            }
         );
      this.p(var4);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
