package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public enum WY {
   BLACK("BLACK", '0', 0, 0),
   DARK_BLUE("DARK_BLUE", '1', 1, 170),
   DARK_GREEN("DARK_GREEN", '2', 2, 43520),
   DARK_AQUA("DARK_AQUA", '3', 3, 43690),
   DARK_RED("DARK_RED", '4', 4, 11141120),
   DARK_PURPLE("DARK_PURPLE", '5', 5, 11141290),
   GOLD("GOLD", '6', 6, 16755200),
   GRAY("GRAY", '7', 7, 11184810),
   DARK_GRAY("DARK_GRAY", '8', 8, 5592405),
   BLUE("BLUE", '9', 9, 5592575),
   GREEN("GREEN", 'a', 10, 5635925),
   AQUA("AQUA", 'b', 11, 5636095),
   RED("RED", 'c', 12, 16733525),
   LIGHT_PURPLE("LIGHT_PURPLE", 'd', 13, 16733695),
   YELLOW("YELLOW", 'e', 14, 16777045),
   WHITE("WHITE", 'f', 15, 16777215),
   OBFUSCATED("OBFUSCATED", 'k', true),
   BOLD("BOLD", 'l', true),
   STRIKETHROUGH("STRIKETHROUGH", 'm', true),
   UNDERLINE("UNDERLINE", 'n', true),
   ITALIC("ITALIC", 'o', true),
   RESET("RESET", 'r', -1);

   public static final Pattern formattingCodePatternFormattingOnly = Pattern.compile("(?i)§[0-9A-F]");
   public static final Pattern formattingCodePattern = Pattern.compile("(?i)§[0-9A-FK-OR]");
   public static final Pattern formattingCodeConversionPattern = Pattern.compile("(?i)&[0-9A-FK-OR]");
   public static final Pattern formattingCodePatternIncludingInvalid = Pattern.compile("(?i)§.");
   private static final Logger LOGGER = LogManager.getLogger(WY.class);
   private static final Xl.b COLOR_REMOVE = new WZ();
   private static final Xl.b STYLE_REMOVE = new Xa();
   private static final Function<String, Xl> COMPONENT_TRANSFORM = new Xb();
   private static final Map<Integer, WY> colorMapping = Maps.newHashMap();
   private static final Map<String, WY> nameMapping = Maps.newHashMap();
   private static final WY[] codeMapping = new WY[21];
   private static final WY[] colorValues = new WY[]{
      BLACK, DARK_BLUE, DARK_GREEN, DARK_AQUA, DARK_PURPLE, GOLD, GRAY, DARK_GRAY, BLUE, GREEN, AQUA, RED, DARK_RED, LIGHT_PURPLE, YELLOW, WHITE
   };
   public static final WY[] values = values();
   private final String name;
   private final char formattingCode;
   private final boolean fancyStyling;
   private final String controlString;
   private final int colorIndex;
   private final int color;
   private final aCN modColor;

   private WY(String var3, char var4, int var5) {
      this(var3, var4, false, var5);
   }

   private WY(String var3, char var4, int var5, int var6) {
      this(var3, var4, false, var5, var6);
   }

   private WY(String var3, char var4, boolean var5) {
      this(var3, var4, var5, -1);
   }

   private WY(String var3, char var4, boolean var5, int var6) {
      this(var3, var4, var5, var6, -1);
   }

   private WY(String var3, char var4, boolean var5, int var6, int var7) {
      var4 = Character.toLowerCase(var4);
      this.name = var3;
      this.formattingCode = var4;
      this.fancyStyling = var5;
      this.colorIndex = var6;
      this.controlString = "§" + var4;
      this.color = var7;
      this.modColor = new aCN(0xFF000000 | var7 & 16777215);
   }

   private static String func_175745_c(String var0) {
      return var0.toLowerCase(Locale.ROOT).replaceAll("[^a-z]", "");
   }

   public static String getTextWithoutFormattingCodes(String var0) {
      return var0 == null ? null : formattingCodePattern.matcher(var0).replaceAll("");
   }

   public static int countLengthNoFormatting(CharSequence var0) {
      int var1 = 0;

      for (int var2 = 0; var2 < var0.length(); var2++) {
         if (var0.charAt(var2) == '&' && var2 + 1 < var0.length() && isValidColorChar(var0.charAt(var2 + 1))) {
            var2++;
         } else {
            var1++;
         }
      }

      return var1;
   }

   public static boolean isValidColorChar(char var0) {
      return var0 > '/' && var0 < ':' || var0 > '`' && var0 < 'g' || var0 > '@' && var0 < 'G';
   }

   public static Xl getTextWithoutFormattingCodes(Xl var0) {
      return var0 == null ? null : var0.aju().b(STYLE_REMOVE);
   }

   public static String getTextOnlyWithFormatting(String var0) {
      return var0 == null ? null : formattingCodePatternFormattingOnly.matcher(var0).replaceAll("");
   }

   public static Xl getTextOnlyWithFormatting(Xl var0) {
      return var0 == null ? null : var0.aju().b(COLOR_REMOVE);
   }

   public static String getTextWithFormattingCodesFromAmpersand(String var0) {
      if (var0 == null) {
         return null;
      } else {
         Matcher var1 = formattingCodeConversionPattern.matcher(var0);
         StringBuffer var2 = new StringBuffer();

         while (var1.find()) {
            String var3 = var1.group();
            String var4 = '§' + var3.substring(1);
            var1.appendReplacement(var2, var4);
         }

         var1.appendTail(var2);
         return var2.toString();
      }
   }

   public static Xl getComponentWithFormattingCodesFromAmpersand(String var0) {
      return getComponentWithFormattingCodesFrom(var0, formattingCodeConversionPattern);
   }

   public static Xl getComponentWithFormattingCodesFromParagraph(String var0) {
      return getComponentWithFormattingCodesFrom(var0, formattingCodePattern);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Xl getComponentWithFormattingCodesFrom(String var0, Pattern var1) {
      if (var0 == null) {
         return null;
      } else {
         Matcher var2 = var1.matcher(var0);
         StringBuffer var3 = new StringBuffer();
         Xu var4 = net.badlion.clientcommon.util.ab.bBb();
         Xl var5 = null;
         Xl var6 = net.badlion.clientcommon.util.ab.bBa();

         while (var2.find()) {
            String var7 = var2.group();
            WY var8 = fromFormattingCode(var7.charAt(1));
            var2.appendReplacement(var3, "");
            if (var3.length() != 0) {
               Xl var9 = net.badlion.clientcommon.util.ab.mp(var3.toString());
               var9.c(var4.ajK());
               var6.s(var9);
               var5 = var9;
               var3.setLength(0);
            }

            if (var8 != null && var8.ordinal() < OBFUSCATED.ordinal()) {
               var4 = net.badlion.clientcommon.util.ab.bBb();
            }

            if (var8 != null) {
               switch (var8) {
                  case STRIKETHROUGH:
                     var4 = var4.ew(true);
                     break;
                  case ITALIC:
                     var4 = var4.es(true);
                     break;
                  case OBFUSCATED:
                     var4 = var4.ev(true);
                     break;
                  case BOLD:
                     var4 = var4.et(true);
                     break;
                  case UNDERLINE:
                     var4 = var4.eu(true);
                     break;
                  case RESET:
                     var4 = net.badlion.clientcommon.util.ab.bBc();
                     break;
                  default:
                     var4 = var4.f(var8);
               }
            }
         }

         var2.appendTail(var3);
         if (var3.length() != 0) {
            Xl var10 = net.badlion.clientcommon.util.ab.mp(var3.toString());
            var10.c(var4);
            if (var5 != null) {
               var6.s(var10);
            } else {
               var6 = var10;
            }
         }

         return var6;
      }
   }

   public static WY getValueByName(String var0) {
      return var0 == null ? null : nameMapping.get(func_175745_c(var0));
   }

   public static WY getValueByColor(int var0) {
      return colorMapping.get(var0);
   }

   public static WY getValueByCode(char var0) {
      var0 = Character.toLowerCase(var0);
      if (var0 == 'r') {
         return RESET;
      } else {
         int var1 = ((var0 - '/' >> 31) + 1 + ~(var0 - ':' >> 31)) * 48
            + ((var0 - '`' >> 31) + 1 + ~(var0 - 'g' >> 31)) * 87
            + ((var0 - 'j' >> 31) + 1 + ~(var0 - 'p' >> 31)) * 91
            + ((var0 - 'q' >> 31) + 1 + ~(var0 - 's' >> 31)) * 94;
         int var2 = var0 - var1;
         return var2 >= 0 && var2 < codeMapping.length ? codeMapping[var2] : null;
      }
   }

   public static WY func_175744_a(int var0) {
      if (var0 < 0) {
         return RESET;
      } else {
         for (WY var4 : values()) {
            if (var4.getColorIndex() == var0) {
               return var4;
            }
         }

         return null;
      }
   }

   public static Collection<String> getValidValues(boolean var0, boolean var1) {
      ArrayList var2 = Lists.newArrayList();

      for (WY var6 : values()) {
         if ((!var6.isColor() || var0) && (!var6.isFancyStyling() || var1)) {
            var2.add(var6.getFriendlyName());
         }
      }

      return var2;
   }

   public static String stripColorCodesIncludingInvalid(String var0) {
      return var0 == null ? null : formattingCodePatternIncludingInvalid.matcher(var0).replaceAll("");
   }

   public static int countColorCodesUntilUnformattedCursor(String var0, int var1) {
      int var2 = 0;
      int var3 = 0;
      int var4 = 0;

      for (int var5 = var0.length(); var4 < var5; var4++) {
         if (var0.charAt(var4) == 167) {
            if (var4 + 1 < var0.length()) {
               var4++;
               var3++;
            }
         } else {
            if (var2 >= var1) {
               break;
            }

            var2++;
         }
      }

      return var3;
   }

   public static WY[] getColorValues() {
      return colorValues;
   }

   public static WY fromFormattingCode(char var0) {
      var0 = Character.toLowerCase(var0);

      for (WY var4 : values()) {
         if (var4.formattingCode == var0) {
            return var4;
         }
      }

      return null;
   }

   public static String getLastColors(String var0) {
      StringBuilder var1 = new StringBuilder();
      int var2 = var0.length();

      for (int var3 = var2 - 1; var3 > -1; var3--) {
         char var4 = var0.charAt(var3);
         if (var4 == 167 && var3 < var2 - 1) {
            char var5 = var0.charAt(var3 + 1);
            WY var6 = getValueByCode(var5);
            if (var6 != null) {
               var1.insert(0, var6);
               if (var6.isColor() || var6.equals(RESET)) {
                  break;
               }
            }
         }
      }

      return var1.toString();
   }

   public static List<Xl> transformToComponents(List<String> var0) {
      return Lists.transform(var0, COMPONENT_TRANSFORM);
   }

   public static List<Xl> convertToComponents(List<String> var0) {
      return new ArrayList<>(Lists.transform(var0, COMPONENT_TRANSFORM));
   }

   public static WY fromMinecraftEnum(Enum<?> var0) {
      int var1 = var0.ordinal();
      WY[] var2 = values;
      return var1 >= var2.length ? RESET : var2[var1];
   }

   public static <T extends Enum<T>> T toMinecraftEnum(WY var0, T[] var1, T var2) {
      int var3 = var0.ordinal();
      return (T)(var3 >= var1.length ? var2 : var1[var3]);
   }

   public static <T extends Enum<T>> T getNearestMinecraftColor(int var0, T[] var1, T var2) {
      return getNearestColor(var0).toMinecraftEnum((T[])var1, (T)var2);
   }

   public static WY getNearestColor(int var0) {
      try {
         byte var1 = Xd.dH(var0);
         return values[var1];
      } catch (Throwable var2) {
         LOGGER.warn("Could not guess color for {}", var0, var2);
         return WHITE;
      }
   }

   public int getColorIndex() {
      return this.colorIndex;
   }

   public char getCode() {
      return this.formattingCode;
   }

   public boolean isFancyStyling() {
      return this.fancyStyling;
   }

   public boolean isColor() {
      return !this.fancyStyling && this != RESET;
   }

   public String getFriendlyName() {
      return this.name().toLowerCase(Locale.ROOT);
   }

   @Override
   public String toString() {
      return this.controlString;
   }

   public int getColor() {
      return this.color;
   }

   public aCN getModColor() {
      return this.modColor;
   }

   public <T extends Enum<T>> T toMinecraftEnum(T[] var1, T var2) {
      return toMinecraftEnum(this, (T[])var1, (T)var2);
   }

   static {
      for (WY var3 : values) {
         nameMapping.put(func_175745_c(var3.name), var3);
         char var5 = var3.formattingCode;
         int var4;
         if ('0' <= var5 && var5 <= '9') {
            var4 = var5 - '0';
         } else if ('a' <= var5 && var5 <= 'f') {
            var4 = var5 - 'a' + 10;
         } else {
            if ('k' > var5 || var5 > 'o') {
               continue;
            }

            var4 = var5 - 'k' + 16;
         }

         codeMapping[var4] = var3;
         colorMapping.put(var3.color, var3);
      }
   }
}
