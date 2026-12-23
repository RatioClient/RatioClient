package net.badlion.a;
import mc.*;

import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.Nullable;

public class yK extends net.badlion.a.yv {
   public static final net.badlion.clientcommon.util.cf TE = new net.badlion.clientcommon.util.cf(5L, TimeUnit.SECONDS);

   public yK() {
      short var1 = 400;
      short var2 = 200;
      Ab var3 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
               .s(400.0F, 200.0F))
            .nx())
         .d(
            new zu[]{
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                  .s(400.0F, 0.0F)
                  .v(8.0F, 8.0F)
                  .Y(0.0F)
                  .Q(4.0F)
                  .d(new zu[]{(zu)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-dark-style")).f(() -> this.close(false))).oc()).nx()}),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                  .s(400.0F, 0.0F)
                  .Q(10.0F)
                  .y(
                     (zu<?>)((Ah)((Ah)new Ah(
                                 LC.b(
                                    "Do you want to protect your room with a pin?{0}Setting a security pin for your room is{0}strongly recommended for enhanced{0}security & privacy.",
                                    "\n"
                                 )
                              )
                              .bT("voice-text-content-style"))
                           .N(true))
                        .a(Ah.a.HALF, Ah.a.ZERO)
                  ),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                  .s(400.0F, 0.0F)
                  .Z(21.0F)
                  .X(21.0F)
                  .d(
                     new zu[]{
                        (zu)((AO)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("No Thanks")).bT("voice-rounded-element-style")).f(() -> this.bO(null))).p(149.0F, 33.0F))
                                    .b(yx.Tm))
                                 .a(yx.Tl))
                              .P(12.0F))
                           .nx(),
                        (zu)((AO)((AO)((AO)((AO)((AO)new AO(LC.b("Set Pin")).bT("voice-rounded-element-style")).f(() -> {
                           this.close(false);
                           db.getInstance().fI().a(new yJ(LC.b("OK"), this::bO), true);
                        })).p(149.0F, 33.0F)).b(yx.Tm)).a(yx.Tl)).nx()
                     }
                  )
            }
         );
      this.p(var3);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void bO(@Nullable String var1) {
      if (!TE.aGZ()) {
         net.badlion.a.aza.bnA().a(aHH.a.WARNING, LC.b("Please wait a bit before doing this again!"));
      } else {
         if (var1 != null) {
            var1 = var1.trim();
            if (var1.isEmpty()) {
               var1 = null;
            }
         }

         this.close();
         net.badlion.a.aza.bny().lk(var1);
         net.badlion.a.aza.bnA().a(aHH.a.INFO, LC.b("Creating room, please wait..."));
      }
   }
}
