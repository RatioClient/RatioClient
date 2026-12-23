package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class k<IBox> implements JsonDeserializer<IBox>, JsonSerializer<IBox> {
   private final Map<String, Class<? extends IBox>> cd = new HashMap<>();
   private final Gson ce = new GsonBuilder().serializeSpecialFloatingPointValues().create();

   public k<IBox> a(String var1, Class<? extends IBox> var2) {
      this.cd.put(var1, var2);
      return this;
   }

   public IBox deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      if (!var4.has("type")) {
         return null;
      } else {
         JsonPrimitive var5 = (JsonPrimitive)var4.get("type");
         String var6 = var5.getAsString();
         Class var7 = this.cd.get(var6);
         return (IBox)this.ce.fromJson(var4, var7);
      }
   }

   public JsonElement serialize(IBox var1, Type var2, JsonSerializationContext var3) {
      JsonElement var4 = this.ce.toJsonTree(var1);
      JsonObject var5 = var4.getAsJsonObject();

      for (Entry var7 : this.cd.entrySet()) {
         if (((Class)var7.getValue()).equals(var1.getClass())) {
            var5.addProperty("type", (String)var7.getKey());
            break;
         }
      }

      return var5;
   }
}
