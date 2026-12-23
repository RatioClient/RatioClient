package net.badlion.clientcommon.util;
import mc.*;

public enum cC {
   WHITE("white_wool", 0),
   ORANGE("orange_wool", 1),
   MAGENTA("magenta_wool", 2),
   LIGHT_BLUE("light_blue_wool", 3),
   YELLOW("yellow_wool", 4),
   LIME("lime_wool", 5),
   PINK("pink_wool", 6),
   GRAY("gray_wool", 7),
   LIGHT_GRAY("light_gray_wool", 8),
   CYAN("cyan_wool", 9),
   PURPLE("purple_wool", 10),
   BLUE("blue_wool", 11),
   BROWN("brown_wool", 12),
   GREEN("green_wool", 13),
   RED("red_wool", 14),
   BLACK("black_wool", 15);

   private final String post114Name;
   private final int pre114Damage;

   private cC(String var3, int var4) {
      this.post114Name = var3;
      this.pre114Damage = var4;
   }

   public String getPost114Name() {
      return this.post114Name;
   }

   public int getPre114Damage() {
      return this.pre114Damage;
   }

   public static cC getColorByDamageInt(int var0) {
      for (cC var4 : values()) {
         if (var4.pre114Damage == var0) {
            return var4;
         }
      }

      return null;
   }

   public static cC getColorByPost114Name(String var0) {
      for (cC var4 : values()) {
         if (var4.post114Name.equals(var0)) {
            return var4;
         }
      }

      return null;
   }
}
