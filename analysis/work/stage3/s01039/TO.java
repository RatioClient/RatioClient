package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public class TO {
   private TN.a aKr = TN.a.NORMAL;
   private Boolean aKs = null;
   private Wr aKt;

   private TO(TN var1) {
      Uh var2 = PP.aGA;
      PP var3 = db.jd.abS().Tn().dw(var2.translate("selectWorld.create"));
      PY var4 = var3.a(var2.translate("selectWorld.create"), new Qa(-PP.a.aGH.width / 2 - 5, -28).Tz().TC().TG(), PP.a.aGH, var1x -> var1.finish()).Tp();
      var3.a(var2.translate("selectWorld.enterName"), -6250336, new Qa(-100, 38).TC());
      var3.a(new Qa(0, 50).TC().Tz(), PP.a.aGI, var2x -> {
         var1.dC(var2x);
         var4.setDisabled(var1.Ug() == null || var1.Ug().trim().isEmpty() || var1.Uh() == null || var1.Uh().trim().isEmpty());
      }, var1.Ug());
      var3.a(() -> var2.translate("selectWorld.resultFolder") + " " + var1.Uh(), -6250336, true, new Qa(-100, 75).TC());
      Qd var5 = (Qd)var3.b(
            new Qa(-PP.a.aGH.width / 2 - 5, 140).Tz().TC(),
            PP.a.aGH,
            new Boolean[]{Boolean.TRUE, Boolean.FALSE},
            var2x -> this.a(var2, "selectWorld.allowCommands", var2.translate("options." + (var2x ? "on" : "off"))),
            var2x -> {
               var1.dt(var2x);
               this.aKs = var2x;
            }
         )
         .Tp();
      var5.s(var1.Uk());
      Qd var6 = (Qd)var3.b(
            new Qa(PP.a.aGH.width / 2 + 5, 90).Tz().TC(),
            PP.a.aGH,
            TN.a.values(),
            var2x -> this.a(var2, "options.difficulty", var2.translate(var2x.getTranslationKey())),
            var2x -> {
               var1.a(var2x);
               this.aKr = var2x;
            }
         )
         .Tp();
      var6.s(var1.Ui());
      ((Qd)var3.b(
               new Qa(-PP.a.aGH.width / 2 - 5, 90).Tz().TC(),
               PP.a.aGH,
               TN.b.values(),
               var2x -> this.a(var2, "selectWorld.gameMode", var2.translate(var2x.getTranslationKey())),
               var4x -> {
                  var1.a(var4x);
                  if (var4x == TN.b.HARDCORE) {
                     this.a(var1::dt, var5, false);
                  } else if (this.aKs != null) {
                     this.a(var1::dt, var5, this.aKs);
                  } else {
                     this.a(var1::dt, var5, var4x == TN.b.CREATIVE);
                  }

                  this.a(var1::a, var6, var4x == TN.b.HARDCORE ? TN.a.HARD : this.aKr);
                  var5.setDisabled(var4x == TN.b.HARDCORE);
                  var6.setDisabled(var4x == TN.b.HARDCORE);
               }
            )
            .Tp())
         .s(var1.Uj());
      var3.a(() -> var2.translate(var1.Uj().getTranslationKey() + ".line1"), -6250336, true, new Qa(-PP.a.aGH.width, 112).TC());
      var3.a(() -> var2.translate(var1.Uj().getTranslationKey() + ".line2"), -6250336, true, new Qa(-PP.a.aGH.width, 123).TC());
      var3.a(var2.translate("selectWorld.dataPacks"), new Qa(PP.a.aGH.width / 2 + 5, 140).Tz().TC(), PP.a.aGH, var2x -> var1.f(this.aKt));
      var3.b(var2.translate("selectWorld.allowCommands.info"), -6250336, new Qa(-PP.a.aGH.width, 162).TC());
      var3.a(var2.translate("selectWorld.gameRules"), new Qa(-PP.a.aGH.width / 2 - 5, 175).Tz().TC(), PP.a.aGH, var2x -> var1.g(this.aKt));
      var3.a(
         var2.translate("selectWorld.moreWorldOptions"), new Qa(PP.a.aGH.width / 2 + 5, 175).Tz().TC(), PP.a.aGH, var3x -> new TP(this.aKt, var1, var4.Tw())
      );
      var3.a(var2.translate("gui.cancel"), new Qa(PP.a.aGH.width / 2 + 5, -28).Tz().TC().TG(), PP.a.aGH, var1x -> var1.Us());
      db.minecraft.k(this.aKt = var3.Tq().dd());
   }

   private <V> void a(net.badlion.clientcommon.util.ac<V> var1, Qd<V> var2, V var3) {
      var1.accept(var3);
      var2.s(var3);
      var2.t(var3);
   }

   private String a(@NotNull Uh var1, String var2, String var3) {
      return var1.c(var1.translate(var2), var3);
   }

   public static void a(TN var0) {
      new TO(var0);
   }
}
