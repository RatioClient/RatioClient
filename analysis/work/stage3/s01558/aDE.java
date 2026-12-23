package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.util.ArrayList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2f;
import org.joml.Vector3f;

public class aDE {
   private static final Logger LOGGER = LogManager.getLogger(aDE.class);

   private aDE() {
   }

   private static Vector2f r(String var0, boolean var1) {
      String[] var2 = var0.split(" ");
      float var3 = Float.parseFloat(var2[1]);
      float var4 = Float.parseFloat(var2[2]);
      return new Vector2f(var3, var1 ? 1.0F - var4 : var4);
   }

   private static Vector3f lC(String var0) {
      String[] var1 = var0.split(" ");
      float var2 = Float.parseFloat(var1[1]);
      float var3 = Float.parseFloat(var1[2]);
      float var4 = Float.parseFloat(var1[3]);
      return new Vector3f(var2, var3, var4);
   }

   private static Vector3f lD(String var0) {
      String[] var1 = var0.split(" ");
      float var2 = Float.parseFloat(var1[1]);
      float var3 = Float.parseFloat(var1[2]);
      float var4 = Float.parseFloat(var1[3]);
      return new Vector3f(var2, var3, var4);
   }

   private static aEB a(boolean var0, boolean var1, String var2) {
      String[] var3 = var2.split(" ");
      int[] var4 = new int[]{Integer.parseInt(var3[1].split("/")[0]), Integer.parseInt(var3[2].split("/")[0]), Integer.parseInt(var3[3].split("/")[0])};
      if (var1) {
         int[] var7 = new int[]{Integer.parseInt(var3[1].split("/")[1]), Integer.parseInt(var3[2].split("/")[1]), Integer.parseInt(var3[3].split("/")[1]), 0};
         int[] var6 = new int[]{Integer.parseInt(var3[1].split("/")[2]), Integer.parseInt(var3[2].split("/")[2]), Integer.parseInt(var3[3].split("/")[2]), 0};
         return new aEB(var4, var6, var7, null);
      } else if (var0) {
         int[] var5 = new int[]{Integer.parseInt(var3[1].split("/")[2]), Integer.parseInt(var3[2].split("/")[2]), Integer.parseInt(var3[3].split("/")[2]), 0};
         return new aEB(var4, var5);
      } else {
         return new aEB(var4);
      }
   }

   public static aED e(WJ var0, boolean var1) {
      WI var2 = db.minecraft.UN().o(var0);
      if (var2 == null) {
         LOGGER.error("Unable to load model: {}", var0.ais());
         return null;
      } else {
         try (BufferedReader var3 = net.badlion.clientcommon.util.x.j(var2.getInputStream())) {
            ArrayList var5 = new ArrayList();
            ArrayList var6 = new ArrayList();
            ArrayList var7 = new ArrayList();
            ArrayList var8 = new ArrayList();

            String var9;
            while ((var9 = var3.readLine()) != null) {
               if (!var9.isEmpty() && var9.charAt(0) != '#') {
                  String[] var10 = var9.split(" ");
                  String var11 = var10[0];
                  switch (var11) {
                     case "v":
                        var5.add(lC(var9));
                        break;
                     case "vn":
                        var7.add(lD(var9));
                        break;
                     case "f":
                        var8.add(a(!var7.isEmpty(), !var6.isEmpty(), var9));
                        break;
                     case "vt":
                        var6.add(r(var9, var1));
                     case "o":
                  }
               }
            }

            return new aED(var5, var6, var7, var8);
         } catch (Exception var24) {
            LOGGER.catching(var24);
            return null;
         }
      }
   }
}
