package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

public class cX {
   public static cj J(cj var0) {
      return var0 instanceof cj.a ? new cj(var0) : var0;
   }

   public static cj.a a(cj.a var0, int var1, int var2, int var3) {
      return var0.c(var0.n() + var1, var0.o() + var2, var0.p() + var3);
   }

   public static cj.a a(cj.a var0) {
      return var0.c(var0.n(), var0.o() + 1, var0.p());
   }

   public static cj.a b(cj.a var0) {
      return var0.c(var0.n(), var0.o() - 1, var0.p());
   }

   public static cj.a c(cj.a var0) {
      return var0.c(var0.n(), var0.o(), var0.p() - 1);
   }

   public static cj.a d(cj.a var0) {
      return var0.c(var0.n(), var0.o(), var0.p() + 1);
   }

   public static cj.a e(cj.a var0) {
      return var0.c(var0.n() - 1, var0.o(), var0.p());
   }

   public static cj.a f(cj.a var0) {
      return var0.c(var0.n() + 1, var0.o(), var0.p());
   }

   public static Iterator<cj.a> e(int var0, int var1, int var2, int var3, int var4, int var5) {
      int var6 = Math.min(var0, var3);
      int var7 = Math.min(var1, var4);
      int var8 = Math.min(var2, var5);
      int var9 = Math.max(var0, var3);
      int var10 = Math.max(var1, var4);
      int var11 = Math.max(var2, var5);
      return new cY(var6, var7, var8, var9, var10, var11);
   }

   public static Iterator<cj.a> c(cj var0, cj var1) {
      return e(var0.n(), var0.o(), var0.p(), var1.n(), var1.o(), var1.p());
   }

   public static void a(List<akw> var0, List<akw> var1, List<akw> var2) {
      LinkedHashMap var3 = new LinkedHashMap(var0.size());
      LinkedHashMap var4 = new LinkedHashMap(var1.size());
      LinkedHashMap var5 = new LinkedHashMap(var2.size());
      ArrayList var6 = Lists.newArrayList();
      ArrayList var7 = Lists.newArrayList();

      for (int var8 = 0; var8 < var0.size(); var8++) {
         var3.put(((akw)var0.get(var8)).v(), var8);
      }

      for (int var12 = 0; var12 < var1.size(); var12++) {
         var4.put(((akw)var1.get(var12)).v(), var12);
      }

      for (int var13 = 0; var13 < var2.size(); var13++) {
         var5.put(((akw)var2.get(var13)).v(), var13);
      }

      for (cj var9 : var3.keySet()) {
         Integer var10 = (Integer)var4.remove(var9);
         if (var10 != null) {
            var6.add(var10);
         }

         Integer var11 = (Integer)var5.remove(var9);
         if (var11 != null) {
            var7.add(var11);
         }
      }

      Collections.sort(var6, new cZ());
      Collections.sort(var7, new da());

      for (int var15 = var6.size() - 1; var15 > -1; var15--) {
         var1.remove(((Integer)var6.get(var15)).intValue());
      }

      for (int var16 = var7.size() - 1; var16 > -1; var16--) {
         var2.remove(((Integer)var7.get(var16)).intValue());
      }

      var0.clear();
   }
}
