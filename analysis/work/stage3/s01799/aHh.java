package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.File;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aHh {
   private static final Logger LOGGER = LogManager.getLogger(aHh.class);
   private boolean czZ;
   private boolean cAa;
   private boolean cAb;

   public void init() {
      File var1 = new File(db.minecraft.UE(), "badlion_settings.json");
      this.czZ = var1.exists();
   }

   public void bxZ() {
      aJb var1 = new aJb(db.minecraft.lT().getPlayerUUID(), "user-api", db.iR.toJsonTree(new aJd("USER_NEWLY_REGISTERED", new JsonObject())).getAsJsonObject());
      String var2 = db.iR.toJson(var1);
      LOGGER.debug("Sending message for new user info to stream service: " + var2);
      db.jp.l(new aHi(this, var2));
   }

   public void a(aJa var1) {
      LOGGER.debug("Received message for lite access from stream service: " + var1.bqI().toString());
      aHg var2 = (aHg)db.iR.fromJson(var1.bqI(), aHg.class);
      if ((yf.SP = var2.unclaimedCount) > 0) {
         yf.SO = true;
      }
   }

   public void d(aJa var1) {
      LOGGER.debug("Received message for user-api from stream service: " + var1.bqI().toString());
      JsonObject var2 = (JsonObject)db.iR.fromJson(var1.bqI(), JsonObject.class);
      if ("USER_NEWLY_REGISTERED".equals(var2.get("type").getAsString())) {
         this.cAa = var2.get("newUser").getAsBoolean();
      }
   }

   public boolean bya() {
      if (this.cAb) {
         return false;
      } else {
         this.cAb = true;
         return !this.czZ && this.cAa;
      }
   }
}
