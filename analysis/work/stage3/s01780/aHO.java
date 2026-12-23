package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;

@aBN
public class aHO {
   private final String type;
   private final JsonObject data;
   private final List<aHP> buttons = new ArrayList<>();

   public aHO(String var1, JsonObject var2) {
      this.type = var1;
      this.data = var2;
   }

   public String getType() {
      return this.type;
   }

   public JsonObject bqI() {
      return this.data;
   }

   public List<aHP> byP() {
      return this.buttons;
   }
}
