package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.Nullable;

public class aMa extends aMd {
   private static aMa cPY = null;
   private final Map<String, aLZ> cPZ = new ConcurrentHashMap<>();
   private final Map<Object, Object[]> cNl = new ConcurrentHashMap<>();
   private static volatile boolean active = false;
   private Map<String, String> cQa;

   @Override
   protected void bEC() {
   }

   @Override
   protected void bGm() {
      super.bGm();
      HashMap var1 = new HashMap();

      for (Entry var3 : this.bGr().getProperties().entrySet()) {
         String var4 = (String)var3.getKey();
         String var5 = (String)var3.getValue();
         var1.put("block/" + var4, var5);
      }

      this.cQa = Collections.unmodifiableMap(var1);
   }

   public static void update(boolean var0) {
      active = var0;
   }

   @Nullable
   public static aMa bGn() {
      if (cPY == null) {
         cPY = aMb.b("natural.properties", aMa.class);
      }

      return cPY;
   }

   public aLZ mU(String var1) {
      if (this.cQa == null) {
         return aLZ.NONE;
      } else {
         aLZ var2 = this.cPZ.get(var1);
         if (var2 == null) {
            String var3 = this.cQa.get(var1);
            var2 = aLZ.fromOption(var3);
            this.cPZ.put(var1, var2);
         }

         return var2;
      }
   }

   public Object c(Object var1, int var2) {
      Object[] var3 = this.cNl.get(var1);
      return var3 == null ? null : var3[var2];
   }

   public void a(Object var1, Object var2, int var3) {
      Object[] var4 = this.cNl.get(var1);
      if (var4 == null) {
         this.cNl.put(var1, var4 = new Object[8]);
      }

      var4[var3] = var2;
   }

   public static void clearCache() {
      aMa var0 = bGn();
      if (var0 != null) {
         var0.cNl.clear();
      }

      cPY = null;
   }

   public static boolean bGo() {
      return active;
   }
}
