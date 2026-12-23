package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.collect.ImmutableMap;
import java.util.Map;
import net.badlion.a.aiD;
import net.badlion.a.aiE;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class H {
   private static final H bnR = new H();
   private static final Logger LOGGER = LogManager.getLogger(H.class);
   private volatile Map<String, Double> bnS = ImmutableMap.of();
   private long bnC = 0L;

   public static H aGE() {
      return bnR;
   }

   public void aGF() {
      if (System.currentTimeMillis() >= this.bnC + 3600000L) {
         this.bnC = System.currentTimeMillis();
         db.jp.l(() -> {
            try {
               String var1 = db.iR.toJson(new aiD());
               LOGGER.info("Sending skyhelper prices request: " + var1);
               String var2 = db.getInstance().getWrapper().getHypixelData(var1);
               aiE var3 = (aiE)db.iR.fromJson(var2, aiE.class);
               if (var3.success) {
                  this.bnS = ImmutableMap.copyOf(var3.data);
               }
            } catch (Throwable var4) {
               LOGGER.error("An error occurred during a skyblock api request", var4);
            }
         });
      }
   }

   public static double he(String var0) {
      return aGE().bnS.getOrDefault(var0, 0.0);
   }
}
