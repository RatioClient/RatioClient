package net.badlion.a;
import mc.*;


import com.google.common.collect.ImmutableList;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;
import org.joml.Vector3d;

public class agF extends ahI<Vector3d> {





   public Vector3d x(JsonReader var1) throws IOException {
      return this.y(var1);
   }

   public ahN<Vector3d> beb = new agG(this, this, true);
   public ahN<Vector3d> bec = new agH(this, this, true);
   public ahN<Vector3d> bed = new agI(this, this, true);

   public agF(String var1, String var2, ahM var3, Vector3d var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public Collection<ahN<Vector3d>> aAx() {
      return ImmutableList.of(this.beb, this.bec, this.bed);
   }

   public void b(Vector3d var1, Object var2) {
      if (var2 instanceof agy) {
         ((agy)var2).c(var1);
      }
   }

   public void a(JsonWriter var1, Vector3d var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.beginArray().value(var2.x).value(var2.y).value(var2.z).endArray();
      }
   }

   public Vector3d y(JsonReader var1) throws IOException {
      JsonToken var2 = var1.peek();
      if (var2 == JsonToken.BEGIN_ARRAY) {
         Vector3d var3 = new Vector3d(0.0, 0.0, 0.0);
         var1.beginArray();
         var3.x = var1.nextDouble();
         var3.y = var1.nextDouble();
         var3.z = var1.nextDouble();
         var1.endArray();
         return var3;
      } else {
         return null;
      }
   }
}
