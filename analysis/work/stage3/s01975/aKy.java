package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;

public class aKy {
   private final JsonElement cKT;

   public aKy(JsonElement var1) {
      this.cKT = var1;
   }

   public aKy mN(String var1) {
      return this.cKT != null && this.cKT.isJsonObject() ? new aKy(this.cKT.getAsJsonObject().get(var1)) : new aKy(null);
   }

   public aKy iR(int var1) {
      return this.cKT != null && this.cKT.isJsonArray() ? new aKy(this.cKT.getAsJsonArray().get(var1)) : new aKy(null);
   }

   public Optional<JsonElement> bEm() {
      return Optional.ofNullable(this.cKT);
   }

   public Optional<JsonObject> bEn() {
      return this.bEm().filter(JsonElement::isJsonObject).map(JsonElement::getAsJsonObject);
   }

   public Optional<JsonArray> bEo() {
      return this.bEm().filter(JsonElement::isJsonArray).map(JsonElement::getAsJsonArray);
   }

   public Optional<JsonPrimitive> bEp() {
      return this.bEm().filter(JsonElement::isJsonPrimitive).map(JsonElement::getAsJsonPrimitive);
   }

   public Optional<Number> bEq() {
      return this.bEm()
         .filter(JsonElement::isJsonPrimitive)
         .map(JsonElement::getAsJsonPrimitive)
         .filter(JsonPrimitive::isNumber)
         .map(JsonPrimitive::getAsNumber);
   }

   public Optional<Float> bEr() {
      return this.bEq().map(Number::floatValue);
   }

   public Optional<Double> bEs() {
      return this.bEq().map(Number::doubleValue);
   }

   public Optional<Integer> bEt() {
      return this.bEq().map(Number::intValue);
   }

   public Optional<Long> bEu() {
      return this.bEq().map(Number::longValue);
   }

   public Optional<String> bEv() {
      return this.bEp().filter(JsonPrimitive::isString).map(JsonPrimitive::getAsString);
   }

   public Optional<Boolean> bEw() {
      return this.bEp().filter(JsonPrimitive::isBoolean).map(JsonPrimitive::getAsBoolean);
   }

   public Map<String, aKy> asMap() {
      HashMap var1 = new HashMap();
      JsonObject var2 = this.bEn().orElse(null);
      if (var2 != null) {
         for (Entry var4 : var2.entrySet()) {
            var1.put(var4.getKey(), new aKy((JsonElement)var4.getValue()));
         }
      }

      return var1;
   }

   public List<aKy> asList() {
      ArrayList var1 = new ArrayList();
      JsonArray var2 = this.bEo().orElse(null);
      if (var2 != null) {
         for (JsonElement var4 : var2) {
            var1.add(new aKy(var4));
         }
      }

      return var1;
   }

   public boolean exists() {
      return this.cKT != null;
   }
}
