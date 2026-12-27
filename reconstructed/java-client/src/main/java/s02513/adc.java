package net.badlion.a;
import mc.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;

public class adc extends acY<acf> {
   public acf d(JsonElement var1) {
      return this.h(var1);
   }

   protected JsonElement serialize(acf var1) {
      return this.d(var1);
   }

   public acf h(JsonElement var1) {
      return new acf(var1.getAsString());
   }

   public JsonElement d(acf var1) {
      return new JsonPrimitive(var1.getKey());
   }
}
