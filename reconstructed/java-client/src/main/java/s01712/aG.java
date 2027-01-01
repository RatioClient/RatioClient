package net.badlion.a;
import mc.*;
import mc.ns;


import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import org.lwjgl.util.vector.Vector3f;

public class aG extends TypeAdapter<bgq> {

   public bgq read(JsonReader var1) throws IOException {
      return this.l(var1);
   }

   private static final Vector3f eV = new Vector3f(0.0F, 0.0F, 0.0F);
   private static final Vector3f eW = new Vector3f(0.0F, 0.0F, 0.0F);
   private static final Vector3f eX = new Vector3f(1.0F, 1.0F, 1.0F);

   public void write(JsonWriter var1, bgq var2) throws IOException {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgq l(JsonReader var1) throws IOException {
      return m(var1);
   }

   public static bgq m(JsonReader var0) throws IOException {
      Vector3f var1 = eV;
      Vector3f var2 = eW;
      Vector3f var3 = eX;
      var0.beginObject();

      while (var0.hasNext()) {
         String var4 = var0.nextName();
         if ("rotation".equals(var4)) {
            var1 = n(var0);
         } else if ("translation".equals(var4)) {
            var2 = n(var0);
            var2.scale(0.0625F);
            var2.x = ns.a(var2.x, -1.5F, 1.5F);
            var2.y = ns.a(var2.y, -1.5F, 1.5F);
            var2.z = ns.a(var2.z, -1.5F, 1.5F);
         } else if ("scale".equals(var4)) {
            var3 = n(var0);
            var3.x = ns.a(var3.x, -4.0F, 4.0F);
            var3.y = ns.a(var3.y, -4.0F, 4.0F);
            var3.z = ns.a(var3.z, -4.0F, 4.0F);
         } else {
            var0.skipValue();
         }
      }

      var0.endObject();
      return new bgq(var1, var2, var3);
   }

   private static Vector3f n(JsonReader var0) throws IOException {
      var0.beginArray();
      Vector3f var1 = new Vector3f(Float.parseFloat(var0.nextString()), Float.parseFloat(var0.nextString()), Float.parseFloat(var0.nextString()));
      var0.endArray();
      return var1;
   }
}
