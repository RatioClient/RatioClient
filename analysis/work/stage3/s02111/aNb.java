package net.badlion.a;
import mc.*;

public class aNb implements aNe {
   private static final aJN cSc = new aJN();

   @Override
   public void a(int var1, aMW var2) {
      String var3 = var2.cRW[0];
      boolean var4;
      if (!"ifdef".equals(var3) && !"ifndef".equals(var3)) {
         if (!"if".equals(var3)) {
            return;
         }

         var4 = this.a(var2.cRV, var2);
      } else {
         String var5 = var2.cRW[1];
         var4 = var2.cRZ.containsKey(var5) ^ "ifndef".equals(var3);
      }

      this.a(var2, var1, var4);
   }

   private void a(aMW var1, int var2, boolean var3) {
      int var4 = this.a(var2, var1, false);
      String var5 = var1.cRU.get(var4).trim();
      if (var5.startsWith("#endif")) {
         if (!var3) {
            for (int var12 = var2; var12 <= var4; var12++) {
               var1.cRU.k(var12, null);
            }
         } else {
            var1.cRU.k(var2, null);
            var1.cRU.k(var4, null);
         }
      } else {
         boolean var6 = var5.startsWith("#elif");
         if (var6 || var5.startsWith("#else")) {
            int var7 = var4;
            var4 = this.a(var4, var1, !var6);
            String var8 = var1.cRU.get(var4).trim();
            if (var3) {
               for (int var13 = var4; var13 <= var4; var13++) {
                  var1.cRU.k(var13, null);
               }

               var1.cRU.k(var2, null);
            } else {
               for (int var9 = var2; var9 <= var7; var9++) {
                  var1.cRU.k(var9, null);
               }

               var1.cRU.k(var4, null);
            }

            if (var6 && !var8.startsWith("#endif")) {
               if (!var3) {
                  var3 = this.a(var5, var1);
               } else {
                  var3 = false;
               }

               this.a(var1, var4, var3);
            }
         }
      }
   }

   private int a(int var1, aMW var2, boolean var3) {
      int var4 = 1;

      for (int var5 = var1 + 1; var5 < var2.cRU.size(); var5++) {
         String var6 = var2.cRU.get(var5);
         if (var6 != null) {
            var6 = var6.trim();
            int var7 = var6.indexOf(" ");
            if (var7 != -1) {
               var6 = var6.substring(0, var7);
            }

            if (var6.startsWith("#if")) {
               var4++;
            } else if ("#endif".equals(var6) || !var3 && ("#else".equals(var6) || "#elif".equals(var6))) {
               if (--var4 == -1) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("\n");
                  var8.append("Invalid #endif directive:");
                  var8.append("\n");
                  if (var5 != 0) {
                     String var9 = var2.cRU.get(var5 - 1);
                     if (var9 == null) {
                        var9 = "";
                     }

                     var8.append("Line ").append(var5).append(": ").append(var9).append("\n");
                  }

                  var8.append("Line ").append(var5 + 1).append(": ").append(var2.cRU.get(var5)).append(" <-- Here").append("\n");
                  if (var5 != var2.cRU.size() - 1) {
                     String var11 = var2.cRU.get(var5 + 1);
                     if (var11 == null) {
                        var11 = "";
                     }

                     var8.append("Line ").append(var5 + 2).append(": ").append(var11).append("\n");
                  }

                  throw new aMX(var2, var8.toString());
               }

               if (var4 == 0) {
                  return var5;
               }
            }
         }
      }

      throw new aMX(var2, "No valid matching #endif found");
   }

   private boolean a(String var1, aMW var2) {
      String var3 = var1.replaceAll("\\s+", " ").trim();
      var3 = var3.substring(var3.indexOf(" ")).trim();
      int var4 = var3.indexOf("//");
      if (var4 != -1) {
         var3 = var3.substring(0, var4);
      }

      StringBuilder var5 = new StringBuilder();
      boolean var6 = false;

      for (String var10 : var3.split("\\s+")) {
         if (var6) {
            var6 = false;
            var10 = var10 + ")";
         } else if (var10.contains("defined")) {
            var10 = var10 + "(";
            var6 = true;
            var5.append(var10);
            continue;
         }

         var5.append(var10).append(" ");
      }

      var3 = var5.toString().trim();

      try {
         aJW var14 = cSc.mK(var3);
         Boolean var15 = new aJO(new aMN(var2)).a(var14).cKa;
         if (var15 == null) {
            throw new aMX(var2, "Expression did not resolve to a boolean '" + var3 + "'");
         } else {
            return var15;
         }
      } catch (aKb | aKf | aKe | aJY | aKi var11) {
         throw new aMX(var2, var11, "Expression '" + var3 + "'");
      }
   }
}
