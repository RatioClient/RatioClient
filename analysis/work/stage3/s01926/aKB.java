package net.badlion.a;
import mc.*;

import com.google.common.collect.Sets;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.Nullable;

public class aKB {
   private static final Set<Object> cKX = Sets.newSetFromMap(new ConcurrentHashMap());
   private static final Map<WJ, Xj.a> cKY = new ConcurrentHashMap<>();

   private aKB() {
   }

   public static void z(WJ var0) {
      cKX.add(var0.getResourceLocation());
      cKY.remove(var0);
   }

   public static void A(WJ var0) {
      cKX.remove(var0.getResourceLocation());
      cKY.remove(var0);
   }

   @Nullable
   public static Xj.a a(WJ var0, Xj var1) {
      Xj.a var2 = cKY.get(var0);
      if (var2 == null) {
         cKY.put(var0, var2 = var1.u(var0));
      }

      return var2;
   }

   public static <S> Set<S> bEx() {
      return (Set<S>)cKX;
   }

   public static void reset() {
      cKX.clear();
      cKY.clear();
   }
}
