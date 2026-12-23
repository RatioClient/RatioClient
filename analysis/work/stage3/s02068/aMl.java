package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;

public class aMl {
   private final Pattern pattern;
   private final String value;
   private final boolean cQm;

   public aMl(String var1) {
      this.cQm = var1.startsWith("!");
      if (this.cQm) {
         var1 = var1.substring(1);
      }

      String var2 = null;
      boolean var3 = false;
      if (var1.startsWith("pattern:") || var1.startsWith("ipattern:")) {
         var3 = var1.startsWith("ipattern:");
         var2 = var1.substring(var1.indexOf(":") + 1);
         var2 = var2.replace("*", ".*");
         var2 = var2.replace("?", ".*");
      } else if (var1.startsWith("regex:") || var1.startsWith("iregex:")) {
         var3 = var1.startsWith("iregex:");
         var2 = var1.substring(var1.indexOf(":") + 1);
      }

      this.pattern = var2 == null ? null : Pattern.compile(var2, var3 ? 2 : 0);
      this.value = var2 == null ? var1 : null;
   }

   public boolean matches(String var1) {
      if (var1 == null) {
         return false;
      } else {
         boolean var2 = this.value == null ? this.pattern.matcher(var1).matches() : this.value.equals(var1);
         return var2 ^ this.cQm;
      }
   }
}
