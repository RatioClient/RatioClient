package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.joml.Vector3ic;

public class aNx {
   private static final Map<aNx.a, Set<Object>> cTf = new ConcurrentHashMap<>();
   private static final Map<Vector3ic, Set<Object>> cTg = new ConcurrentHashMap<>();
   private static long cTh = -1L;
   private static volatile boolean active = false;

   public static boolean isActive() {
      UP var0 = db.minecraft.UP();
      return var0 != null && var0.getDimension() != 0 ? false : active;
   }

   public static void update(boolean var0) {
      active = var0;
      bGZ();
   }

   public static boolean aa(Object var0) {
      if (!isActive()) {
         return true;
      } else {
         for (Set var2 : cTg.values()) {
            if (var2.contains(var0)) {
               return true;
            }
         }

         for (Set var4 : cTf.values()) {
            if (var4.contains(var0)) {
               return true;
            }
         }

         return false;
      }
   }

   public static void a(Vector3ic var0, Object var1) {
      Set var2 = cTg.get(var0);
      if (var2 == null) {
         cTg.put(var0, var2 = Collections.newSetFromMap(new ConcurrentHashMap()));
      }

      var2.add(var1);
   }

   public static void d(Vector3ic var0) {
      Set var1 = cTg.get(var0);
      if (var1 != null) {
         var1.clear();
      }
   }

   public static void a(aNx.a var0, Object var1) {
      Set var2 = cTf.get(var0);
      if (var2 == null) {
         cTf.put(var0, var2 = Collections.newSetFromMap(new ConcurrentHashMap()));
      }

      var2.add(var1);
   }

   public static void a(aNx.a var0) {
      Set var1 = cTf.get(var0);
      if (var1 != null) {
         var1.clear();
      }
   }

   public static void bGY() {
      long var0 = System.currentTimeMillis();
      if (cTh == -1L) {
         cTh = var0;
      } else if (var0 - cTh >= 500L) {
         cTh = var0;
         UP var2 = db.minecraft.UP();
         if (var2 != null) {
            int var3 = db.minecraft.getGameSettings().agq() + 1;
            int var4 = var2.Ze();
            int var5 = var2.Zf();
            Iterator var6 = cTg.entrySet().iterator();

            while (var6.hasNext()) {
               Entry var7 = (Entry)var6.next();
               Vector3ic var8 = (Vector3ic)var7.getKey();
               int var9 = Math.abs(var8.x() - var4);
               int var10 = Math.abs(var8.z() - var5);
               if (var9 > var3 || var10 > var3) {
                  ((Set)var7.getValue()).clear();
                  var6.remove();
               }
            }
         }
      }

      a(aNx.a.IMMEDIATE);
   }

   public static void bGZ() {
      for (Set var1 : cTf.values()) {
         var1.clear();
      }

      cTf.clear();

      for (Set var3 : cTg.values()) {
         var3.clear();
      }

      cTg.clear();
   }

   public static enum a {
      IMMEDIATE,
      BUFFER,
      CHUNK;
   }
}
