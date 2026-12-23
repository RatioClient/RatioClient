package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class yE extends yu {
   private static final Logger LOGGER = LogManager.getLogger(yE.class);
   private static final net.badlion.clientcommon.util.cf TB = new net.badlion.clientcommon.util.cf(3L, TimeUnit.SECONDS);
   private String KH;

   public yE(yM var1, @NotNull net.badlion.a.azc var2) {
      this(var1, null, var2);
   }

   public yE(yM var1, String var2, @NotNull net.badlion.a.azc var3) {
      this.b(var1);
      this.KH = var2;
      short var4 = 658;
      short var5 = 555;
      byte var6 = 45;
      byte var7 = 68;
      short var8 = 442;
      EN var9 = (EN)((EN)((EN)((EN)new EN(LC.b("Search..."), var2x -> {
         this.KH = var2x;
         this.b(var3);
      }, true).bT("voice-rounded-element-dark-style")).p(270.0F, 33.0F)).P(12.0F)).oc();
      var9.Eg().a(this.KH, true, false).cb(this.KH != null);
      Ab var10 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.SPACE_BETWEEN)))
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
                                 .d(
                                    new zu[]{
                                       (zu)((Ah)((Ah)new Ah(var3.bnH().aLL()).bT("voice-text-title-style")).R(12.0F)).O(10.0F),
                                       (zu)((Ah)((Ah)new Ah(var3.bnI().size() + " " + LC.b("users")).bT("voice-text-content-dim-style")).R(12.0F)).O(10.0F)
                                    }
                                 ),
                              new zt()
                                 .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE))
                                 .s(0.0F, 45.0F)
                                 .d(
                                    new zu[]{
                                       var9,
                                       (zu)((AC)((AC)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-style")).f(() -> this.close(false))).R(4.0F))
                                                .P(8.0F))
                                             .O(8.0F))
                                          .nx()
                                    }
                                 )
                           }
                        )
                  ),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
                  .h(658.0F, 442.0F, 658.0F, 442.0F)
                  .W(15.0F)
                  .Z(110.0F)
                  .l(this.a(var3))
                  .a(yx.Tq)
                  .D(0.0F)
                  .B(4.0F)
                  .E(4.0F)
                  .ak(6)
                  .L(true)
                  .K(false),
               ((Ab)((Ab)((Ab)new Ab().bT("voice-footer-style"))
                        .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN)))
                     .h(658.0F, 68.0F, 658.0F, 68.0F))
                  .d(
                     new zu[]{
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.FORCE, net.badlion.a.zw.d.FORCE))
                           .h(329.0F, 68.0F, 329.0F, 68.0F)
                           .Z(4.0F)
                           .Y(2.0F)
                           .y(yx.a(gP.wm, false, 26, 26, this::zk).y(new II(LC.b("Disconnect"))))
                           .d(yx.f(() -> this.b(var3))),
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                           .h(329.0F, 68.0F, 329.0F, 68.0F)
                           .X(4.0F)
                           .Y(2.0F)
                           .d(
                              new zu[]{
                                 !var3.bnJ()
                                    ? null
                                    : yx.a(gP.wv, true, 24, 24, () -> db.getInstance().fI().a(new yI(net.badlion.a.aza.bny()::lm), true))
                                       .y(new II(LC.b("Invite Player to Room"))),
                                 !var3.bnJ()
                                    ? null
                                    : yx.a(gP.wl, true, 24, 24, () -> db.getInstance().fI().a(new yL(), true)).y(new II(LC.b("Pin Management")))
                              }
                           )
                     }
                  )
            }
         );
      this.aM(true);
      this.p(var10);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void zk() {
      if (TB.aGZ()) {
         net.badlion.a.aza.bny().bol();
      } else {
         net.badlion.a.aza.bnA().a(aHH.a.WARNING, LC.b("Please wait a bit before doing this again!"));
      }
   }

   private List<yz> a(net.badlion.a.azc var1) {
      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList<>(var1.bnI());
      var3.sort(Comparator.comparing(var0 -> var0.bnE().map(net.badlion.a.aze::getUsername).orElse("")));

      for (net.badlion.a.azb var5 : var3) {
         Optional var6 = var5.bnE();
         if (!var6.isPresent()) {
            LOGGER.warn("No peer data for {}", var5.bnD());
         } else {
            if (this.KH != null) {
               String var7 = this.KH.trim().toLowerCase(Locale.ROOT);
               if (!var7.isEmpty() && !((net.badlion.a.aze)var6.get()).getUsername().toLowerCase(Locale.ROOT).contains(var7)) {
                  continue;
               }
            }

            var2.add(new yz(var5, var1.bnJ() && !var5.bnG()));
         }
      }

      return var2;
   }

   public void b(@NotNull net.badlion.a.azc var1) {
      yQ var2 = db.getInstance().fI();
      var2.o(yE.class);
      yE var3 = new yE(this.zH(), this.KH, var1);
      var2.a(var3, true);
   }
}
