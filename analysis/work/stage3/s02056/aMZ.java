package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aMZ {
   private static final Logger LOGGER = LogManager.getLogger(aMZ.class);
   public final Map<String, List<String>> cSb = new HashMap<>();

   public void a(aMW var1) {
      var1.cRO = this;
      this.b(var1);
      this.c(var1);
      aMY var2 = new aMY();
      int var3 = -1;
      if (var1.cRT) {
         var1.cRX = true;
         var3 = new aNa(var1.cRU).jf(0);
      }

      for (int var4 = 0; var4 < var1.cRU.size(); var4++) {
         String var5 = var1.cRU.get(var4);
         if (var5 != null) {
            var5 = var5.trim();
            if (!var1.cRX && var5.startsWith("#version")) {
               var1.cRX = true;
               var3 = new aNa(var1.cRU).jf(var4 + 1);
            } else {
               if (var1.cRS && (var3 == -1 || var4 >= var3)) {
                  try {
                     Pair var6 = var2.a(var5, var1.cRQ);
                     if (var6 != null) {
                        var5 = (String)var6.getA();
                        var1.cRU.k(var4, var5);
                        var1.a((aMR)var6.getB());
                     }
                  } catch (Exception var7) {
                     LOGGER.warn(String.format("Option parse failed in %s (file %s)", var1.cQd, var1.cRP.getName()), var7);
                  }
               }

               if (var5.startsWith("#")) {
                  this.a(var5, var4, var1);
               }
            }
         }
      }

      var1.cRU.bGS();
   }

   public void b(aMW var1) {
      aMV var2 = var1.cRU;
      boolean var3 = false;
      String var4 = null;

      for (int var5 = 0; var5 < var2.size(); var5++) {
         String var6 = var2.get(var5);
         if (var6 != null) {
            var6 = var6.trim();
            if (var6.startsWith("/*")) {
               int var7 = var6.indexOf("DRAWBUFFERS:");
               if (var7 == -1) {
                  var7 = var6.indexOf("RENDERTARGETS:");
               }

               if (var7 != -1 && var6.indexOf("*/") > var7) {
                  continue;
               }
            }

            if (!var3) {
               String var14 = var6;
               if (var6.startsWith("//")) {
                  continue;
               }

               int var8 = var6.indexOf("//");
               if (var8 != -1) {
                  var14 = var6.substring(0, var8);
               }

               int var9;
               while ((var9 = var14.indexOf("*/")) != -1) {
                  int var10 = var14.indexOf("/*");
                  if (var10 == -1 || var10 > var9) {
                     throw new aMX(var1, String.format("Invalid comment line '%s'", var2.get(var5)));
                  }

                  if (var9 + 2 >= var14.length()) {
                     break;
                  }

                  var14 = var14.substring(var9 + 2);
               }
            }

            if (var3) {
               int var15 = var6.indexOf("*/");
               if (var15 != -1) {
                  var3 = false;
                  var6 = var6.substring(var15 + 2);
                  var2.k(var5, var6);
               } else {
                  var2.remove(var5);
               }
            } else if (!var6.startsWith("//")) {
               int var16;
               while ((var16 = var6.indexOf("/*")) != -1) {
                  int var17 = var6.indexOf("//");
                  if (var17 != -1 && var16 > var17) {
                     break;
                  }

                  int var18 = var6.indexOf("*/");
                  if (var18 == -1) {
                     var3 = true;
                     var4 = var2.get(var5);
                     var6 = var6.substring(0, var16);
                     break;
                  }

                  String var19 = var6.substring(0, var16);
                  String var11 = var6.substring(var18 + 2);
                  var6 = var19 + var11;
               }

               var2.k(var5, var6);
            }
         }
      }

      if (var3) {
         throw new aMX(var1, String.format("Unescaped comment line '%s'", var4));
      }
   }

   public void c(aMW var1) {
      for (int var2 = 0; var2 < var1.cRU.size(); var2++) {
         String var3 = var1.cRU.get(var2);
         if (var3 != null) {
            var3 = var3.trim();
            if (var3.startsWith("#include ")) {
               this.a(var3, var2, var1);
            }
         }
      }
   }

   private void a(String var1, int var2, aMW var3) {
      var3.cRO = this;
      var1 = var1.substring(1);
      String[] var4 = var1.split("\\s+");
      var3.cRV = var1;
      var3.cRW = var4;
      String var5 = var4[0];
      switch (var5) {
         case "include":
            if (var4.length <= 1) {
               throw new aMX(var3, "Invalid directive: " + var1);
            }

            new aNd().a(var2, var3);
            var3.cRU.remove(var2);
            break;
         case "define":
         case "undef":
            if (var4.length <= 1) {
               throw new aMX(var3, "Invalid directive: " + var1);
            }

            new aNc().a(var2, var3);
            break;
         case "ifdef":
         case "ifndef":
         case "if":
         case "elif":
            if (var4.length <= 1) {
               throw new aMX(var3, "Invalid directive: " + var1);
            }

            new aNb().a(var2, var3);
            break;
         case "else":
         case "endif":
            new aNb().a(var2, var3);
      }
   }
}
