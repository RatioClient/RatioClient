package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;

public enum acv {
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
   WHITE('f'),
   OBFUSCATED('k'),
   BOLD('l'),
   STRIKETHROUGH('m'),
   UNDERLINE('n'),
   ITALIC('o'),
   RESET('r');

   private static final Pattern PATTERN = Pattern.compile("(?i)\\u00a7[0-9A-FK-OR]");
   private char formattingCode;

   private acv(char var3) {
      this.formattingCode = var3;
   }

   public static String stripFormatting(String var0) {
      return var0 == null ? null : PATTERN.matcher(var0).replaceAll("");
   }

   @Override
   public String toString() {
      return "§" + this.formattingCode;
   }
}
