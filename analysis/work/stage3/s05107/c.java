package net.badlion.clientcommon.hooks;
import mc.*;

import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import net.badlion.a.Xk;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.render.aQ;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.W;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class c {
   public static final Map<Vector3ic, Set<Xk>> aoz = new ConcurrentHashMap<>();

   public static int a(Xk var0, String var1, String var2) {
      aQ var3 = db.getInstance().getWrapper().getActiveModProfile().getHeightLimitBlockOverlay();
      int var4 = var3.bez();
      if (var4 == -1) {
         return -1;
      } else {
         int var5 = var3.beB();
         int var6 = var4 - var5 - 2;
         if (var0.getY() - 1 < var6) {
            return -1;
         } else {
            U var7 = new U();
            float var8 = (var0.getY() - var6) / (var5 + 1.0F);
            if (var0.getY() >= var4) {
               return -1;
            } else {
               float[] var9 = null;
               if (var3.beC()) {
                  if (!var2.contains("clay") && !var2.contains("terracotta")) {
                     return -1;
                  }

                  if (var1.equals("red")) {
                     var9 = var3.beG();
                  } else {
                     if (!var1.equals("blue")) {
                        return -1;
                     }

                     var9 = var3.beH();
                  }
               } else if (var3.beD()) {
                  if (!cG(var2)) {
                     return -1;
                  }

                  var9 = var3.kz(var1);
               } else if (var3.beF()) {
                  if (!cG(var2)) {
                     return -1;
                  }

                  var9 = var3.beI();
               } else if (var3.beR()) {
                  if (!cG(var2)) {
                     return -1;
                  }

                  var9 = var3.beJ();
               }

               if (var0.getY() == var4 - 1) {
                  Vector3i var10 = new Vector3i(var0.getX() >> 4, var0.getY() / 16, var0.getZ() >> 4);
                  Set var11 = aoz.get(var10);
                  if (var11 == null) {
                     var11 = Collections.newSetFromMap(new ConcurrentHashMap());
                     aoz.put(var10, var11);
                  }

                  var11.add(var0);
               }

               if (var9 != null) {
                  var7.fromHSB(var9[0], var8 * var9[1], var9[2]);
               }

               return W.c(var7);
            }
         }
      }
   }

   private static boolean cG(String var0) {
      return var0.contains("planks")
         || var0.contains("log")
         || var0.contains("end_stone")
         || var0.contains("glass")
         || var0.contains("obsidian")
         || var0.contains("wool")
         || var0.contains("ladders");
   }
}
