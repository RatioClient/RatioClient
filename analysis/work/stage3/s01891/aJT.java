package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aJT implements aKg<aJR> {
   private static final Logger LOGGER = LogManager.getLogger(aJT.class);
   private static final Pattern cKf = Pattern.compile("[\\w\\.]");
   private static final Pattern cKg = Pattern.compile("[a-zA-Z]");

   @Override
   public List<aJR> mI(String var1) {
      ArrayList var2 = new ArrayList();
      String var3 = null;
      int var4 = 0;

      while (var4 < var1.length()) {
         char var5 = var1.charAt(var4);
         if (!Character.isWhitespace(var5)) {
            int var6 = var4 + 1;
            byte var7 = 32;

            while (var6 < var1.length() && Character.isWhitespace(var13 = var1.charAt(var6))) {
               var6++;
            }

            aJR var9 = var2.isEmpty() ? null : (aJR)var2.get(var2.size() - 1);
            aJR var8;
            switch (var5) {
               case '!':
                  if (var13 == '=') {
                     var8 = new aJR("!=", aJR.a.OPERATOR);
                     var6++;
                     if (var9 != null) {
                        this.a(var1, var4, var6, var9);
                     }
                  } else {
                     aJR var10;
                     try {
                        var10 = this.J(var1, var6);
                     } catch (Exception var12) {
                        var10 = null;
                     }

                     if (var10 != null && var10.bDG() != aJR.a.IDENTIFIER && var1.charAt(var6) != '(') {
                        throw aKi.b(var1, var4, "Invalid token, expected a '(' or an identifier after '!'");
                     }

                     var8 = new aJR('!', aJR.a.INVERT);
                  }
                  break;
               case '%':
               case '*':
               case '/':
                  this.a(var1, var4, var4, var9);
                  var8 = new aJR(var5, aJR.a.OPERATOR);
                  break;
               case '&':
                  if (var13 != '&') {
                     throw aKi.b(var1, var4, "Invalid token, expected '&&'");
                  }

                  var8 = new aJR("&&", aJR.a.OPERATOR);
                  this.a(var1, var4, ++var6, var9);
                  break;
               case '(':
                  if (var3 != null && var3.contains(".")) {
                     throw aKi.b(var1, var4, "Invalid token");
                  }

                  if (var9 != null && (var9.bDG() == aJR.a.CLOSE_PARENTHESIS || var9.bDG() == aJR.a.NUMBER)) {
                     throw aKi.b(var1, var4, "Unexpected token");
                  }

                  var8 = new aJR(var5, aJR.a.OPEN_PARENTHESIS);
                  break;
               case ')':
                  if (var9 != null
                     && (
                        var9.bDG() == aJR.a.OPEN_PARENTHESIS
                           || var9.bDG() == aJR.a.COMMA
                           || var9.bDG() == aJR.a.OPERATOR
                           || var9.bDG() == aJR.a.NEGATE
                           || var9.bDG() == aJR.a.INVERT
                     )) {
                     throw aKi.b(var1, var4, "Unexpected token");
                  }

                  var8 = new aJR(var5, aJR.a.CLOSE_PARENTHESIS);
                  break;
               case '+':
               case '-':
                  if (var9 == null) {
                     if (var5 == '-') {
                        var8 = new aJR(var5, aJR.a.NEGATE);
                     } else {
                        var8 = null;
                     }
                  } else if (var9.bDG() == aJR.a.NUMBER || var9.bDG() == aJR.a.IDENTIFIER || var9.bDG() == aJR.a.CLOSE_PARENTHESIS) {
                     var8 = new aJR(var5, aJR.a.OPERATOR);
                  } else if (var5 == '-') {
                     var8 = new aJR(var5, aJR.a.NEGATE);
                  } else {
                     var8 = null;
                  }
                  break;
               case ',':
                  this.a(var1, var4, var4, var9);
                  var8 = new aJR(var5, aJR.a.COMMA);
                  break;
               case '<':
               case '>':
                  if (var13 == '=') {
                     var8 = new aJR(var5 + "=", aJR.a.OPERATOR);
                     var6++;
                  } else {
                     var8 = new aJR(var5, aJR.a.OPERATOR);
                  }

                  this.a(var1, var4, var6, var9);
                  break;
               case '=':
                  if (var13 != '=') {
                     throw aKi.b(var1, var4, "Invalid token, expected '=='");
                  }

                  var8 = new aJR("==", aJR.a.OPERATOR);
                  this.a(var1, var4, ++var6, var9);
                  break;
               case '|':
                  if (var13 != '|') {
                     throw aKi.b(var1, var4, "Invalid token, expected '||'");
                  }

                  var8 = new aJR("||", aJR.a.OPERATOR);
                  this.a(var1, var4, ++var6, var9);
                  break;
               default:
                  var8 = this.J(var1, var4);
                  if (var8 == null) {
                     throw aKi.b(var1, var4, "Invalid identifier/number");
                  }

                  var6 += var8.getValue().length() - 1;
                  boolean var11 = var9 == null
                     || var9.bDG() == aJR.a.OPERATOR
                     || var9.bDG() == aJR.a.OPEN_PARENTHESIS
                     || var9.bDG() == aJR.a.COMMA
                     || var8.bDG() == aJR.a.IDENTIFIER && var9.bDG() == aJR.a.INVERT
                     || var8.bDG() == aJR.a.NUMBER && var9.bDG() == aJR.a.NEGATE;
                  if (!var11) {
                     throw aKi.a(var1, var4, var6, "Unexpected identifier/number");
                  }
            }

            if (var8 != null) {
               var3 = var8.bDG() != aJR.a.IDENTIFIER ? null : var8.getValue();
               var2.add(var8);
            } else {
               LOGGER.warn("Skipping token '{}' at index {} in '{}'", var5, var4, var1);
            }

            var4 = var6;
         } else {
            var4++;
         }
      }

      return var2;
   }

   private void a(String var1, int var2, int var3, aJR var4) {
      if (var4 == null || var4.bDG() != aJR.a.NUMBER && var4.bDG() != aJR.a.IDENTIFIER && var4.bDG() != aJR.a.CLOSE_PARENTHESIS) {
         throw aKi.a(var1, var2, var3, "Unexpected token");
      }
   }

   private aJR J(String var1, int var2) {
      boolean var3 = false;
      String var4 = this.K(var1, var2);
      if (var4 == null) {
         var4 = this.L(var1, var2);
         var3 = true;
      }

      return var4 == null ? null : new aJR(var4, var3 ? aJR.a.IDENTIFIER : aJR.a.NUMBER);
   }

   private String K(String var1, int var2) {
      StringBuilder var3 = new StringBuilder();
      boolean var4 = false;
      int var5 = var2;

      while (true) {
         char var6;
         label39: {
            if (var5 < var1.length()) {
               var6 = var1.charAt(var5);
               if (!Character.isWhitespace(var6)) {
                  if (var6 == '.') {
                     if (var4 || var5 == var2) {
                        throw aKi.a(var1, var2, var5, "Invalid token");
                     }

                     var4 = true;
                     break label39;
                  }

                  if (Character.isDigit(var6)) {
                     break label39;
                  }
               }
            }

            if (var3.length() == 0) {
               return null;
            }

            return var3.toString();
         }

         var3.append(var6);
         var5++;
      }
   }

   private String L(String var1, int var2) {
      StringBuilder var3 = new StringBuilder();

      for (int var4 = var2; var4 < var1.length(); var4++) {
         char var5 = var1.charAt(var4);
         String var6 = String.valueOf(var5);
         if (var4 == var2 && !cKg.matcher(var6).matches()) {
            throw aKi.a(var1, var2, var4, "Invalid identifier token");
         }

         if (var4 != var2 && !cKf.matcher(var6).matches()) {
            break;
         }

         var3.append(var5);
      }

      return var3.length() == 0 ? null : var3.toString();
   }
}
