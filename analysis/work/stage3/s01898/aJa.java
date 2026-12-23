package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.UUID;
import org.jetbrains.annotations.Nullable;

@aBN
public class aJa {
   private UUID uuid;
   private String service;
   private JsonObject data;
   private UUID streamsMessageId;

   public UUID getUuid() {
      return this.uuid;
   }

   public String bzD() {
      return this.service;
   }

   public JsonObject bqI() {
      return this.data;
   }

   @Nullable
   public UUID bzE() {
      return this.streamsMessageId;
   }
}
