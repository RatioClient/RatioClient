package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Locale;
import org.apache.commons.io.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aHl {
   private static final Logger LOGGER = LogManager.getLogger(aHl.class);

   public aHr lK(String var1) {
      InputStream var2 = net.badlion.clientcommon.util.x.getResourceAsStream(var1);

      try {
         BufferedReader var3 = net.badlion.clientcommon.util.x.j(var2);
         int var5 = 0;
         int var6 = 0;
         String var7 = "";
         ArrayList var8 = new ArrayList();
         ArrayList var9 = new ArrayList();

         label203:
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
                  } else if (var4.startsWith("numJoints")) {
                     var5 = Integer.parseInt(var4.split("\\s+")[1]);
                  } else if (var4.startsWith("numMeshes")) {
                     var6 = Integer.parseInt(var4.split("\\s+")[1]);
                  } else if (var4.startsWith("joints {")) {
                     int var24 = 0;

                     while (true) {
                        if (var24 >= var5) {
                           continue label203;
                        }

                        String var26 = var3.readLine();
                        var9.add(new aHr.a(var26));
                        var24++;
                     }
                  } else if (var4.startsWith("mesh {")) {
                     ArrayList var25 = new ArrayList();
                     ArrayList var27 = new ArrayList();
                     ArrayList var13 = new ArrayList();
                     String var14 = var3.readLine();

                     while (!var14.startsWith("}")) {
                        String[] var10 = var14.split("\\s+");
                        if (var14.isEmpty()) {
                           var14 = var3.readLine();
                        } else {
                           if (var10[1].equals("shader")) {
                              var7 = var10[2].replace("\"", "").toLowerCase(Locale.ROOT);
                           } else if (var10[1].equals("numverts")) {
                              int var15 = Integer.parseInt(var10[2]);

                              for (int var18 = 0; var18 < var15; var18++) {
                                 var14 = var3.readLine();
                                 var25.add(new aHr.d(var14));
                              }
                           } else if (var10[1].equals("numtris")) {
                              int var16 = Integer.parseInt(var10[2]);

                              for (int var31 = 0; var31 < var16; var31++) {
                                 var14 = var3.readLine();
                                 var27.add(new aHr.c(var14));
                              }
                           } else if (var10[1].equals("numweights")) {
                              int var17 = Integer.parseInt(var10[2]);

                              for (int var32 = 0; var32 < var17; var32++) {
                                 var14 = var3.readLine();
                                 var13.add(new aHr.e(var14));
                              }
                           }

                           var14 = var3.readLine();
                        }
                     }

                     var8.add(new aHr.b(var7, var25, var27, var13));
                     if (var8.size() == var6) {
                        return new aHr(var5, var6, var9, var8);
                     }
                  }
                  continue;
               }
            } catch (Exception var22) {
               LOGGER.error("Unable to parse MD5 mesh model from file " + var1);
               var22.printStackTrace();
               return null;
            }

            LOGGER.error("Unable to parse MD5 mesh model from file " + var1);
            return null;
         }
      } finally {
         IOUtils.closeQuietly(var2);
      }
   }
}
