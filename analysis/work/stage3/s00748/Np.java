package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;

public class Np {
   private final Map<String, Object> aAM = new HashMap<>();

   public <T> Np d(String var1, T var2) {
      this.aAM.put(var1, var2);
      return this;
   }

   public JsonObject Qr() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("mcVersion", db.minecraft.getVersionName());
      var1.addProperty("operatingSystem", XR.akk().name());

      for (String var3 : this.aAM.keySet()) {
         var1.addProperty(var3, String.valueOf(this.aAM.get(var3)));
      }

      return var1;
   }
}
