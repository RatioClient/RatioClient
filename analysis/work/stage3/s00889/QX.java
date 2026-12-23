package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicReference;

public class QX {
   private static final Um<Boolean> aIc = new Rd();
   private static final Ui<Boolean> aId = new Re();
   private static final Um<String> aIe = new Rf();
   private static final Ui<String> aIf = new Rg();

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public QX(Sf var1) {
      Uh var2 = PP.aGA;
      PP var3 = db.jd.abS().Tn().dw(var2.translate("of.options.otherTitle"));
      AtomicReference var4 = new AtomicReference();
      azX var5 = db.getInstance().fK();
      String var6 = var2.translate("options.on");
      String var7 = var2.translate("options.off");
      String var8 = var2.translate("options.inactivityFpsLimit.afk");
      String[] var9 = new String[]{var6, var7};
      QX.a[] var10 = new QX.a[]{
         QX.a.LAGOMETER,
         QX.a.PROFILER,
         QX.a.SHOW_FPS,
         QX.a.ADVANCED_TOOLTIPS,
         QX.a.WEATHER,
         QX.a.TIME,
         QX.a.FULLSCREEN,
         QX.a.AUTOSAVE_TICKS,
         QX.a.SCREENSHOT_SIZE,
         QX.a.SHOW_GL_ERRORS,
         QX.a.TELEMETRY,
         null,
         QX.a.FULLSCREEN_RESOLUTION,
         null
      };
      if (db.getInstance().fr().is1_21_2AndUp()) {
         var10[11] = QX.a.REDUCE_FPS_WHEN_AFK;
      }

      for (int var11 = 0; var11 < var10.length; var11++) {
         QX.a var12 = var10[var11];
         if (var12 != null) {
            PY var13 = null;
            switch (var12) {
               case FULLSCREEN_RESOLUTION:
                  var13 = var3.a(new Qa(new SY(-155 + var11 % 2 * 160, 21 * (var11 / 2) - 12)), PP.a.aGG, Ua(), aIe, aIf).Tp();
                  ((Qh)var13).u(db.minecraft.VO());
                  break;
               case ADVANCED_TOOLTIPS:
                  var13 = var3.b(new Qa(new SY(-155 + var11 % 2 * 160, 21 * (var11 / 2) - 12)), PP.a.aGH, var9, new QY(this, var12), new Ri(this, var6)).Tp();
                  ((Qd)var13).cB(db.minecraft.getGameSettings().ahq() ? 0 : 1);
                  break;
               case AUTOSAVE_TICKS:
                  var13 = var3.b(
                        new Qa(new SY(-155 + var11 % 2 * 160, 21 * (var11 / 2) - 12)),
                        PP.a.aGH,
                        net.badlion.clientcommon.util.s.bU(0, var12.getSettings().length),
                        new Rj(this, var12),
                        new Rk(this, var5, var12)
                     )
                     .Tp();
                  int var14 = var5.C(var12.optionName, (Integer)var12.defaultValue) / 900 - 1;
                  ((Qd)var13).cB(var14);
                  break;
               case TIME:
               case TELEMETRY:
               case SCREENSHOT_SIZE:
                  var13 = var3.b(
                        new Qa(new SY(-155 + var11 % 2 * 160, 21 * (var11 / 2) - 12)),
                        PP.a.aGH,
                        net.badlion.clientcommon.util.s.bU(0, var12.getSettings().length),
                        new Rl(this, var12),
                        new Rm(this, var5, var12)
                     )
                     .Tp();
                  ((Qd)var13).cB(var5.C(var12.optionName, (Integer)var12.defaultValue));
                  break;
               case FULLSCREEN:
                  var13 = var3.b(var12 + ": ", new Qa(new SY(-155 + var11 % 2 * 160, 21 * (var11 / 2) - 12)), PP.a.aGH, var12.getSettings(), new Rn(this, var6))
                     .Tp();
                  Qd var15 = (Qd)var13;
                  Runnable var16 = () -> {
                     int var2x = db.minecraft.getGameSettings().UC() ? 0 : 1;
                     var15.cB(var2x);
                     db.minecraft.k((Wr)var4.get());
                  };
                  var16.run();
                  var3.b((var1x, var2x, var3x) -> var16.run());
                  break;
               case REDUCE_FPS_WHEN_AFK:
                  var13 = var3.b(var12 + ": ", new Qa(new SY(-155 + var11 % 2 * 160, 21 * (var11 / 2) - 12)), PP.a.aGH, var12.getSettings(), new Ro(this, var8))
                     .Tp();
                  ((Qd)var13).cB(db.minecraft.getGameSettings().ahV() ? 1 : 0);
                  var13.b(
                     Up.t(
                        () -> db.minecraft.getGameSettings().ahV()
                           ? var2.translate("options.inactivityFpsLimit.afk.tooltip")
                           : var2.translate("options.inactivityFpsLimit.minimized.tooltip")
                     )
                  );
                  break;
               default:
                  var13 = var3.b(
                        var12 + ": ",
                        new Qa(new SY(-155 + var11 % 2 * 160, 21 * (var11 / 2) - 12)),
                        PP.a.aGH,
                        var12.getSettings(),
                        new Rp(this, var5, var12, var6)
                     )
                     .Tp();
                  ((Qd)var13).cB(var5.q(var12.optionName, var12.defaultValue instanceof Boolean ? (Boolean)var12.defaultValue : false) ? 0 : 1);
            }

            if (var13 != null && var12.tooltip != null) {
               var13.b(false, var12.tooltip);
            }
         }
      }

      var3.a(var2.translate("of.options.other.reset"), new Qa(new SY(-100, 135)), PP.a.aGI, new QZ(this, var1, var4, var2));
      var3.a(var2.translate("gui.done"), new Qa(new SY(-100, 179)), PP.a.aGI, new Rc(this, var3, var1)).b(new Rb(this));
      PO var17 = var3.Tq();
      var4.set(var17.dd());
      db.minecraft.k((Wr)var4.get());
   }

