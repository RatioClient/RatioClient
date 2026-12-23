package net.badlion.a;
import mc.*;

public class aKi extends Exception {
   public static aKi a(String var0, int var1, int var2, String var3) {
      if (var1 == var2) {
         var2++;
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(var0).append("\n");

      for (int var5 = 0; var5 < var1; var5++) {
         var4.append(" ");
      }

      for (int var6 = 0; var6 < var2 - var1; var6++) {
         var4.append("^");
      }

      var4.append("\n");

      for (int var7 = 0; var7 < var1; var7++) {
         var4.append(" ");
      }

      var4.append(var3);
      return new aKi(var4.toString());
   }

   public static aKi b(String var0, int var1, String var2) {
      return a(var0, var1, var1 + 1, var2);
   }

   private aKi(String var1) {
      super("\n" + var1);
   }
}
