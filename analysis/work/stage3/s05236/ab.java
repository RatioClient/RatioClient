package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.auh;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class ab extends ait {
   private final transient List<MutableInt> bJh = new ArrayList<>();
   private transient List<String> bJi = new ArrayList<>();
   private final transient auh aUF;
   private transient int width = 0;
   private transient int height = 0;
   private transient int bJj = 0;

   public ab() {
      super("PotionEffectsDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.1F, 0.1F, 300.0F, 64.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var2.showPotionOverlay.isFalse() || !asw.isOnSkyblock()) {
            return;
         }

         this.bJj++;
         if (this.bJj % 20 != 0) {
            return;
         }

         this.bJj = 0;
         boolean var3 = db.getInstance().fD().isOpen();
         this.bJi = ais.bhY.fh(var3);

         while (this.bJi.size() > this.bJh.size()) {
            this.bJh.add(new MutableInt(-1));
         }

         this.aUB();
         float var4 = this.mz().getWidth();
         float var5 = this.mz().getHeight();
         if (var4 / var5 != 4.0F) {
            var4 = var5 * 300.0F / 64.0F;
            this.mz().setSize(var4, var5);
         }
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (!var2.showPotionOverlay.isFalse() && asw.isOnSkyblock()) {
         this.bn(this.width, this.height);
         boolean var3 = var2.fancyFont.isTrue();
         boolean var4 = this.graphicModeSettings.jp().booleanValue();
         int var5 = var3 ? 1 : 2;
         int var6 = var5;
         int var7 = var3 ? 11 : 10;
         if (var2.showPotionOverlayBackground.isTrue()) {
            this.aUF.c(0.0F, 0.0F, this.width, this.height, this.graphicModeSettings.jg());
         }

         int var8 = 0;

         for (String var10 : this.bJi) {
            this.a(this.bJh.get(var8), var5, var6, var10, var3, var4, aCN.afV);
            var6 += var7;
            var8++;
         }

         this.aDZ();
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showPotionOverlay.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showPotionOverlay.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Potion Overlay");
   }

   private void aUB() {
      boolean var1 = this.graphicModeSettings.iG().booleanValue();
      int var2 = var1 ? 22 : 20;
      int var3 = var1 ? 1 : 2;
      int var4 = 0;
      int var5 = this.bJi.size() * var2 + var3 * 2;

      for (String var7 : this.bJi) {
         int var8 = this.cq(var7);
         if (var8 > var4) {
            var4 = var8;
         }
      }

      this.width = var4 + var3 * 2;
      this.height = var5;
      this.width = (int)(this.width * (2.0 * this.getScaleY() / this.getScaleX()));
   }

   private int cq(String var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var2.fancyFont.isTrue() ? db.badlionFontRenderer.a(var1, 12.0F, net.badlion.clientcommon.util.h.a.TEXT) : db.minecraft.UO().cq(var1);
   }
}
