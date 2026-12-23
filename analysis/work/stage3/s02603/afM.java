package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class afM extends net.badlion.clientcommon.mods.render.bF {
   private transient auh aUF;
   private final transient MutableInt renderStringId = new MutableInt(-1);

   public afM() {
      super("QuickPlayLobbyHud", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_CENTER, 0.5F, 0.3278F, 180.0F, 22.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      aKv var2 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      aKv.b var3 = var2.bEb();
      if (var1 instanceof fC && var2.atA() && var3 != null) {
         afH var4 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
         String var5 = var3.bEl() != null ? var3.bEl() : var3.getServer();
         if (var5 == null) {
            return;
         }

         if (var4.isEnabled() && var4.axW().isTrue() && !var5.isEmpty()) {
            this.aDY();
            byte var6 = 2;
            int var7 = this.graphicModeSettings.iG().isTrue() ? 80 : 100;
            byte var8 = 12;
            this.aUF.c(0.0F, 0.0F, var7, var8, this.graphicModeSettings.jg());
            if (!this.graphicModeSettings.iG().getValue()) {
               boolean var9 = this.graphicModeSettings.jp().getValue();
               int var10 = db.minecraft.UO().cq(var5);
               if (db.jn.Mm()) {
                  db.jn.a(this.renderStringId, var5, (var7 - var10) / 2, var6, var4.axX(), var9);
               } else {
                  db.minecraft.UO().a(var5, (var7 - var10) / 2, var6, var4.axX(), var9, false);
               }
            } else {
               int var11 = db.badlionFontRenderer.a(var5, 11.0F, net.badlion.clientcommon.util.h.a.TITLE);
               db.badlionFontRenderer.a((var7 - var11) / 2, var6 - 2, var5, 11.0F, net.badlion.clientcommon.util.h.a.TITLE, var4.axX());
            }

            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   @Override
   public int ayf() {
      return 12;
   }

   @Override
   public int ayg() {
      return this.graphicModeSettings.iG().isTrue() ? 80 : 100;
   }

   @Override
   public boolean isEnabled() {
      afH var1 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
      return var1.isEnabled() && var1.axW().isTrue();
   }
}
