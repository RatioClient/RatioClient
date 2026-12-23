package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MF {
   private static final Logger LOGGER = LogManager.getLogger(MK.class);

   public void Pq() {
      dh var1 = db.getInstance().getWrapper();
      MJ var2 = new MJ(var1.getBuildType(), MH.getCurrentOperatingSystem());
      JsonObject var3 = db.iR.toJsonTree(var2).getAsJsonObject();
      aJd var4 = new aJd("FEATURE_FLAG_REQUEST", var3);
      JsonObject var5 = db.iR.toJsonTree(var4).getAsJsonObject();
      aJb var6 = new aJb(db.minecraft.lT().getPlayerUUID(), "feature-flag-service", var5);
      String var7 = db.iR.toJson(var6);
      var1.sendStreamsMessage(var7);
      LOGGER.info("Sending request for feature flags: {}", var7);
   }

   public void a(aJa var1) {
      aJd var2 = (aJd)db.iR.fromJson(var1.bqI(), aJd.class);
      if (var2.getType().equals("FEATURE_FLAG_RESPONSE")) {
         MK var3 = (MK)db.iR.fromJson(var2.bqI(), MK.class);
         MG.a(var3);
      }

      LOGGER.info("Receiving response for feature flags");
   }
}
