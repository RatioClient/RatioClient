package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aHk {
   private static final Logger LOGGER = LogManager.getLogger(aHk.class);

   public aHn lJ(String var1) {
      InputStream var2 = net.badlion.clientcommon.util.x.getResourceAsStream(var1);
      if (var2 == null) {
         LOGGER.error("Failed loading animation model for the following location: " + var1);
         return null;
      } else {
         BufferedReader var3 = net.badlion.clientcommon.util.x.j(var2);

         try {
            int var5 = 0;
            int var6 = 0;
            int var7 = 0;
            int var8 = 0;
            ArrayList var9 = new ArrayList();
            ArrayList var10 = new ArrayList();
            ArrayList var11 = new ArrayList();
            ArrayList var12 = new ArrayList();

            label206:
            while (true) {
               try {
                  String var4 = var3.readLine();
                  if (var4 != null) {
                     if (var4.isEmpty() || var4.startsWith("commandline") || var4.startsWith("}")) {
                        continue;
                     }

                     if (var4.startsWith("MD5Version")) {
                        if (Integer.parseInt(var4.split("\\s+")[1]) != 10) {
                           System.out.println("Incorrect MD5Version used");
                        }
                     } else if (var4.startsWith("numFrames")) {
                        var5 = Integer.parseInt(var4.split("\\s+")[1]);
                     } else if (var4.startsWith("numJoints")) {
                        var6 = Integer.parseInt(var4.split("\\s+")[1]);
                     } else if (var4.startsWith("frameRate")) {
                        var8 = Integer.parseInt(var4.split("\\s+")[1]);
                     } else if (var4.startsWith("numAnimatedComponents")) {
                        var7 = Integer.parseInt(var4.split("\\s+")[1]);
                     } else if (var4.startsWith("hierarchy {")) {
                        int var30 = 0;

                        while (true) {
                           if (var30 >= var6) {
                              continue label206;
                           }

                           var4 = var3.readLine();
                           var9.add(new aHn.d(var4));
                           var30++;
                        }
                     } else if (var4.startsWith("bounds {")) {
                        int var31 = 0;

                        while (true) {
                           if (var31 >= var5) {
                              continue label206;
                           }

                           var4 = var3.readLine();
                           var10.add(new aHn.b(var4));
                           var31++;
                        }
                     } else if (var4.startsWith("baseframe {")) {
                        int var32 = 0;

                        while (true) {
                           if (var32 >= var6) {
                              continue label206;
                           }

                           var4 = var3.readLine();
                           var11.add(new aHn.a(var4));
                           var32++;
                        }
                     } else if (var4.startsWith("frame ")) {
                        ArrayList var33 = new ArrayList();

                        while (var33.size() != var7) {
                           var4 = var3.readLine();

                           for (String var17 : var4.split("\\s+")) {
                              try {
                                 var33.add(Float.parseFloat(var17));
                              } catch (NumberFormatException var23) {
                              }
                           }
                        }

                        var12.add(new aHn.c(var33));
                        if (var12.size() == var5) {
                           return new aHn(var5, var6, var8, var7, var9, var10, var11, var12);
                        }
                     }
                     continue;
                  }
               } catch (Exception var24) {
                  LOGGER.error("Unable to parse MD5 animation model from files " + var1);
                  var24.printStackTrace();
                  return null;
               }

               LOGGER.error("Unable to parse MD5 animation model from file " + var1);
               return null;
            }
         } finally {
            net.badlion.clientcommon.util.x.M(var2);
         }
      }
   }
}
