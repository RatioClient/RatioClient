package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

@aBN
public class Jg implements Cloneable {
   private boolean border;
   private float thickness;
   private float offset;
   private aCN topColor;
   private aCN rightColor;
   private aCN bottomColor;
   private aCN leftColor;
   private float topLeftRadius;
   private float topRightRadius;
   private float bottomRightRadius;
   private float bottomLeftRadius;
   private boolean inline = true;

   public Jg() {
      this(false, 4.0F, new aCN(-16777216));
   }

   public Jg(boolean var1) {
      this(var1, 4.0F, new aCN(-16777216));
   }

   public Jg(aCN var1) {
      this(true, 4.0F, var1);
   }

   public Jg(float var1) {
      this(true, var1, new aCN(-16777216));
   }

   public Jg(float var1, aCN var2) {
      this(true, var1, var2);
   }

   public Jg(float var1, aCN var2, float var3) {
      this(true, var1, var2, var3);
   }

   public Jg(boolean var1, float var2, aCN var3) {
      this(var1, var2, var3, 0.0F);
   }

   public Jg(boolean var1, float var2, aCN var3, aCN var4, aCN var5, aCN var6) {
      this(var1, var2, 0.0F, var3, var4, var5, var6, 0.0F, 0.0F, 0.0F, 0.0F);
   }

   public Jg(boolean var1, float var2, aCN var3, float var4) {
      this(var1, var2, 0.0F, var3, var3, var3, var3, var4, var4, var4, var4);
   }

   public Jg(boolean var1, float var2, float var3, aCN var4, aCN var5, aCN var6, aCN var7, float var8, float var9, float var10, float var11) {
      this.border = var1;
      this.thickness = var2;
      this.offset = var3;
      this.topColor = var4;
      this.rightColor = var5;
      this.bottomColor = var6;
      this.leftColor = var7;
      this.topLeftRadius = var8;
      this.topRightRadius = var9;
      this.bottomRightRadius = var10;
      this.bottomLeftRadius = var11;
   }

   public float Ij() {
      return this.thickness;
   }

   public float Ik() {
      return this.offset;
   }

   public aCN Il() {
      return this.topColor;
   }

   public aCN Im() {
      return this.rightColor;
   }

   public aCN In() {
      return this.bottomColor;
   }

   public aCN Io() {
      return this.leftColor;
   }

   public float Ip() {
      return this.topLeftRadius;
   }

   public float Iq() {
      return this.topRightRadius;
   }

   public float Ir() {
      return this.bottomRightRadius;
   }

   public float Is() {
      return this.bottomLeftRadius;
   }

   public boolean It() {
      return this.inline;
   }

   public void cL(boolean var1) {
      this.border = var1;
   }

   public boolean Iu() {
      return this.border;
   }

   public void t(aCN var1) {
      this.bottomColor = var1;
   }

   public void u(aCN var1) {
      this.leftColor = var1;
   }

   public void v(aCN var1) {
      this.rightColor = var1;
   }

   public void w(aCN var1) {
      this.topColor = var1;
   }

   public void o(aCN var1) {
      this.t(var1);
      this.w(var1);
      this.u(var1);
      this.v(var1);
   }

   public void aV(float var1) {
      this.thickness = var1;
   }

   public void aW(float var1) {
      this.topLeftRadius = var1;
      this.topRightRadius = var1;
      this.bottomRightRadius = var1;
      this.bottomLeftRadius = var1;
   }

   public void q(float var1, float var2, float var3, float var4) {
      this.topLeftRadius = var1;
      this.topRightRadius = var2;
      this.bottomRightRadius = var3;
      this.bottomLeftRadius = var4;
   }

   public Jg cM(boolean var1) {
      this.inline = var1;
      return this;
   }

   public List<String> oG() {
      return this.cF("");
   }

   public List<String> cF(String var1) {
      ArrayList var2 = new ArrayList();
      if (!this.border) {
         var2.add("Outline: False");
         return var2;
      } else {
         var2.add(var1 + "Outline Thickness: " + this.thickness);
         if (this.offset != 0.0F) {
            var2.add(var1 + "Outline Offset: " + this.offset);
         }

         if (this.topLeftRadius == this.topRightRadius && this.topLeftRadius == this.bottomRightRadius && this.topLeftRadius == this.bottomLeftRadius) {
            var2.add(var1 + "Outline Radius: " + this.topLeftRadius);
         } else {
            if (this.topLeftRadius != 0.0F) {
               var2.add(var1 + "Outline TL Radius: " + this.topLeftRadius);
            }

            if (this.topRightRadius != 0.0F) {
               var2.add(var1 + "Outline TR Radius: " + this.topRightRadius);
            }

            if (this.bottomRightRadius != 0.0F) {
               var2.add(var1 + "Outline BR Radius: " + this.bottomRightRadius);
            }

            if (this.bottomLeftRadius != 0.0F) {
               var2.add(var1 + "Outline BL Radius: " + this.bottomLeftRadius);
            }
         }

         if (this.topColor != null && this.topColor.equals(this.rightColor) && this.topColor.equals(this.bottomColor) && this.topColor.equals(this.leftColor)) {
            var2.add(var1 + "Outline Color: " + this.topColor.brh());
         } else {
            if (this.topColor != null) {
               var2.add(var1 + "Outline Top Color: " + this.topColor.brh());
            }

            if (this.rightColor != null) {
               var2.add(var1 + "Outline Right Color: " + this.rightColor.brh());
            }

            if (this.bottomColor != null) {
               var2.add(var1 + "Outline Bottom Color: " + this.bottomColor.brh());
            }

            if (this.leftColor != null) {
               var2.add(var1 + "Outline Left Color: " + this.leftColor.brh());
            }
         }

         return var2;
      }
   }

   public Jg Iv() {
      try {
         return new Jg(
            this.border,
            this.thickness,
            this.offset,
            this.topColor,
            this.rightColor,
            this.bottomColor,
            this.leftColor,
            this.topLeftRadius,
            this.topRightRadius,
            this.bottomRightRadius,
            this.bottomLeftRadius
         );
      } catch (Exception var2) {
         throw new RuntimeException("Could not clone outline data!");
      }
   }
}
