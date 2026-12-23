package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class MG {
   private static final Logger LOGGER = LogManager.getLogger(MG.class);
   private static final Set<String> awD = new HashSet<>();
   private static final Map<String, List<Runnable>> mS = new HashMap<>();

   private MG() {
   }

   public static boolean dh(String var0) {
      return awD.contains(var0);
   }

   public static void b(String var0, Runnable var1) {
      if (var1 != null) {
         mS.computeIfAbsent(var0, var0x -> new ArrayList<>()).add(var1);
      }
   }

   static void a(MK var0) {
      awD.addAll(var0.Pr());
      LOGGER.info("[FF] Processed feature flags: " + StringUtils.join(var0.Pr(), ","));

      for (String var2 : var0.Pr()) {
         List var3 = mS.remove(var2);
         if (var3 != null) {
            var3.forEach(var1 -> {
               try {
                  var1.run();
               } catch (Exception var3x) {
                  LOGGER.error("Error while running callback for feature flag '{}'", var2, var3x);
               }
            });
         }
      }

      net.badlion.clientcommon.cef.b.gD();
   }
}
