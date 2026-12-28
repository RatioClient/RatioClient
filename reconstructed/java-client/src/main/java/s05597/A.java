package net.badlion.clientcommon.util;
import mc.*;


import java.util.Locale;
import java.util.Map;
import net.badlion.a.WY;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class A {
   private static final String bCN = "blc/biomecolors.json";
   private static final Logger LOGGER = LogManager.getLogger(A.class);

   static Logger eR() {
      return LOGGER;
   }
   private static Map<String, WY> cDA;

   static Map<String, WY> B(Map<String, WY> var0) {
      cDA = var0;
      return var0;
   }

   public static WY mm(String var0) {
      if (cDA == null) {
         bAA();
      }

      if (cDA == null) {
         return WY.WHITE;
      } else {
         var0 = var0.toLowerCase(Locale.ROOT).replace(" ", "_");
         return cDA.get(var0);
      }
   }

   private static void bAA() {
      t.c("https://assets.badlion.net/mods/biomecolors.json", new B());
   }
}
