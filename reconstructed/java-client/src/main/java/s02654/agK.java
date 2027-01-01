package net.badlion.a;
import mc.*;


import com.google.common.collect.ImmutableList;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;

public class agK extends ahI<agu> {





   public agu x(JsonReader var1) throws IOException {
      return this.z(var1);
   }

   public ahN<agu> bef = new agL(this, this, true, 360.0);
   public ahN<agu> beg = new agM(this, this, true, 360.0);
   public ahN<agu> beh = new agN(this, this, true);

   public agK(String var1, String var2, ahM var3, agu var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public Collection<ahN<agu>> aAx() {
      return ImmutableList.of(this.bef, this.beg, this.beh);
   }

   public void b(agu var1, Object var2) {
      if (var2 instanceof agy) {
         ((agy)var2).a(var1);
      }
   }

   public void a(JsonWriter var1, agu var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.beginArray().value(var2.aAc()).value(var2.aAd()).value(var2.aAe()).endArray();
      }
   }

   public agu z(JsonReader var1) throws IOException {
      JsonToken var2 = var1.peek();
      if (var2 == JsonToken.BEGIN_ARRAY) {
         agu var3 = new agu(0.0F, 0.0F, 0.0F);
         var1.beginArray();
         var3.cQ((float)var1.nextDouble());
         var3.setPitch((float)var1.nextDouble());
         var3.cR((float)var1.nextDouble());
         if (var1.peek() == JsonToken.NUMBER) {
            var1.skipValue();
         }

         var1.endArray();
         return var3;
      } else {
         return null;
      }
   }
}
