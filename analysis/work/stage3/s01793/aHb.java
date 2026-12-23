package net.badlion.a;
import mc.*;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.lang.reflect.Type;

public class aHb implements JsonDeserializer<afD> {
   public afD d(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      if (var4.has("pvpStatisticType")) {
         afG var5 = afG.valueOf(var4.get("pvpStatisticType").getAsString());
         return (afD)db.iR.fromJson(var1, var5.getClassType());
      } else {
         return null;
      }
   }
}
