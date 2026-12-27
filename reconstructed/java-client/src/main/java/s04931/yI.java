package net.badlion.a;
import java.util.List;
import mc.*;


import java.util.regex.Pattern;

public class yI extends net.badlion.a.yv {
   private static final Pattern TD = Pattern.compile("^\\w{3,16}$");

   public yI(net.badlion.clientcommon.util.cx<String> var1) {
      short var2 = 355;
      short var3 = 157;
      net.badlion.clientcommon.util.cx var4 = var2x -> {
         var2x = ((String)var2x).trim();
         if (!((List)var2x).isEmpty() && TD.matcher((CharSequence)(var2x)).matches()) {
            var1.update((String)(var2x));
            this.close();
         } else {
            net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Invalid username {0}", var2x));
         }
      };
      EI var5 = (EI)((EI)new EI((net.badlion.clientcommon.util.cx<String>)null, var4).p(165.0F, 33.0F)).nx();
      Ab var6 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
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
                  .d(new zu[]{new Ah(LC.b("Enter Username")).bT("voice-text-content-style"), var5}),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                  .s(355.0F, 0.0F)
                  .Z(21.0F)
                  .X(21.0F)
                  .d(
                     new zu[]{
                        (zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Invite")).bT("voice-rounded-element-style")).f(() -> var4.update(var5.Eg().DU())))
                                    .p(149.0F, 33.0F))
                                 .b(yx.Tm))
                              .a(yx.Tl))
                           .nx()
                     }
                  )
            }
         );
      this.p(var6);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
