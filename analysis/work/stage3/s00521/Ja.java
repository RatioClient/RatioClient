package net.badlion.a;
import mc.*;

@aBN
public class Ja {
   private aCN color;
   private aCN hoverColor;
   private aCN textColor;
   public String backgroundTextureKey;

   public Ja(aCN var1, aCN var2, aCN var3) {
      this.color = var1;
      this.hoverColor = var2;
      this.textColor = var3;
   }

   public Ja(aCN var1, aCN var2, String var3) {
      this.color = var1;
      this.hoverColor = var2;
      this.backgroundTextureKey = var3;
   }

   public aCN getColor() {
      return this.color;
   }

   public aCN oh() {
      return this.hoverColor;
   }

   public aCN getTextColor() {
      return this.textColor;
   }

   public void n(aCN var1) {
      this.hoverColor = var1;
   }

   public void o(aCN var1) {
      this.color = var1;
   }

   public void p(aCN var1) {
      this.textColor = var1;
   }

   public static enum a {
      DEFAULT,
      CLASSIC;
   }
}
