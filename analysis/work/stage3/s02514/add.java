package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class add extends acY<adQ> {
   public adQ i(JsonElement var1) {
      return new adQ(var1.getAsString());
   }

   public JsonElement c(adQ var1) {
      return new JsonPrimitive(var1.get());
   }
}
