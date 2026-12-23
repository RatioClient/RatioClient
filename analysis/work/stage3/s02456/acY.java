package net.badlion.a;
import mc.*;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.lang.reflect.Type;

public abstract class acY<T> implements JsonDeserializer<T>, JsonSerializer<T> {
   public T deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
      return this.d(var1);
   }

   public JsonElement serialize(T var1, Type var2, JsonSerializationContext var3) {
      return this.serialize((T)var1);
   }

   protected abstract T d(JsonElement var1);

   protected abstract JsonElement serialize(T var1);
}
