package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableInt;

public class axh extends net.badlion.clientcommon.mods.render.bF {
   @aBP
   private final MutableBoolean toggled = new MutableBoolean(true);
   private final transient l quadrant;
   private final transient int clA;
   private final transient int clB;
   private final transient auh aUF = new auh(this);
   protected transient int clC;
   protected transient int clD;

   public axh(String var1, l var2, int var3, int var4, int var5, int var6) {
      super(var1, "", false);
      this.quadrant = var2;
      this.clA = var3;
      this.clB = var4;
      this.clC = var5;
      this.clD = var6;
      this.cdb = true;
      this.horizontalAlignment = null;
      this.verticalAlignment = null;
      this.setShowInModslist(false);
   }

   protected void a(alo<?> var1) {
   }

   @Override
   public void refreshSettingsPage() {
      nc var1 = db.getInstance().fI().r(nc.rb());
      if (var1 != null) {
         var1.d(this.getParentMod());
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && !this.toggled.isFalse()) {
         boolean var2 = db.getInstance().fD().isOpen();
         if (var2 || db.minecraft.Vt()) {
            if (this.mz() != null && var1 instanceof fC) {
               if (this.getGraphicModeSettings().jg().isEnabled()) {
                  this.aUF.c(0.0F, 0.0F, this.clC, this.clD, this.getGraphicModeSettings().jg());
               }

               this.bn(this.clC, this.clD);
               this.eF(var2);
               this.aDZ();
            }
         }
      }
   }

   protected void b(MutableInt var1, float var2, float var3, String var4, aCN var5) {
      float var6 = 0.0F;
      float var7 = 0.0F;
      float var8 = db.minecraft.UO().cq(var4);
      l var9 = this.mz().getQuadrant();
      if (var9.isCenter()) {
         var6 = (float)(this.mz().getWidth() / this.getScaleX() / 2.0);
         var6 -= var8;
         var2 = 0.0F;
      }

      if (var9.isRightSide()) {
         var6 -= (float)(var8 * 2.0F - this.mz().getWidth() / this.getScaleX());
         var2 *= -1.0F;
      }

      var6 += var2;
      var7 += var3;
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glTranslatef(var6, var7, 0.0F);
      this.a(var1, 0.0F, 0.0F, var4, false, var5);
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }

   @Override
   public void init() {
      super.init();
      d var1 = new d(this.quadrant, this.clA / 1920.0F, this.clB / 1080.0F, 1.0F);
      this.h(var1);
   }

   @Override
   public void reset() {
      super.reset();
      this.toggled.setFalse();
   }

   @Override
   public boolean isCurrentlyEnabled() {
      return this.toggled.isTrue() && this.isEnabled();
   }

   @Override
   public String getName() {
      return "Speedrun-" + super.getName();
   }

   public String aMm() {
      return this.name;
   }

   @Override
   public Ys getParentMod() {
      return this.getActiveModProfile().getSpeedrunMod();
   }

   protected axf blf() {
      return (axf)this.getParentMod();
   }

   @Override
   public boolean apI() {
      return false;
   }

   public MutableBoolean aoC() {
      return this.toggled;
   }
}
