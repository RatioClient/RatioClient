package net.badlion.a;
import mc.*;

@aBN
public class Jn {
   private aCN outlineColor;
   private aCN outlineHoverColor;
   private aCN outlineActiveColor;
   private aCN outlineHoverActiveColor;
   private aCN toggleInactiveColor;
   private aCN toggleActiveColor;
   private aCN toggleForceEnabledColor;
   private aCN toggleForceDisabledColor;

   public Jn(aCN var1, aCN var2, aCN var3, aCN var4, aCN var5, aCN var6, aCN var7, aCN var8) {
      this.outlineColor = var1;
      this.outlineHoverColor = var2;
      this.outlineActiveColor = var3;
      this.outlineHoverActiveColor = var4;
      this.toggleInactiveColor = var5;
      this.toggleActiveColor = var6;
      this.toggleForceEnabledColor = var7;
      this.toggleForceDisabledColor = var8;
   }

   public aCN Jd() {
      return this.outlineColor;
   }

   public aCN Jp() {
      return this.outlineHoverColor;
   }

   public aCN Jq() {
      return this.outlineActiveColor;
   }

   public aCN Jr() {
      return this.outlineHoverActiveColor;
   }

   public aCN Js() {
      return this.toggleActiveColor;
   }

   public aCN Jt() {
      return this.toggleInactiveColor;
   }

   public aCN Ju() {
      return this.toggleForceEnabledColor;
   }

   public aCN Jv() {
      return this.toggleForceDisabledColor;
   }

   public Jn Jw() {
      return new Jn(
         this.outlineColor,
         this.outlineHoverColor,
         this.outlineActiveColor,
         this.outlineHoverActiveColor,
         this.toggleInactiveColor,
         this.toggleActiveColor,
         this.toggleForceEnabledColor,
         this.toggleForceDisabledColor
      );
   }
}