   private static String[] Ua() {
      String[] var0 = db.minecraft.VN();
      if (var0[0].equals("Unknown")) {
         return var0;
      } else {
         String[] var1 = new String[var0.length + 1];
         var1[0] = "Current";
         System.arraycopy(var0, 0, var1, 1, var0.length);
         return var1;
      }
   }

   public static enum a {
      PROFILER("ofProfiler", PP.h("of.options.PROFILER", 5), false),
      SHOW_FPS("ofShowFps", PP.h("of.options.SHOW_FPS", 7), false),
      ADVANCED_TOOLTIPS(null, null, null),
      WEATHER("ofWeather", PP.h("of.options.WEATHER", 5), true),
      TIME("ofTime", PP.h("of.options.TIME", 6), 0),
      FULLSCREEN(null, null, null),
      AUTOSAVE_TICKS("ofAutoSaveTicks", PP.h("of.options.AUTOSAVE_TICKS", 4), 4000),
      SCREENSHOT_SIZE("ofScreenshotSize", PP.h("of.options.SCREENSHOT_SIZE", 6), 1),
      SHOW_GL_ERRORS("ofShowGlErrors", PP.h("of.options.SHOW_GL_ERRORS", 6), true),
      TELEMETRY("ofTelemetry", PP.h("of.options.TELEMETRY", 8), 0),
      LAGOMETER("ofLagometer", PP.h("of.options.LAGOMETER", 8), false),
      FULLSCREEN_RESOLUTION(null, null, null),
      REDUCE_FPS_WHEN_AFK(null, null, null);

      private final String name;
      private final String optionName;
      private final String[] tooltip;
      private final Object defaultValue;

      private a(String var3, String[] var4, Object var5) {
         if (this.name().equals("FULLSCREEN")) {
            this.name = "options.fullscreen";
         } else if (this.name().equals("REDUCE_FPS_WHEN_AFK")) {
            this.name = "options.inactivityFpsLimit";
         } else if (this.name().equals("FULLSCREEN_RESOLUTION")) {
            this.name = "options.fullscreen.resolution";
         } else {
            this.name = "of.options." + this.name();
         }

         this.optionName = var3;
         this.defaultValue = var5;
         this.tooltip = var4;
      }

      public String[] getSettings() {
         Uh var1 = PP.aGA;
         String var2 = var1.translate("options.gamma.default");
         if (this == SCREENSHOT_SIZE) {
            return new String[]{var2, "2x", "3x", "4x"};
         } else if (this == TIME) {
            return new String[]{var2, var1.translate("of.options.time.dayOnly"), var1.translate("of.options.time.nightOnly")};
         } else if (this == AUTOSAVE_TICKS) {
            return new String[]{
               var1.translate("of.options.save.45s"),
               var1.translate("of.options.save.90s"),
               var1.translate("of.options.save.3min"),
               var1.translate("of.options.save.6min"),
               var1.translate("of.options.save.12min"),
               var1.translate("of.options.save.24min")
            };
         } else if (this == TELEMETRY) {
            return new String[]{var1.translate("options.on"), var1.translate("of.general.anonymous"), var1.translate("options.off")};
         } else {
            return this == REDUCE_FPS_WHEN_AFK
               ? new String[]{var1.translate("options.inactivityFpsLimit.minimized"), var1.translate("options.inactivityFpsLimit.afk")}
               : new String[]{var1.translate("options.on"), var1.translate("options.off")};
         }
      }

      @Override
      public String toString() {
         return PP.aGA.translate(this.name);
      }
   }
}
