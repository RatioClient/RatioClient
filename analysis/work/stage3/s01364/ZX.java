package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.lang.reflect.Field;

public class ZX implements ZR {
   @Override
   public JsonObject j(JsonObject var1) {
      if (var1.has("notEnoughUpdates") && var1.has("skyblockAddons")) {
         JsonObject var2 = var1.getAsJsonObject("notEnoughUpdates");
         JsonObject var3 = var1.getAsJsonObject("skyblockAddons");

         for (Field var7 : afi.class.getDeclaredFields()) {
            if (var7.getAnnotation(aBP.class) != null) {
               String var8 = var7.getName();
               if (var2.has(var8)) {
                  if (var3.has(var8)) {
                     var3.remove(var8);
                  }

                  var3.add(var8, var2.get(var8));
               }
            }
         }

         return var1;
      } else {
         return var1;
      }
   }
}
