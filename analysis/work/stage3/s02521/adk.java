package net.badlion.a;
import mc.*;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@aBN
public class adk {
   private final Matcher matcher;

   public adk(Pattern var1, String var2) {
      this.matcher = var1.matcher(var2);
   }

   public boolean matches() {
      return this.matcher.matches();
   }

   public int getInt(String var1) {
      try {
         return Integer.parseInt(this.getString(var1));
      } catch (NumberFormatException var3) {
         throw new IllegalArgumentException("Group " + var1 + " is not of type int.");
      }
   }

   public String getString(String var1) {
      return this.matcher.group(var1);
   }
}
