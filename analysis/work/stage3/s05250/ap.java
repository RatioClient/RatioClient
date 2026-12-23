package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.apm;
import net.badlion.a.apn;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.mutable.MutableInt;

public class ap extends ait {
   private transient int bFX = -1;
   private transient MutableInt[] bFY = new MutableInt[]{new MutableInt(-1)};

   public ap() {
      super("TabEffectTimers", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 327.0F, 80.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         boolean var2 = db.getInstance().fD().isOpen();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.adZ();
         List var3 = ais.bhs.aSQ();
         List var4 = ais.bhs.aSR();
         if (var3.isEmpty() && var4.isEmpty()) {
            if (!var2 && ais.bhs.aSV() == 0) {
               return;
            }

            var3 = apn.aSS();
            var4 = apn.aST();
         }

         ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         boolean var6 = var5.fancyFont.isTrue() || !db.jn.Mm();
         this.fd(var6);
         int var7 = db.minecraft.UI();
         int var8 = db.minecraft.UH();
         boolean var9 = false;
         boolean var10 = false;
         if (this.getY() < var7 / 2.0F) {
            var9 = true;
         }

         if (this.getX() > var8 / 2.0F) {
            var10 = true;
         }

         int var11 = !var3.isEmpty() && !var4.isEmpty() ? 3 : 0;
         short var12 = 156;
         this.bFX = -1;
         int var13 = ais.bhs.aSV();
         String var14 = var13 == 1 ? "1 Effect Active" : var13 + " Effects Active";
         int var15 = var9 ? 0 : var11;
         if (var10) {
            this.drawString(var14, var12 - this.iC(var14), var15);
         } else {
            this.drawString(var14, 0.0F, var15);
         }

         int var16 = 1;

         for (apm var18 : var3) {
            var15 = (var9 ? 0 : var11) + var16 * 9;
            String var19 = var18.aSM();
            String var20 = var18.aSN();
            if (var10) {
               this.drawString(var20 + " ", var12 - this.iC(var20 + " ") - this.iC(var19.trim()), var15);
               this.drawString(var19.trim(), var12 - this.iC(var19.trim()), var15);
            } else {
               this.drawString(var19, 0.0F, var15);
               this.drawString(var20, this.iC(var19), var15);
            }

            var16 += var9 ? 1 : -1;
         }

         for (apm var24 : var4) {
            var15 = (var9 ? var11 : 0) + var16 * 9;
            String var25 = var24.aSM();
            String var26 = var24.aSN();
            if (var10) {
               this.drawString(var26 + " ", var12 - this.iC(var26 + " ") - this.iC(var25.trim()), var15);
               this.drawString(var25, var12 - this.iC(var25.trim()), var15);
            } else {
               this.drawString(var25, 0.0F, var15);
               this.drawString(var26, this.iC(var25), var15);
            }

            var16 += var9 ? 1 : -1;
         }

         this.fe(var6);
      }

      super.onEvent(var1);
   }

   private MutableInt gn(int var1) {
      while (var1 >= this.bFY.length) {
         this.bFY = (MutableInt[])ArrayUtils.add(this.bFY, new MutableInt(-1));
      }

      return this.bFY[var1];
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showTabEffectTimers.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showTabEffectTimers.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Show Tab Effect Timers");
   }

   private void drawString(String var1, float var2, float var3) {
      ais var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      this.a(this.gn(++this.bFX), var2, var3, var1, var4.fancyFont.isTrue(), var4.tabEffectTimersColor);
   }

   private float iC(String var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var2.fancyFont.isTrue()) {
         float var3 = 2.0F * (float)this.getScaleY();
         return db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var3, var1) / var3;
      } else {
         return db.minecraft.UO().cq(var1);
      }
   }
}
