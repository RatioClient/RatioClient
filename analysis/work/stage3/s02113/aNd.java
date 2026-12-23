package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.List;

public class aNd implements aNe {
   @Override
   public void a(int var1, aMW var2) {
      String var3 = var2.cRW[1];
      if (var3.startsWith("\"") && var3.endsWith("\"")) {
         var3 = var3.replace("\"", "").trim();
         if (var3.startsWith("/")) {
            var3 = "shaders" + var3;
         } else {
            String var4 = var2.cQd;
            var4 = var4.substring(0, var4.lastIndexOf("/"));
            var3 = var4 + "/" + var3;
         }

         aMZ var17 = var2.cRO;
         if (var17.cSb.containsKey(var3)) {
            var2.cRU.a(var1 + 1, var17.cSb.get(var3));
         } else if (!var2.cRC.ne(var3)) {
            throw new aMX(var2, "Include file '" + var3 + "' doesn't exist.");
         } else {
            List var5;
            try {
               var5 = var2.cRC.nf(var3);
            } catch (IOException var13) {
               throw new aMX(var2, var13);
            }

            if (var5 == null) {
               throw new aMX(var2, String.format("Read lines null for '%s'", var3));
            } else {
               aMV var6 = var2.cRU;
               String var7 = var2.cQd;
               int var8 = var2.cRY;
               if (var8 >= 10) {
                  throw new aMX(var2, "Include depth exceeded limit (10)");
               } else {
                  try {
                     var2.cRU = new aMV(var5);
                     var2.cQd = var3;
                     var2.cRY++;
                     var17.b(var2);
                     var17.c(var2);
                     var17.cSb.put(var3, var5);
                  } finally {
                     var2.cRU = var6;
                     var2.cQd = var7;
                     var2.cRY = var8;
                  }

                  var2.cRU.a(var1 + 1, var5);
               }
            }
         }
      } else {
         throw new aMX(var2, "Invalid include macro");
      }
   }
}
