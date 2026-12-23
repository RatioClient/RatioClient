package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

public class acy {
   private static final Pattern aWd = Pattern.compile("\\.");
   private final Map<String, String> aWe = new ConcurrentHashMap<>();
   private final Locale locale;
   private final JsonObject aWf;

   public acy(Locale var1, JsonObject var2) {
      this.locale = var1;
      this.aWf = var2;
   }

   public Locale getLocale() {
      return this.locale;
   }

   public JsonObject asY() {
      return this.aWf;
   }

   public String ab(String var1) {
      if (this.aWe.containsKey(var1)) {
         return this.aWe.get(var1);
      } else {
         String var2 = "<" + var1 + ">";

         try {
            var2 = this.fu(var1);
         } catch (IllegalArgumentException var4) {
         }

         this.aWe.put(var1, var2);
         return var2;
      }
   }

   private String fu(String var1) {
      JsonObject var2 = this.aWf;

      for (String var6 : aWd.split(var1)) {
         if (!var2.has(var6)) {
            throw new IllegalArgumentException("Invalid key: " + var1);
         }

         JsonElement var7 = var2.get(var6);
         if (!var7.isJsonObject()) {
            return var7.getAsString();
         }

         var2 = var7.getAsJsonObject();
      }

      if (!var2.isJsonPrimitive()) {
         throw new IllegalArgumentException("Incomplete key: " + var1);
      } else {
         return var2.getAsString();
      }
   }
}
