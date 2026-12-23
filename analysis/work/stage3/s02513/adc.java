package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class adc extends acY<acf> {
   public acf h(JsonElement var1) {
      return new acf(var1.getAsString());
   }

   public JsonElement d(acf var1) {
      return new JsonPrimitive(var1.getKey());
   }
}
