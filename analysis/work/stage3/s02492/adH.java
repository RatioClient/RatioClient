package net.badlion.a;
import mc.*;

import com.google.common.base.Joiner;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

public class adH {
   private static Map<Class<?>, Map<String, Field>> aWS = new HashMap<>();

   public static Field a(Class<?> var0, String... var1) {
      if (!aWS.containsKey(var0)) {
         aWS.put(var0, new HashMap<>());
      }

      Map var2 = aWS.get(var0);
      NoSuchFieldException var3 = null;
      String[] var4 = var1;
      int var5 = var1.length;
      int var6 = 0;

      while (var6 < var5) {
         String var7 = var4[var6];
         if (var2.containsKey(var7)) {
            return (Field)var2.get(var7);
         }

         try {
            Field var8 = var0.getDeclaredField(var7);
            var8.setAccessible(true);
            var2.put(var7, var8);
            aWS.put(var0, var2);
            return var8;
         } catch (NoSuchFieldException var9) {
            var3 = var9;
            var6++;
         } catch (SecurityException var10) {
            throw new adH.a(var1, var10);
         }
      }

      throw new adH.b(var1, var3);
   }

   public static class a extends RuntimeException {
      private static final long serialVersionUID = 3624431716334716913L;

      a(String[] var1, Exception var2) {
         super("Could not access fields: " + Joiner.on(", ").join(var1), var2);
      }
   }

   public static class b extends RuntimeException {
      private static final long serialVersionUID = 6746871885265039462L;

      b(String[] var1, Exception var2) {
         super("Could not find fields: " + Joiner.on(", ").join(var1), var2);
      }
   }
}
