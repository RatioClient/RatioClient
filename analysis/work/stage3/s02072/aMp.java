package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;

public class aMp {
   public static final aMo<Boolean> cQn = (var0, var1) -> {
      if ("true".equals(var0)) {
         return true;
      } else if ("false".equals(var0)) {
         return false;
      } else {
         throw new Exception();
      }
   };
   public static final aMo<Integer> cQo = (var0, var1) -> Integer.parseInt(var0);
   public static final aMo<Float> cQp = (var0, var1) -> Float.parseFloat(var0);
   public static final aMo<net.badlion.clientcommon.util.U> cQq = (var0, var1) -> {
      int var2 = Integer.valueOf(var0.substring(0, 2), 16);
      int var3 = Integer.valueOf(var0.substring(2, 4), 16);
      int var4 = Integer.valueOf(var0.substring(4, 6), 16);
      return new net.badlion.clientcommon.util.U(var2, var3, var4);
   };
   public static final aMo<String> cQr = (var0, var1) -> var0;
   public static final aMo<WJ> cQs = (var0, var1) -> aMb.ak("minecraft", var0);
   public static final aMo<WJ> cQt = (var0, var1) -> aMb.ak("minecraft/optifine/" + var1.bGp(), var0);
   public static final aMo<aMj> cQu = aMj.cNx;
   public static final aMo<aMm> cQv = aMm.cNx;
   public static final aMo<aMf> cQw = aMf.cNx;
   public static final aMo<aMv> cQx = aMv.cNx;
   public static final aMo<aMl> cQy = (var0, var1) -> new aMl(var0);
   public static final aMo<String> cQz = (var0, var1) -> {
      String[] var2 = var0.split(":");
      return var2.length == 1 ? "minecraft:" + var2[0] : var0;
   };
   public static final aMo<aMx> cQA = new aMq();
   public static final aMo<aMr> cQB = aMr.cNx;
   public static final aMo<aMh> cQC = aMh.cNx;
   public static final aMo<aMt> cQD = aMt.cNx;

   public static <V> aMo<V> q(V[] var0) {
      return (var1, var2) -> {
         for (Object var6 : var0) {
            if (var6.toString().equalsIgnoreCase(var1)) {
               return (V)var6;
            }
         }

         throw new Exception("Allowed values: " + Arrays.toString(var0));
      };
   }

   public static <V> aMo<List<V>> a(aMo<V> var0) {
      return (var1, var2) -> {
         String[] var3 = var1.split("\\s+");
         ArrayList var4 = new ArrayList();

         for (String var8 : var3) {
            var4.add(var0.parse(var8, var2));
         }

         return var4;
      };
   }

   public static <V> aMo<Set<V>> b(aMo<V> var0) {
      return (var1, var2) -> new HashSet<>(a(var0).parse(var1, var2));
   }

   public static aMo<WJ> na(String var0) {
      return (var1, var2) -> aMb.ak(var0, var1);
   }

   public static <K, V> aMo<Map<K, V>> b(aMo<K> var0, aMo<V> var1) {
      return (var2, var3) -> {
         Map var4 = var3.getProperties();
         HashMap var5 = new HashMap();

         for (Entry var7 : var4.entrySet()) {
            String var8 = (String)var7.getKey();
            if (var8.startsWith(var2)) {
               var5.put(var0.parse(var8.substring(var2.length()), var3), var1.parse((String)var7.getValue(), var3));
            }
         }

         return var5;
      };
   }

   public static <V> aMo<Map<String, V>> c(aMo<V> var0) {
      return b(cQr, var0);
   }

   public static <V> aMo<V> a(aMo<V> var0, Function<V, V> var1) {
      return (var2, var3) -> {
         Object var4 = var0.parse(var2, var3);
         return (V)var1.apply(var4);
      };
   }
}
