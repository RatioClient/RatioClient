package net.badlion.a;
import mc.*;

public class yJ extends net.badlion.a.yv {
   public yJ(String var1, net.badlion.clientcommon.util.cx<String> var2) {
      short var3 = 355;
      short var4 = 157;
      net.badlion.clientcommon.util.cx var5 = var2x -> {
         if (var2x != null) {
            var2x = var2x.trim();
            if (var2x.trim().length() < 6) {
               net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Room security pin must be at least 6 characters long!"));
            } else if (var2x.trim().length() > 16) {
               net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Room security pin must be under 16 characters long!"));
            } else {
               var2.update(var2x);
               this.close();
            }
         }
      };
      EL var6 = (EL)((EL)new EL((net.badlion.clientcommon.util.cx<String>)null, var5).p(217.0F, 33.0F)).nx();
      Ab var7 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
               .h(355.0F, 157.0F, 355.0F, 157.0F))
            .nx())
         .d(
            new zu[]{
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                  .s(355.0F, 0.0F)
                  .v(8.0F, 8.0F)
                  .Q(12.0F)
                  .d(new zu[]{(zu)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()}),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
                  .s(355.0F, 0.0F)
                  .Z(21.0F)
                  .X(21.0F)
                  .Q(16.0F)
                  .d(new zu[]{new Ah(LC.b("Enter Pin")).bT("voice-text-content-style"), var6}),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                  .s(355.0F, 0.0F)
                  .Z(21.0F)
                  .X(21.0F)
                  .d(
                     new zu[]{
                        (zu)((AO)((AO)((AO)((AO)((AO)new AO(var1).bT("voice-rounded-element-style")).f(() -> var5.update(var6.Ej().DU()))).p(149.0F, 33.0F))
                                 .b(yx.Tm))
                              .a(yx.Tl))
                           .nx()
                     }
                  )
            }
         );
      this.p(var7);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
