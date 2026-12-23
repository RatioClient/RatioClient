package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public class aKE {
   private static final String cLc = "assets/minecraft/";
   private static final int cLd = "assets/minecraft/".length();

   @NotNull
   public static String ai(@NotNull String var0, @NotNull String var1) {
      if (var0.startsWith("assets/minecraft/")) {
         return var0.substring(cLd);
      } else if (var0.startsWith("./")) {
         var0 = var0.substring(2);
         if (!var1.endsWith("/")) {
            var1 = var1 + "/";
         }

         return var1 + var0;
      } else {
         if (var0.startsWith("/~")) {
            var0 = var0.substring(1);
         }

         String var2 = "optifine/";
         if (var0.startsWith("~/")) {
            var0 = var0.substring(2);
            return var2 + var0;
         } else {
            return var0.startsWith("/") ? var2 + var0.substring(1) : var0;
         }
      }
   }
}
