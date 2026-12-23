package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;
import org.jetbrains.annotations.Nullable;

public class axG extends net.badlion.clientcommon.mods.render.bF {
   @aBP
   public axF type;
   private transient String title = null;
   private transient int azX = 0;
   private transient aCN modColor = new aCN();
   private final transient MutableInt bIW = new MutableInt(-1);

   public axG(axF var1) {
      super("", "", false);
      this.type = var1;
      this.cdb = true;
      this.setShowInModslist(false);
   }

   public axG() {
      this(null);
   }

   @Override
   public void init() {
      super.init();
      this.h(
         new net.badlion.a.b(l.MIDDLE_CENTER, this.type.getX() / 1920.0F, this.type.getY() / 1080.0F, this.type.getWidth(), this.type.getHeight(), 1920, 1080)
      );
   }

   @Override
   public String getName() {
      return "movableTitle-" + this.type.ordinal();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && this.mz() != null && var1 instanceof fC) {
         String var2 = this.title;
         int var3 = this.azX;
         if (db.getInstance().fD().isOpen()) {
            if (var2 == null) {
               var2 = this.type.getPreviewText();
            }

            var3 = 255;
         }

         if (var2 == null) {
            return;
         }

         Vt var4 = db.minecraft.UO();
         float var5 = this.type.getScale();
         float var6 = var4.cq(var2) * var5;
         l var7 = this.mz().getQuadrant();
         float var8 = 0.0F;
         float var9 = 0.0F;
         if (var7.isCenter()) {
            var8 = (float)(this.mz().getWidth() / this.getScaleX() / 2.0);
            var8 -= var6;
         }

         if (var7.isRightSide()) {
            var8 = (float)(var8 - (var6 * 2.0F - this.mz().getWidth() / this.getScaleX()));
         }

         if (var7.isMiddle()) {
            var9 = (float)(this.mz().getHeight() / this.getScaleY() / 2.0);
            var9 -= var4.abU() * var5;
         }

         if (var7.isBottomSide()) {
            var9 = (float)(this.mz().getHeight() / this.getScaleY());
            var9 -= var4.abU() * var5 * 2.0F;
         }

         this.aDY();
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslatef(var8, var9, 0.0F);
         net.badlion.clientcommon.util.aF.glScalef(var5, var5, 1.0F);
         db.iW.adZ();
         db.iW.n(770, 771, 1, 0);
         this.modColor.dL(var3 / 255.0F);
         this.a(this.bIW, 0.0F, 0.0F, var2, false, this.modColor);
         db.iW.aea();
         net.badlion.clientcommon.util.aF.glPopMatrix();
         this.aDZ();
      }
   }

   public void setTitle(@Nullable String var1) {
      this.title = var1;
   }

   public void setAlpha(int var1) {
      this.azX = var1;
   }

   public void G(aCN var1) {
      this.modColor = var1;
   }

   @Override
   public Ys getParentMod() {
      return this.getActiveModProfile().getAnimations();
   }

   @Override
   public boolean apI() {
      return false;
   }
}
