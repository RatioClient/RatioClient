package net.badlion.a;
import mc.*;

@aBN
public class Jr extends Js {
   public aCN backgroundColor = new aCN(false);
   public aCN textColor = new aCN(false);
   public aCN placeHolderColor = new aCN(false);
   public aCN iconColor = new aCN(false);
   public Jg outlineColor = new Jg(false);

   public Jr() {
   }

   public Jr(aCN var1, aCN var2, aCN var3, aCN var4, Jg var5) {
      this.backgroundColor = var1;
      this.textColor = var2;
      this.placeHolderColor = var3;
      this.iconColor = var4;
      this.outlineColor = var5;
   }

   public aCN Ic() {
      return this.backgroundColor.isEnabled() ? this.backgroundColor : this.JI().HA().Iz();
   }

   public aCN getTextColor() {
      return this.textColor.isEnabled() ? this.textColor : this.JI().om().getTextColor();
   }

   public aCN getIconColor() {
      return this.iconColor.isEnabled() ? this.iconColor : this.JI().HH().getColor();
   }

   public aCN JG() {
      return this.placeHolderColor.isEnabled() ? this.placeHolderColor : this.JI().HC().getTextColor();
   }

   public Jg JH() {
      return this.outlineColor;
   }
}
