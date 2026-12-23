package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;

public class yF extends yu {
   public yF(yM var1) {
      this.b(var1);
      net.badlion.a.aza var2 = net.badlion.a.aza.bnA();
      short var3 = 924;
      short var4 = 792;
      byte var5 = 70;
      short var6 = 722;
      Ab var7 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().bT("voice-main-container")).a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START)))
               .s(924.0F, 792.0F))
            .nx())
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("voice-header-style")).p(924.0F, 70.0F))
                  .y(
                     new zt()
                        .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
                        .s(924.0F, 70.0F)
                        .d(
                           new zu[]{
                              new zt()
                                 .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
                                 .s(462.0F, 70.0F)
                                 .Z(8.0F)
                                 .W(4.0F)
                                 .d(
                                    new zu[]{
                                       (zu)((Ae)((Ae)new Ae(gP.uA).p(32.0F, 43.0F)).bx(true).a(Ae.a.VERTICAL).oc()).R(12.0F),
                                       (zu)((Ah)new Ah("BADLION CLIENT").bT("logo-text")).R(4.0F)
                                    }
                                 ),
                              new zt()
                                 .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_END))
                                 .s(462.0F, 70.0F)
                                 .X(4.0F)
                                 .y(
                                    (zu<?>)((AC)((AC)((AC)((AC)new AC(gP.vq).bT("voice-rounded-element-style")).f(() -> this.close(false))).P(12.0F)).oc())
                                       .nx()
                                 )
                           }
                        )
                  ),
               new zt()
                  .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.HIDDEN, net.badlion.a.zw.d.HIDDEN))
                  .h(924.0F, 722.0F, 924.0F, 722.0F)
                  .d(
                     new zu[]{
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
                           .s(924.0F, 0.0F)
                           .W(31.0F)
                           .Z(27.0F)
                           .d(
                              new zu[]{
                                 (zu)((AC)((AC)((AC)((AC)((AC)new AC(gP.wN).b(null)).a(aCN.csq)).oq()).f(() -> {
                                    if (var1 instanceof nc) {
                                       ((nc)var1).sa();
                                    }

                                    if (var1 != null) {
                                       var1.I(db.minecraft.UH(), db.minecraft.UI());
                                    }

                                    this.close(true);
                                 })).nx()).S(21, 21).O(2.0F),
                                 (zu)((Ah)((Ah)new Ah(LC.b("Voice Mod")).a(new Jm(24, MT.ROBOTO_BOLD))).oA()).R(13.0F),
                                 (zu)((Ah)((Ah)((Ah)((Ah)new Ah(
                                                   LC.b("Communicate via voice with other players around you, in a 3D setting or Voice Chat room.")
                                                )
                                                .a(new Jm(yx.Tp, MT.ROBOTO_REGULAR, 17)))
                                             .a(net.badlion.a.zw.a.BLOCK))
                                          .O(2.0F))
                                       .R(45.0F))
                                    .oA()
                              }
                           ),
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))
                           .h(0.0F, 0.0F, 924.0F, 20.0F)
                           .Z(40.0F)
                           .O(30.0F)
                           .Q(16.0F)
                           .d(new zu[]{(zu)((Ah)new Ah(LC.b("General")).a(new Jm(19, MT.ROBOTO_BOLD))).oA()}),
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))
                           .h(924.0F, 0.0F, 924.0F, 722.0F)
                           .Z(1.0F)
                           .l(this.M(924, 792)),
                        new zt()
                           .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.CENTER))
                           .h(924.0F, 0.0F, 924.0F, 792.0F)
                           .b(Ks.a.BOTTOM)
                           .nY()
                           .Z(40.0F)
                           .X(40.0F)
                           .Q(24.0F)
                           .d(
                              new zu[]{
                                 db.minecraft.UP() == null ? null : yx.a(LC.b("Edit GUI"), 149, () -> db.getInstance().fI().l(lB.qS())).P(28.0F).nx(),
                                 yx.a(LC.b("Manage Bans"), 149, () -> {
                                    db.getInstance().fI().zW();
                                    db.getInstance().fI().a(new yD(this, "", net.badlion.a.aza.bny().bop()), true);
                                 }).P(28.0F).nx(),
                                 yx.a(LC.b("Reset Mod"), 149, () -> db.getInstance().fI().a(new qS(var2, var1xx -> {
                                    if (var1xx) {
                                       this.zl();
                                    }
                                 }), true)).P(28.0F).nx(),
                                 (zu)((AO)((AO)((AO)((AO)((AO)((AO)new AO(var2.isEnabled() ? LC.b("Enabled") : LC.b("Disabled")).f(() -> {
                                    var2.toggle();
                                    this.zl();
                                 })).bT("voice-rounded-element-style")).p(149.0F, 33.0F)).oc()).b(var2.isEnabled() ? yx.Tm : yx.To)).a(
                                    var2.isEnabled() ? yx.Tl : yx.Tn
                                 )).nx()
                              }
                           )
                     }
                  )
            }
         );
      this.aM(true);
      this.p(var7);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private List<zu<?>> M(int var1, int var2) {
      net.badlion.a.aza var3 = net.badlion.a.aza.bnA();
      return Arrays.asList(
         this.N(var1, var2).d(new zu[]{this.bN(LC.b("Proximity Chat")), new Aw(var3.bnw(), var1x -> var3.gT(var1x.booleanValue())).p(52.0F, 26.0F)}),
         this.N(var1, var2).d(new zu[]{this.bN(LC.b("Microphone Mode")), (zu)new IB(var3.bnq(), ayW.values(), var2x -> {
            var3.a(var2x);
            this.zl();
         }).p(210.0F, 33.0F)}).X(25.0F),
         var3.bnq() != ayW.PUSH_TO_TALK ? null : this.N(var1, var2).d(new zu[]{this.bN(LC.b("Push To Talk")), new Fe(var3.bnl(), "").p(149.0F, 33.0F)}),
         var3.bnq() != ayW.VOICE_ACTIVITY
            ? null
            : this.N(var1, var2)
               .d(
                  new zu[]{
                     new YS()
                        .a(new Zl(LC.b("Voice Activity Threshold"), (var1x, var2x) -> var3.dG(var2x), var3.bnr(), 0.0F, 1.0F, 0.05F), var3, (float)(var1 - 48))
                        .P(0.0F)
                        .R(0.0F)
                        .O(0.0F)
                        .Q(0.0F)
                        .nx()
                  }
               )
               .Z(32.0F),
         this.N(var1, var2).d(new zu[]{this.bN(LC.b("Toggle Mute")), new Fe(var3.bnn(), "").p(149.0F, 33.0F)}),
         this.N(var1, var2).d(new zu[]{this.bN(LC.b("Toggle Deafen")), new Fe(var3.bnm(), "").p(149.0F, 33.0F)}),
         this.N(var1, var2).d(new zu[]{this.bN(LC.b("Open Voice Mod")), new Fe(var3.bno(), "").p(149.0F, 33.0F)}),
         this.N(var1, var2).d(new zu[]{this.bN(LC.b("Open my Room")), new Fe(var3.bnp(), "").p(149.0F, 33.0F)}),
         this.N(var1, var2).d(new zu[]{yx.a(LC.b("Open Voice Menu"), 210, () -> {
            net.badlion.a.aza.bnA().bng();
            this.close(false);
         })}),
         this.N(var1, var2).d(new zu[]{this.bN(LC.b("Input Device")), new Dg<>(var3.bns(), var3.bnu(), var2x -> {
            if (!var3.a(var2x)) {
               var3.a(aHH.a.ERROR, "Unknown error while setting input device");
               this.zl();
            }
         }).p(210.0F, 33.0F).bT("voice-rounded-element-style").oA(), this.bN(LC.b("Output Device")), new Dg<>(var3.bnt(), var3.bnv(), var2x -> {
            if (!var3.b(var2x)) {
               var3.a(aHH.a.ERROR, "Unknown error while setting output device");
               this.zl();
            }
         }).p(210.0F, 33.0F).bT("voice-rounded-element-style").oA()})
      );
   }

   private zt N(int var1, int var2) {
      return new zt().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.SPACE_BETWEEN)).h(var1, 0.0F, var1, var2).Z(40.0F).X(40.0F).Q(20.0F);
   }

   private Ah<?> bN(String var1) {
      return new Ah<Ah<Ah<Ah<?>>>>(var1).bT("voice-text-content-style").O(3.0F).b(Ks.a.CENTER);
   }

   public void zl() {
      db.getInstance().fI().o(yF.class);
      db.getInstance().fI().d(new yF(this.zH()));
   }
}
