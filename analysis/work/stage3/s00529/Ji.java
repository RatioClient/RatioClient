package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

@aBN
public class Ji implements Cloneable {
   private boolean rounding;
   private float roundingRadius;
   private boolean roundingTopLeft = true;
   private boolean roundingTopRight = true;
   private boolean roundingBottomLeft = true;
   private boolean roundingBottomRight = true;
   private float roundingRadiusTopLeft;
   private float roundingRadiusTopRight;
   private float roundingRadiusBottomLeft;
   private float roundingRadiusBottomRight;

   public Ji() {
      this(false);
   }

   public Ji(boolean var1) {
      this(var1, 2.0F);
   }

   public Ji(float var1) {
      this(true, var1);
   }

   public Ji(boolean var1, boolean var2, boolean var3, boolean var4) {
      this(2.0F, var1, var2, var3, var4);
   }

   public Ji(float var1, boolean var2, boolean var3, boolean var4, boolean var5) {
      this(true, var1);
      this.roundingTopLeft = var2;
      this.roundingTopRight = var3;
      this.roundingBottomLeft = var4;
      this.roundingBottomRight = var5;
   }

   public Ji(boolean var1, float var2, boolean var3, float var4, boolean var5, float var6, boolean var7, float var8) {
      this(true, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public Ji(boolean var1, boolean var2, float var3, boolean var4, float var5, boolean var6, float var7, boolean var8, float var9) {
      this(var1, 0.0F, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   public Ji(boolean var1, float var2, boolean var3, float var4, boolean var5, float var6, boolean var7, float var8, boolean var9, float var10) {
      this.rounding = var1;
      this.roundingRadius = var2;
      this.roundingTopLeft = var3;
      this.roundingRadiusTopLeft = var4;
      this.roundingTopRight = var5;
      this.roundingRadiusTopRight = var6;
      this.roundingBottomLeft = var7;
      this.roundingRadiusBottomLeft = var8;
      this.roundingBottomRight = var9;
      this.roundingRadiusBottomRight = var10;
   }

   public Ji(boolean var1, float var2) {
      this.rounding = var1;
      this.roundingRadius = var2;
   }

   public boolean IA() {
      return this.rounding;
   }

   public float IB() {
      return this.roundingRadius;
   }

   public void aZ(float var1) {
      this.roundingRadius = var1;
   }

   public void cN(boolean var1) {
      this.rounding = var1;
   }

   public boolean IC() {
      return this.roundingTopLeft;
   }

   public boolean ID() {
      return this.roundingTopRight;
   }

   public boolean IE() {
      return this.roundingBottomLeft;
   }

   public boolean IF() {
      return this.roundingBottomRight;
   }

   public float IG() {
      return this.roundingRadiusTopLeft != 0.0F ? this.roundingRadiusTopLeft : this.roundingRadius;
   }

   public float IH() {
      return this.roundingRadiusTopRight != 0.0F ? this.roundingRadiusTopRight : this.roundingRadius;
   }

   public float II() {
      return this.roundingRadiusBottomLeft != 0.0F ? this.roundingRadiusBottomLeft : this.roundingRadius;
   }

   public float IJ() {
      return this.roundingRadiusBottomRight != 0.0F ? this.roundingRadiusBottomRight : this.roundingRadius;
   }

   public List<String> oG() {
      ArrayList var1 = new ArrayList();
      if (!this.rounding) {
         var1.add("Rounding: False");
         return var1;
      } else {
         if (this.roundingTopLeft
            && this.roundingTopRight
            && this.roundingBottomRight
            && this.roundingBottomLeft
            && this.roundingRadius == this.roundingRadiusTopLeft
            && this.roundingRadius == this.roundingRadiusTopRight
            && this.roundingRadius == this.roundingRadiusBottomRight
            && this.roundingRadius == this.roundingRadiusBottomLeft) {
            var1.add("Rounding: " + this.roundingRadius + "px");
         } else {
            if (this.roundingTopLeft) {
               var1.add("Rounding TL: " + this.IG() + "px");
            }

            if (this.roundingTopRight) {
               var1.add("Rounding TR: " + this.IH() + "px");
            }

            if (this.roundingBottomRight) {
               var1.add("Rounding BR: " + this.IJ() + "px");
            }

            if (this.roundingBottomLeft) {
               var1.add("Rounding BL: " + this.II() + "px");
            }
         }

         return var1;
      }
   }

   public Ji IK() {
      return new Ji(
         this.rounding,
         this.roundingRadius,
         this.roundingTopLeft,
         this.roundingRadiusTopLeft,
         this.roundingTopRight,
         this.roundingRadiusTopRight,
         this.roundingBottomLeft,
         this.roundingRadiusBottomLeft,
         this.roundingBottomRight,
         this.roundingRadiusBottomRight
      );
   }
}
