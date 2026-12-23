package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.UUID;

@aBN
public class aCE {
   private final String type;
   private final UUID from;
   private final JsonObject data;

   public aCE(String var1, UUID var2, JsonObject var3) {
      this.type = var1;
      this.from = var2;
      this.data = var3;
   }

   public String getType() {
      return this.type;
   }

   public UUID aQL() {
      return this.from;
   }

   public JsonObject bqI() {
      return this.data;
   }
}
