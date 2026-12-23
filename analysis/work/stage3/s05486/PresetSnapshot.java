package net.badlion.clientcommon.mods.render.crosshair;
import mc.*;

import java.util.Objects;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.clientcommon.mods.render.aq;

@aBP
public class PresetSnapshot {
   @aBP
   public final aq.b type;
   @aBP
   public final aq.a dotType;
   @aBP
   public final float width;
   @aBP
   public final float height;
   @aBP
   public final float gap;
   @aBP
   public final float thickness;
   @aBP
   public final float outlineThickness;
   @aBP
   public final float dotSize;
   @aBP
   public final float multiplier;
   @aBP
   public final boolean outline;
   @aBP
   public final boolean dot;
   @aBP
   public final boolean dotOutline;
   @aBP
   public final boolean guiModScale;
   @aBP
   public final aCN crosshairColor;
   @aBP
   public final aCN outlineColor;
   @aBP
   public final aCN dotColor;
   private transient aq.b oldType;
   private transient aq.a oldDotType;
   private transient float oldWidth;
   private transient float oldHeight;
   private transient float oldGap;
   private transient float oldThickness;
   private transient float oldOutlineThickness;
   private transient float oldDotSize;
   private transient float oldMultiplier;
   private transient boolean oldOutline;
   private transient boolean oldDot;
   private transient boolean oldDotOutline;
   private transient boolean oldGuiModScale;
   private transient aCN oldCrosshairColor;
   private transient aCN oldOutlineColor;
   private transient aCN oldDotColor;

   public PresetSnapshot(
      aq.b var1,
      aq.a var2,
      float var3,
      float var4,
      float var5,
      float var6,
      float var7,
      float var8,
      float var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      aCN var14,
      aCN var15,
      aCN var16
   ) {
      this.type = var1;
      this.dotType = var2;
      this.width = var3;
      this.height = var4;
      this.gap = var5;
      this.thickness = var6;
      this.outlineThickness = var7;
      this.dotSize = var8;
      this.multiplier = var9;
      this.outline = var10;
      this.dot = var11;
      this.dotOutline = var12;
      this.guiModScale = var13;
      this.crosshairColor = var14;
      this.outlineColor = var15;
      this.dotColor = var16;
   }

   public void apply(aq var1) {
      this.oldType = var1.selected;
      this.oldDotType = var1.dotType;
      this.oldWidth = var1.width;
      this.oldHeight = var1.height;
      this.oldGap = var1.gap;
      this.oldThickness = var1.thickness;
      this.oldOutlineThickness = var1.outlineThickness.floatValue();
      this.oldDotSize = var1.dotSize.floatValue();
      this.oldMultiplier = var1.multiplier.floatValue();
      this.oldOutline = var1.outline.booleanValue();
      this.oldDot = var1.dot.booleanValue();
      this.oldDotOutline = var1.dotOutline.booleanValue();
      this.oldGuiModScale = var1.useGuiModScale.booleanValue();
      this.oldCrosshairColor = var1.crosshairColor;
      this.oldOutlineColor = var1.outlineColor;
      this.oldDotColor = var1.dotColor;
      var1.selected = this.type;
      var1.dotType = this.dotType;
      var1.width = this.width;
      var1.height = this.height;
      var1.gap = this.gap;
      var1.thickness = this.thickness;
      var1.outlineThickness.setValue(this.outlineThickness);
      var1.dotSize.setValue(this.dotSize);
      var1.multiplier.setValue(this.multiplier);
      var1.outline.setValue(this.outline);
      var1.dot.setValue(this.dot);
      var1.dotOutline.setValue(this.dotOutline);
      var1.useGuiModScale.setValue(this.guiModScale);
      var1.crosshairColor = this.crosshairColor;
      var1.outlineColor = this.outlineColor;
      var1.dotColor = this.dotColor;
   }

   public void restore(aq var1) {
      var1.selected = this.oldType;
      var1.dotType = this.oldDotType;
      var1.width = this.oldWidth;
      var1.height = this.oldHeight;
      var1.gap = this.oldGap;
      var1.thickness = this.oldThickness;
      var1.outlineThickness.setValue(this.oldOutlineThickness);
      var1.dotSize.setValue(this.oldDotSize);
      var1.multiplier.setValue(this.oldMultiplier);
      var1.outline.setValue(this.oldOutline);
      var1.dot.setValue(this.oldDot);
      var1.dotOutline.setValue(this.oldDotOutline);
      var1.useGuiModScale.setValue(this.oldGuiModScale);
      var1.crosshairColor = this.oldCrosshairColor;
      var1.outlineColor = this.oldOutlineColor;
      var1.dotColor = this.oldDotColor;
   }

   public void tickColors() {
      this.crosshairColor.awq();
      this.outlineColor.awq();
      this.dotColor.awq();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         PresetSnapshot var2 = (PresetSnapshot)var1;
         return Float.compare(var2.width, this.width) == 0
            && Float.compare(var2.height, this.height) == 0
            && Float.compare(var2.gap, this.gap) == 0
            && Float.compare(var2.thickness, this.thickness) == 0
            && Float.compare(var2.outlineThickness, this.outlineThickness) == 0
            && Float.compare(var2.dotSize, this.dotSize) == 0
            && Float.compare(var2.multiplier, this.multiplier) == 0
            && this.outline == var2.outline
            && this.dot == var2.dot
            && this.dotOutline == var2.dotOutline
            && this.guiModScale == var2.guiModScale
            && this.type == var2.type
            && this.dotType == var2.dotType
            && this.crosshairColor.equals(var2.crosshairColor)
            && this.outlineColor.equals(var2.outlineColor)
            && this.dotColor.equals(var2.dotColor);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(
         this.type,
         this.dotType,
         this.width,
         this.height,
         this.gap,
         this.thickness,
         this.outlineThickness,
         this.dotSize,
         this.multiplier,
         this.outline,
         this.dot,
         this.dotOutline,
         this.guiModScale,
         this.crosshairColor,
         this.outlineColor,
         this.dotColor
      );
   }
}
