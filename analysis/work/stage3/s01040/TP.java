package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

class TP {
   private Wr aKt;

   TP(Wr var1, TN var2, boolean var3) {
      Uh var4 = PP.aGA;
      PP var5 = db.jd.abS().Tn().dw(var4.translate("selectWorld.create"));
      var5.a(var4.translate("selectWorld.enterSeed"), -6250336, new Qa(-100, 38).TC());
      var5.a(new Qa(0, 50).TC().Tz(), PP.a.aGI, var2::dD, var2.Un());
      var5.a(() -> var4.translate("selectWorld.seedInfo"), -6250336, true, new Qa(-100, 75).TC());
      ((Qd)var5.b(
               new Qa(-PP.a.aGH.width / 2 - 5, 140).Tz().TC(),
               PP.a.aGH,
               new Boolean[]{Boolean.TRUE, Boolean.FALSE},
               var2x -> this.a(var4, "selectWorld.bonusItems", var4.translate("options." + (var2x ? "on" : "off"))),
               var2::du
            )
            .Tp())
         .s(var2.Ul());
      Qd var6 = (Qd)var5.a(
            var4.translate("selectWorld.customizeType"),
            new Qa(PP.a.aGH.width / 2 + 5, 90 + PP.a.aGH.height + 1).Tz().TC(),
            PP.a.aGH,
            var2x -> var2.e(this.aKt)
         )
         .Tp();
      var6.setDisabled(!var2.Uq());
      Qd var7 = (Qd)var5.b(new Qa(PP.a.aGH.width / 2 + 5, 90).Tz().TC(), PP.a.aGH, var2.Ur(), var2x -> this.a(var4, "selectWorld.mapType", var2x), var2x -> {
         var2.dE(var2x);
         var6.setDisabled(!var2.Uq());
      }).Tp();
      var7.s(var2.Uo());
      String var8 = var4.translate("generator.minecraft.amplified.info");
      var7.b(Up.t(() -> var2.Up() ? var8 : null));
      ((Qd)var5.b(
               new Qa(-PP.a.aGH.width / 2 - 5, 90).Tz().TC(),
               PP.a.aGH,
               new Boolean[]{Boolean.TRUE, Boolean.FALSE},
               var2x -> this.a(var4, "selectWorld.mapFeatures", var4.translate("options." + (var2x ? "on" : "off"))),
               var2::dv
            )
            .Tp())
         .s(var2.Um());
      var5.a(() -> var4.translate("selectWorld.mapFeatures.info"), -6250336, true, new Qa(-PP.a.aGH.width, 112).TC());
      var5.a(var4.translate("selectWorld.experiments"), new Qa(-PP.a.aGH.width / 2 - 5, 175).Tz().TC(), PP.a.aGH, var2x -> var2.h(this.aKt));
      var5.a(var4.translate("selectWorld.create"), new Qa(-PP.a.aGH.width / 2 - 5, -28).Tz().TC().TG(), PP.a.aGH, var1x -> var2.finish())
         .Tp()
         .setDisabled(var3);
      var5.a(var4.translate("gui.done"), new Qa(PP.a.aGH.width / 2 + 5, 175).Tz().TC(), PP.a.aGH, var1x -> db.minecraft.k(var1));
      var5.a(var4.translate("gui.cancel"), new Qa(PP.a.aGH.width / 2 + 5, -28).Tz().TC().TG(), PP.a.aGH, var1x -> var2.Us());
      db.minecraft.k(this.aKt = var5.Tq().dd());
   }

   private String a(@NotNull Uh var1, String var2, String var3) {
      return var1.c(var1.translate(var2), var3);
   }
}
