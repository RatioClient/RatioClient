package net.optifine.player;
import mc.*;

import java.awt.Graphics;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.io.File;
import java.util.regex.Pattern;

public class CapeUtils {
   private static final Pattern PATTERN_USERNAME = Pattern.compile("[a-zA-Z0-9_]+");

   public static void downloadCape(bet var0) {
      String var1 = var0.getNameClear();
      if (var0.aK().version() == 4 && var1 != null && !var1.isEmpty() && !var1.contains("\u0000") && PATTERN_USERNAME.matcher(var1).matches()) {
         String var2 = "https://forward-of.badlion.net/capes/" + var1 + ".png";
         jy var3 = new jy("capeof/" + var1);
         bmj var4 = ave.A().P();
         bmk var5 = var4.b(var3);
         if (var5 != null && var5 instanceof bma) {
            bma var6 = (bma)var5;
            if (var6.imageFound != null) {
               if (var6.imageFound) {
                  var0.setLocationOfCape(var3);
                  if (var6.getImageBuffer() instanceof CapeImageBuffer) {
                     CapeImageBuffer var9 = (CapeImageBuffer)var6.getImageBuffer();
                     var0.setElytraOfCape(var9.isElytraOfCape());
                  }
               }

               return;
            }
         }

         CapeImageBuffer var8 = new CapeImageBuffer(var0, var3);
         bma var7 = new bma((File)null, var2, (jy)null, var8);
         var7.pipeline = true;
         var4.a(var3, var7);
      }
   }

   public static BufferedImage parseCape(BufferedImage var0) {
      byte var1 = 64;
      byte var2 = 32;
      int var3 = var0.getWidth();

      for (int var4 = var0.getHeight(); var1 < var3 || var2 < var4; var2 *= 2) {
         var1 *= 2;
      }

      BufferedImage var6 = new BufferedImage(var1, var2, 2);
      Graphics var5 = var6.getGraphics();
      var5.drawImage(var0, 0, 0, (ImageObserver)null);
      var5.dispose();
      return var6;
   }

   public static boolean isElytraCape(BufferedImage var0, BufferedImage var1) {
      return var0.getWidth() > var1.getHeight();
   }

   public static void reloadCape(bet var0) {
      String var1 = var0.getNameClear();
      jy var2 = new jy("capeof/" + var1);
      bmj var3 = Config.getTextureManager();
      bmk var4 = var3.b(var2);
      if (var4 instanceof bme) {
         bme var5 = (bme)var4;
         var5.c();
         var3.c(var2);
      }

      var0.setLocationOfCape((jy)null);
      var0.setElytraOfCape(false);
      downloadCape(var0);
   }
}
