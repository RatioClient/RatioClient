package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class yG extends net.badlion.a.yv {
   private static final Logger LOGGER = LogManager.getLogger(yG.class);
   private net.badlion.a.azl TC = null;

   public yG(net.badlion.a.azb var1) {
      if (!var1.bnE().isPresent()) {
         LOGGER.warn("No peer data for user {}", var1.bnD());
      } else {
         short var2 = 355;
         short var3 = 355;
         Ab var4 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
                  .s(355.0F, 355.0F))
               .nx())
            .d(
               new zu[]{
                  new zt()
                     .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
                     .s(355.0F, 0.0F)
                     .Q(12.0F)
                     .d(
                        new zu[]{
                           new zt()
                              .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                              .s(355.0F, 0.0F)
                              .v(8.0F, 8.0F)
                              .y((zu<?>)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()),
                           new zt()
                              .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                              .s(355.0F, 0.0F)
                              .y(
                                 (zu<?>)((Ah)((Ah)new Ah(LC.b("Ban {0} from your room", var1.bnE().get().getUsername())).bT("voice-text-content-style"))
                                       .R(16.0F))
                                    .P(16.0F)
                              )
                        }
                     ),
                  new zt()
                     .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
                     .s(355.0F, 0.0F)
                     .Z(21.0F)
                     .X(21.0F)
                     .Q(16.0F)
                     .y((zu<?>)((Ah)((Ah)new Ah(LC.b("Choose a reason:")).a(new Jm(yx.Tp, MT.ROBOTO_REGULAR, 12))).Q(8.0F)).oA())
                     .l(this.zn()),
                  new zt()
                     .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                     .s(355.0F, 0.0F)
                     .Z(21.0F)
                     .X(21.0F)
                     .d(new zu[]{(zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Submit")).bT("voice-rounded-element-style")).f(() -> {
                        if (this.TC == null) {
                           net.badlion.a.aza.bnA().a(aHH.a.ERROR, LC.b("Please select a ban reason"));
                        } else {
                           net.badlion.a.aza.bny().a(var1, this.TC);
                           this.close();
                           db.getInstance().fI().a(new yH(LC.b("{0} has been banned{1}from your room", var1.bnE().get().getUsername(), "\n")), true);
                        }
                     })).p(149.0F, 33.0F)).b(yx.Tm)).a(yx.Tl)).nx()})
               }
            );
         this.p(var4);
         this.init();
         super.I(db.minecraft.UH(), db.minecraft.UI());
      }
   }

   private List<zt> zn() {
      ArrayList var1 = new ArrayList();
      ArrayList var2 = new ArrayList();

      for (net.badlion.a.azl var6 : net.badlion.a.azl.values()) {
         Au var7 = new Au();
         var7.p(22.0F, 22.0F).a(yx.Tr).P(8.0F).f(var4 -> {
            this.TC = var4.isTrue() ? var6 : null;

            for (Au var6x : var2) {
               if (var7 != var6x) {
                  var6x.L(new MutableBoolean(false));
               }
            }
         });
         var2.add(var7);
         var1.add(
            new zt()
               .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
               .s(0.0F, 0.0F)
               .O(8.0F)
               .Q(8.0F)
               .d(new zu[]{var7, new Ah(var6.getLocalizedName()).bT("voice-text-content-style")})
         );
      }

      return var1;
   }
}
