package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.base.Strings;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aBP;
import net.badlion.a.db;
import org.apache.commons.lang3.mutable.MutableInt;

public class bB {
   private static Map<Integer, MutableInt> cHI = new HashMap<>();
   private static Map<Integer, MutableInt> cHJ = new HashMap<>();
   public static int cHK = 0;

   @aBP
   public static void renderDebugListLeft(List<String> var0) {
      renderDebugListLeft(var0, true);
   }

   @aBP
   public static void renderDebugListLeft(List<String> var0, boolean var1) {
      if (!var0.isEmpty()) {
         int var2 = var0.size() - 1;
         if (((String)var0.get(var2)).startsWith("Skins Loaded: ")) {
            var0.remove(var2);
         }

         var0.add("Skins Loaded: " + cHK);
      }

      for (int var8 = 0; var8 < var0.size(); var8++) {
         String var3 = (String)var0.get(var8);
         if (!Strings.isNullOrEmpty(var3)) {
            int var4 = db.minecraft.UO().abU();
            int var5 = db.minecraft.UO().cq(var3);
            int var6 = 2 + var4 * var8;
            if (db.jn.Mm()) {
               if (var1) {
                  db.iY.f(1, var6 - 1, 2 + var5 + 1, var6 + var4 - 1, -1873784752);
               }

               MutableInt var7;
               if (cHI.containsKey(var8)) {
                  var7 = cHI.get(var8);
               } else {
                  var7 = new MutableInt(-1);
                  cHI.put(var8, var7);
               }

               db.jn.a(bk.b.F3_MENU, var7, var3, 2, var6, -2039584, false);
            } else {
               if (var1) {
                  db.iY.f(1, var6 - 1, 2 + var5 + 1, var6 + var4 - 1, -1873784752);
               }

               db.minecraft.UO().c(var3, 2.0F, var6, 14737632, false);
            }
         }
      }
   }

   @aBP
   public static void renderDebugListRight(List<String> var0, int var1) {
      renderDebugListRight(var0, var1, true);
   }

   @aBP
   public static void renderDebugListRight(List<String> var0, int var1, boolean var2) {
      for (int var3 = 0; var3 < var0.size(); var3++) {
         String var4 = (String)var0.get(var3);
         if (!Strings.isNullOrEmpty(var4)) {
            int var5 = db.minecraft.UO().abU();
            int var6 = db.minecraft.UO().cq(var4);
            int var7 = var1 - 2 - var6;
            int var8 = 2 + var5 * var3;
            if (db.jn.Mm()) {
               if (var2) {
                  db.iY.f(var7 - 1, var8 - 1, var7 + var6 + 1, var8 + var5 - 1, -1873784752);
               }

               MutableInt var9;
               if (cHJ.containsKey(var3)) {
                  var9 = cHJ.get(var3);
               } else {
                  var9 = new MutableInt(-1);
                  cHJ.put(var3, var9);
               }

               db.jn.a(bk.b.F3_MENU, var9, var4, var7, var8, -2039584, false);
            } else {
               if (var2) {
                  db.iY.f(var7 - 1, var8 - 1, var7 + var6 + 1, var8 + var5 - 1, -1873784752);
               }

               db.minecraft.UO().c(var4, var7, var8, 14737632, false);
            }
         }
      }
   }
}
