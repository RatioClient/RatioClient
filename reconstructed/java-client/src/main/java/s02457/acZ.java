package net.badlion.a;
import mc.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.Date;

public class acZ extends acY<Date> {






   protected Date d(JsonElement var1) {
      return this.e(var1);
   }

   protected Date e(JsonElement var1) {
      JsonObject var2 = var1.getAsJsonObject();
      return new Date(var2.get("year").getAsInt(), var2.get("month").getAsInt(), var2.get("day").getAsInt());
   }

   protected JsonElement serialize(Object var1) {
      return this.d((Date)var1);
   }

   protected JsonElement d(Date var1) {
      JsonObject var2 = new JsonObject();
      var2.add("year", new JsonPrimitive(var1.getYear()));
      var2.add("month", new JsonPrimitive(var1.getMonth()));
      var2.add("day", new JsonPrimitive(var1.getDate()));
      return var2;
   }
}
