package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.NotNull;

public class yC extends yu {
   public static final net.badlion.clientcommon.util.cf TA = new net.badlion.clientcommon.util.cf(2L, TimeUnit.SECONDS);
   private String KH;

   public yC(yM var1, @NotNull Set<azC> var2) {
      this(var1, "", var2);
   }

   public yC(yM var1, String var2, @NotNull Set<azC> var3) {
      this.b(var1);
      this.KH = var2;
      short var4 = 658;
      short var5 = 555;
      byte var6 = 45;
      byte var7 = 68;
      short var8 = 637;
      byte var9 = 49;
      short var10 = 442;
      Optional var11 = var3.stream().filter(azC::bnJ).findFirst();
      EN var12 = (EN)((EN)new EN(LC.b("Search..."), var2x -> {
         this.KH = var2x;
         this.b(var3);
      }, true).p(637.0F, 33.0F)).bT("voice-rounded-element-style");
      var12.Eg().a(this.KH, true, false).cb(this.KH != null);
      Ab var13 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
               .s(658.0F, 555.0F))
            .nx())
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("voice-header-style")).p(658.0F, 45.0F))
                  .y(
                     new zt()
                        .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
                        .s(658.0F, 45.0F)
                        .W(1.0F)
                        .d(
                           new zu[]{
                              new zt()
                                 .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
                                 .s(329.0F, 45.0F)
                                 .Z(4.0F)
                                 .y((zu<?>)((Ah)((Ah)new Ah(LC.b("Voice Lobby")).bT("voice-text-title-style")).R(12.0F)).O(10.0F)),
                              new zt()
                                 .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                                 .s(329.0F, 45.0F)
                                 .y((zu<?>)((AC)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-style")).f(this::close)).P(8.0F)).O(8.0F)).nx())
                           }
                        )
                  ),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.SCROLL))
                  .h(658.0F, 442.0F, 658.0F, 442.0F)
                  .W(10.0F)
                  .Z(11.0F)
                  .d(
                     new zu[]{
                        (zu)(!var3.isEmpty()
                           ? var12
                           : (zu)((Ah)((Ah)new Ah(LC.b("No rooms available")).bT("voice-text-content-dim-style")).a(Ks.a.CENTER)).od())
                     }
                  )
                  .l(this.a(637, 49, var3))
                  .a(yx.Tq)
                  .D(0.0F)
                  .B(4.0F)
                  .E(4.0F)
                  .ak(6)
                  .L(true)
                  .K(false),
               ((Ab)((Ab)((Ab)new Ab().bT("voice-footer-style"))
                        .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN)))
                     .s(658.0F, 68.0F))
                  .d(
                     new zu[]{
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.FORCE, net.badlion.a.zw.d.FORCE))
                           .h(329.0F, 68.0F, 329.0F, 68.0F)
                           .Z(4.0F)
                           .Y(2.0F)
                           .d(yx.f(() -> this.b(var3))),
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                           .s(329.0F, 68.0F)
                           .X(4.0F)
                           .Y(2.0F)
                           .d(
                              new zu[]{
                                 (zu)((AO)((AO)((AO)((AO)((AO)((AO)((AO)new AO(var11.isPresent() ? LC.b("Join Own Room") : LC.b("Create Room"))
                                                         .bT("voice-rounded-element-style"))
                                                      .f(() -> this.a(var11)))
                                                   .p(149.0F, 33.0F))
                                                .P(12.0F))
                                             .oc())
                                          .b(yx.Tm))
                                       .a(yx.Tl))
                                    .nx()
                              }
                           )
                     }
                  )
            }
         );
      this.aM(true);
      this.p(var13);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void a(Optional<azC> var1) {
      if (TA.aGZ()) {
         if (!var1.isPresent()) {
            db.getInstance().fI().a(new yK(), true);
            return;
         }

         new yw((azC)var1.get()).zg();
         this.close(false);
      } else {
         net.badlion.a.aza.bnA().a(aHH.a.WARNING, LC.b("Please wait a bit before doing this again!"));
      }
   }

   private List<zu<?>> a(int var1, int var2, Set<azC> var3) {
      ArrayList var4 = new ArrayList();

      for (azC var6 : var3) {
         if (this.KH != null) {
            String var7 = this.KH.trim().toLowerCase(Locale.ROOT);
            if (!var7.isEmpty() && !var6.aLL().toLowerCase(Locale.ROOT).contains(var7)) {
               continue;
            }
         }

         var4.add(new yy(var1, var2, var6));
      }

      return var4;
   }

   public void b(@NotNull Set<azC> var1) {
      yQ var2 = db.getInstance().fI();
      var2.o(yC.class);
      yC var3 = new yC(this.zH(), this.KH, var1);
      var2.a(var3, true);
   }
}
