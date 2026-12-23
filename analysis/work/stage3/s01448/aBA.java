package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBA extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBA.class);
   private final BlockingQueue<UUID> crF = new LinkedBlockingQueue<>();

   public aBA() {
      super("LevelheadLookupThread");
   }

   public void addPlayer(UUID var1) {
      if (var1.version() == 4) {
         if (!this.crF.contains(var1)) {
            this.crF.add(var1);
         }
      }
   }

   @Override
   public void run() {
      int var1 = -1;

      while (true) {
         while (true) {
            if (!this.crF.isEmpty() && var1 == -1) {
               var1 = 5;
            }

            if (this.crF.isEmpty() || var1 != 0) {
               break;
            }

            ArrayList var2 = new ArrayList();
            this.crF.drainTo(var2, 30);

            try {
               LOGGER.debug("Checking levelhead for players: [" + StringUtils.join(var2, ", ") + "]");
               String var3 = db.iR.toJson(new aBA.a(var2, null));
               LOGGER.debug("Checking levelhead request : '" + var3 + "'");
               String var4 = db.getInstance().getWrapper().getLevelHeadBulk(var3);
               LOGGER.debug("Checking levelhead response : '" + var4 + "'");
               aBA.b var5 = (aBA.b)db.iR.fromJson(var4, aBA.b.class);
               if (var5.error == null || var5.error.isEmpty()) {
                  for (Entry var7 : var5.data.entrySet()) {
                     db.getInstance().eY().bsb().put((UUID)var7.getKey(), (JsonObject)var7.getValue());
                  }

                  var1 = -1;
                  break;
               }

               this.crF.addAll(var2);
               LOGGER.info("Error checking levelhead : " + var5.error);
               var1 = -1;
            } catch (Throwable var9) {
               LOGGER.info("Error checking levelhead : " + var9.getMessage());
               break;
            }
         }

         try {
            if (var1 > 0) {
               var1--;
            }

            Thread.sleep(1000L);
         } catch (Exception var8) {
            return;
         }
      }
   }

   @aBN
   private static class a {
      private final List<UUID> uuids;

      private a(List<UUID> var1) {
         this.uuids = var1;
      }
   }

   @aBN
   private static class b {
      private Map<UUID, JsonObject> data;
      private String error;
   }
}
