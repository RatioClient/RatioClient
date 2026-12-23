package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class L {
   private static final Logger LOGGER = LogManager.getLogger(L.class);
   private static final Map<Integer, Object> dw = new HashMap<>();
   private static final int BYTE = 0;
   private static final int SHORT = 1;
   private static final int INT = 2;
   private static final int FLOAT = 3;
   private static final int STRING = 4;
   private static final int dz = 5;
   private static final int dA = 6;
   private static final int dB = 7;

   public static void x(pk var0) {
      List var1 = var0.H().c();
      if (var1 != null) {
         for (pz.a var3 : var1) {
            Object var4 = var3.b();
            byte var5;
            if (var4 instanceof Byte) {
               var5 = 0;
            } else if (var4 instanceof Short) {
               var5 = 1;
            } else if (var4 instanceof Integer) {
               var5 = 2;
            } else if (var4 instanceof Float) {
               var5 = 3;
            } else if (var4 instanceof String) {
               var5 = 4;
            } else if (var4 instanceof zx) {
               var5 = 5;
            } else if (var4 instanceof cj) {
               var5 = 6;
            } else if (var4 instanceof dc) {
               var5 = 7;
            } else {
               var5 = -1;
            }

            int var6 = var3.c();
            if (var5 != -1 && var6 != var5) {
               LOGGER.warn("Caught invalid entity data for " + var0.getClass().getSimpleName() + ": " + var3.a() + " -> " + var6 + " != " + var5);
               var0.H().b(var3.a(), dw.get(var6));
            }
         }
      }
   }

   static {
      dw.put(0, (byte)0);
      dw.put(1, (short)0);
      dw.put(2, 0);
      dw.put(3, 0.0F);
      dw.put(4, "");
      dw.put(5, new zx(afi.a));
      dw.put(6, new cj(0, 0, 0));
      dw.put(7, new dc(0.0F, 0.0F, 0.0F));
   }
}
