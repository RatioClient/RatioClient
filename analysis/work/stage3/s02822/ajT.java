package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.EnumSet;
import java.util.Set;

public enum ajT {
   BLACK(29, 29, 33),
   RED(176, 46, 38),
   GREEN(94, 124, 22),
   BROWN(131, 84, 50),
   BLUE(60, 68, 170),
   PURPLE(137, 50, 184),
   CYAN(22, 156, 156),
   LIGHT_GREY(157, 157, 151),
   GREY(71, 79, 82),
   PINK(243, 139, 170),
   LIME(128, 199, 31),
   YELLOW(254, 216, 61),
   LIGHT_BLUE(58, 179, 218),
   MAGENTA(199, 78, 189),
   ORANGE(249, 128, 29),
   WHITE(255, 255, 255);

   private static Set<ajT> darkColors = EnumSet.of(BLACK, PURPLE, GREEN, MAGENTA, RED, BROWN, BLUE, GREY);
   private int r;
   private int g;
   private int b;

   private ajT(int var3, int var4, int var5) {
      this.r = var3;
      this.g = var4;
      this.b = var5;
   }

   public float getR() {
      return this.r / 255.0F;
   }

   public float getG() {
      return this.g / 255.0F;
   }

   public float getB() {
      return this.b / 255.0F;
   }

   public int getTextColor() {
      int var1 = 4210752;
      if (darkColors.contains(this)) {
         var1 = new Color(219, 219, 219, 255).getRGB();
      }

      return var1;
   }

   public int getHexColor() {
      return net.badlion.clientcommon.util.W.S(255, this.r, this.g, this.b);
   }
}
