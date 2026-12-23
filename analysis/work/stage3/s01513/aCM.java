package net.badlion.a;
import mc.*;

public enum aCM {
   BLACK('0'),
   DARK_BLUE('1'),
   DARK_GREEN('2'),
   DARK_AQUA('3'),
   DARK_RED('4'),
   DARK_PURPLE('5'),
   GOLD('6'),
   GRAY('7'),
   DARK_GRAY('8'),
   BLUE('9'),
   GREEN('a'),
   AQUA('b'),
   RED('c'),
   LIGHT_PURPLE('d'),
   YELLOW('e'),
   WHITE('f');

   private char colorCode;

   private aCM(char var3) {
      this.colorCode = var3;
   }

   public String getColor() {
      return "§" + this.colorCode;
   }

   public String getDisplayName() {
      return toTitleCase(this.name().replaceAll("_", " "));
   }

   private static String toTitleCase(String var0) {
      String[] var1 = var0.split(" ");
      StringBuffer var2 = new StringBuffer();

      for (int var3 = 0; var3 < var1.length; var3++) {
         var2.append(Character.toUpperCase(var1[var3].charAt(0))).append(var1[var3].substring(1)).append(" ");
      }

      return var2.toString().trim();
   }
}
