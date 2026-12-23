package net.optifine.gui;
import mc.*;

import net.badlion.a.Up;
import net.badlion.a.aPS;

public class GuiOtherSettingsOF extends axu implements awx {
   private axu prevScreen;
   protected String title;
   private avh settings;
   private static avh.a[] enumOptions = new avh.a[]{
      avh.a.LAGOMETER,
      avh.a.PROFILER,
      avh.a.SHOW_FPS,
      avh.a.ADVANCED_TOOLTIPS,
      avh.a.WEATHER,
      avh.a.TIME,
      avh.a.v,
      avh.a.FULLSCREEN_MODE,
      avh.a.h,
      avh.a.AUTOSAVE_TICKS,
      avh.a.SCREENSHOT_SIZE,
      avh.a.SHOW_GL_ERRORS
   };
   private TooltipManager tooltipManager = new TooltipManager(this, new TooltipProviderOptions());
   private avs fullscreenButton = null;
   private final Up fullscreenTooltip = Up.dF("This button is disabled on Mac OS due to graphics driver instability.");

   public GuiOtherSettingsOF(axu var1, avh var2) {
      this.prevScreen = var1;
      this.settings = var2;
   }

   public void b() {
      this.title = bnq.a("of.options.otherTitle", new Object[0]);
      this.n.clear();

      for (int var1 = 0; var1 < enumOptions.length; var1++) {
         avh.a var2 = enumOptions[var1];
         int var3 = this.l / 2 - 155 + var1 % 2 * 160;
         int var4 = this.m / 6 + 21 * (var1 / 2) - 12;
         if (!var2.a()) {
            GuiOptionButtonOF var5 = new GuiOptionButtonOF(var2.c(), var3, var4, var2, this.settings.c(var2));
            if (var2 == avh.a.v && ave.a) {
               var5.l = false;
               this.fullscreenButton = var5;
            }

            this.n.add(var5);
         } else {
            this.n.add(new GuiOptionSliderOF(var2.c(), var3, var4, var2));
         }
      }

      this.n.add(new avs(210, this.l / 2 - 100, this.m / 6 + 168 + 11 - 44, bnq.a("of.options.other.reset", new Object[0])));
      this.n.add(new avs(200, this.l / 2 - 100, this.m / 6 + 168 + 11, bnq.a("gui.done", new Object[0])));
   }

   protected void a(avs var1) {
      if (var1.l) {
         if (var1.k < 200 && var1 instanceof awe) {
            this.settings.a(((awe)var1).c(), 1);
            var1.j = this.settings.c(avh.a.a(var1.k));
         }

         if (var1.k == 200) {
            this.j.t.b();
            this.j.a(this.prevScreen);
         }

         if (var1.k == 210) {
            this.j.t.b();
            awy var2 = new awy(this, bnq.a("of.message.other.reset", new Object[0]), "", 9999);
            this.j.a(var2);
         }
      }
   }

   public void a(boolean var1, int var2) {
      if (var1) {
         this.j.t.resetSettings();
      }

      this.j.a(this);
   }

   public void a(int var1, int var2, float var3) {
      this.c();
      this.a(this.q, this.title, this.l / 2, 15, 16777215);
      super.a(var1, var2, var3);
      this.tooltipManager.drawTooltips(var1, var2, this.n);
      if (this.fullscreenButton != null && this.fullscreenButton.a()) {
         this.fullscreenTooltip.a(new aPS(this), var1, var2);
      }
   }
}
