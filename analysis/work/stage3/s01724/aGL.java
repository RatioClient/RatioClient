package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import java.lang.reflect.Type;
import net.badlion.clientcommon.emotes.emotes.Emote;

public class aGL implements JsonDeserializer<Emote> {
   private final Gson ce = new Gson();

   public Emote c(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      JsonObject var4 = var1.getAsJsonObject();
      JsonPrimitive var5 = (JsonPrimitive)var4.get("classImpl");
      String var6 = var5.getAsString();
      Class var7 = this.lI(var6);
      return (Emote)this.ce.fromJson(var4, var7);
   }

   private Class<? extends Emote> lI(String var1) {
      try {
         return (Class<? extends Emote>)Class.forName(var1);
      } catch (ClassNotFoundException var3) {
         throw new JsonParseException(var3.getMessage());
      }
   }
}
