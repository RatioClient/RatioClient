package net.badlion.a;
import mc.*;

public class ayV extends yM {
   public ayV(Class<? extends yM> var1, String var2) {
      this.g(var1);
      this.aO(false);
      Ab var3 = (Ab)((Ab)((Ab)((Ab)((Ab)new Ab().a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START))).a(new aCN(-1087032011))).a(new Ji(8.0F)))
            .a(new Kp(1006.0F), new Kp(715.0F)))
         .a(Ks.a.CENTER, Ks.a.CENTER);
      var3.Bb();
      Ab var4 = (Ab)((Ab)((Ab)((Ab)((Ab)((Ab)new Ab().a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START))).a(new aCN(-14737633)))
                  .a(new Ji(8.0F, true, true, false, false)))
               .a(new Ko(1.0F), new Kp(47.0F)))
            .v(5.0F, 5.0F))
         .d(
            new zu[]{
               (zu)((Ae)new Ae(gP.uA).bx(true).a(Ae.a.VERTICAL).a(new Kp(29.0F), new Kp(29.0F))).i(2.0F, 0.0F, 0.0F, 7.0F),
               (zu)((Ah)((Ah)new Ah("BADLION CLIENT").a(new Kg(), new Kp(19.0F))).a(new Jm(WY.WHITE.getModColor(), MT.FJALLA_ONE, 17)))
                  .i(7.0F, 0.0F, 0.0F, 0.0F),
               ((Ay)((Ay)((Ay)((Ay)((Ay)((Ay)((Ay)new Ay().bU("button default-outline default-rounding")).a(new aCN(0))).b(new aCN(-1084926635)))
                              .a(new Ji(2.0F)))
                           .a(new Kp(26.0F), new Kp(26.0F)))
                        .i(3.0F, 5.0F, 0.0F, 0.0F))
                     .d(
                        new zu[]{
                           (zu)((Ae)((Ae)new Ae(gP.vq).a(WY.WHITE.getModColor())).a(new Kp(10.0F), new Kp(10.0F)))
                              .a(new Ku(8.0F * Kb.DISPLAY_MULTIPLIER), new Ku(8.0F * Kb.DISPLAY_MULTIPLIER))
                        }
                     ))
                  .f(() -> this.close(true))
            }
         );
      var4.Bb();
      IL var5 = (IL)((IL)new IL(var2).a(new Kg(), new Kg())).t(18.0F, 18.0F);
      var3.y(var4);
      var3.y(var5);
      this.p(var3);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
   }
}
