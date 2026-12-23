package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.UUID;

@aBN
public class aJb {
   @SerializedName("mc_uuid")
   private final UUID mcUuid;
   private final String service;
   private final JsonObject data;
   private final UUID streamsMessageId = UUID.randomUUID();

   public aJb(UUID var1, String var2, JsonObject var3) {
      this.mcUuid = var1;
      this.service = var2;
      this.data = var3;
   }

   public UUID bnD() {
      return this.mcUuid;
   }

   public String bzD() {
      return this.service;
   }

   public JsonObject bqI() {
      return this.data;
   }

   public UUID bzE() {
      return this.streamsMessageId;
   }
}
