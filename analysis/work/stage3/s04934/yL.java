package net.badlion.a;
import mc.*;

public class yL extends net.badlion.a.yv {
   public yL() {
      short var1 = 355;
      short var2 = 157;
      Ab var3 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
               .h(355.0F, 157.0F, 355.0F, 157.0F))
            .nx())
         .d(
            new zu[]{
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                  .s(355.0F, 0.0F)
                  .v(8.0F, 8.0F)
                  .Q(20.0F)
                  .d(new zu[]{(zu)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()}),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
                  .s(355.0F, 0.0F)
                  .Z(21.0F)
                  .X(21.0F)
                  .d(
                     new zu[]{
                        (zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Change Pin")).bT("voice-rounded-element-style"))
                                       .f(() -> db.getInstance().fI().a(new yJ(LC.b("OK"), var1x -> {
                                          net.badlion.a.aza.bny().ll(var1x);
                                          this.close();
                                       }), true)))
                                    .p(149.0F, 33.0F))
                                 .b(yx.Tm))
                              .a(yx.Tl))
                           .nx(),
                        (zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Remove Pin")).bT("voice-rounded-element-style")).f(() -> {
                           net.badlion.a.aza.bny().ll(null);
                           this.close();
                        })).p(149.0F, 33.0F)).b(yx.Tm)).a(yx.Tl)).nx()
                     }
                  )
            }
         );
      this.p(var3);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
