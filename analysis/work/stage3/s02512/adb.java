package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import java.util.regex.Pattern;

public class adb extends acY<Pattern> {
   public Pattern g(JsonElement var1) {
      return Pattern.compile(var1.getAsString());
   }

   public JsonElement a(Pattern var1) {
      return new JsonPrimitive(var1.pattern());
   }
}
