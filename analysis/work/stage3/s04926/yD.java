package net.badlion.a;
import mc.*;

import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;

public class yD extends yu {
   private String KH;

   public yD(yM var1, String var2, Set<net.badlion.a.azh> var3) {
      this.b(var1);
      this.KH = var2;
      short var4 = 658;
      short var5 = 555;
      byte var6 = 45;
      short var7 = 510;
      EN var8 = (EN)((EN)((EN)((EN)new EN(LC.b("Search..."), var2x -> {
         this.KH = var2x;
         this.b(var3);
      }, true).bT("voice-rounded-element-dark-style")).p(270.0F, 33.0F)).P(12.0F)).oc();
      var8.Eg().a(this.KH, true, false).cb(this.KH != null);
      Ab var9 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
               .s(658.0F, 555.0F))
            .nx())
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("voice-header-style")).p(658.0F, 45.0F))
                  .y(
                     new zt()
                        .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
                        .s(658.0F, 45.0F)
                        .W(1.0F)
                        .d(
                           new zu[]{
                              new zt()
                                 .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
                                 .s(0.0F, 45.0F)
                                 .Z(4.0F)
                                 .d(new zu[]{(zu)((Ah)((Ah)new Ah(LC.b("Manage Bans")).bT("voice-text-title-style")).R(12.0F)).O(10.0F)}),
                              new zt()
                                 .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
                                 .s(0.0F, 45.0F)
                                 .d(
                                    new zu[]{
                                       var8,
                                       (zu)((AC)((AC)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-style")).f(() -> this.close(true))).R(4.0F))
                                                .P(8.0F))
                                             .O(8.0F))
                                          .nx()
                                    }
                                 )
                           }
                        )
                  ),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
                  .v(4.0F, 4.0F)
                  .h(658.0F, 510.0F, 658.0F, 510.0F)
                  .l(
                     var3.stream()
                        .filter(var1x -> this.KH.isEmpty() || StringUtils.containsIgnoreCase(var1x.getUsername(), this.KH))
                        .map(this::a)
                        .collect(Collectors.toList())
                  )
                  .a(yx.Tq)
                  .D(0.0F)
                  .B(4.0F)
                  .E(4.0F)
                  .ak(6)
                  .L(true)
                  .K(false)
            }
         );
      this.aM(true);
      this.p(var9);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private zu<?> a(net.badlion.a.azh var1) {
      AtomicReference var3 = new AtomicReference();
      Ay var2;
      var3.set(var2 = yx.a(LC.b("Unban"), 80, () -> {
         net.badlion.a.aza.bny().c(var1);
         ((Ay)var3.get()).bj(true);
      }));
      zt var4 = new zt()
         .a(new Jg(5.0F))
         .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN))
         .h(618.0F, 80.0F, 618.0F, 80.0F)
         .t(5.0F, 10.0F)
         .d(
            new zu[]{
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
                  .s(0.0F, 80.0F)
                  .Z(4.0F)
                  .d(
                     new zu[]{
                        new DZ(var1.getUuid(), aCN.csq).a(new Ji(4.0F)).a(new Jg(2.0F, yx.Tp)).oc().p(54.0F, 54.0F),
                        ((Ah)((Ah)new Ah(var1.getUsername()).oc()).R(13.0F)).bT("voice-text-content-style")
                     }
                  ),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                  .s(0.0F, 80.0F)
                  .d(new zu[]{new zt().N(40.0F).M(90.0F).oc().d(new zu[]{var2})})
            }
         );
      var4.nx();
      return var4;
   }

   public void b(Set<net.badlion.a.azh> var1) {
      db.getInstance().fI().o(yD.class);
      yD var2 = new yD(this.zH(), this.KH, var1);
      db.getInstance().fI().d(var2);
   }
}
