package net.badlion.a;
import mc.*;


import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class aC extends TypeAdapter<bgk> {
   public void write(JsonWriter var1, bgk var2) throws IOException {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgk read(JsonReader var1) throws IOException {
      return b(var1);
   }

   public static bgk b(JsonReader var0) throws IOException {
      float[] var1 = null;
      int var2 = 0;
      var0.beginObject();

      while (var0.hasNext()) {
         String var3 = var0.nextName();
         if ("uv".equals(var3)) {
            var1 = c(var0);
         } else if ("rotation".equals(var3)) {
            var2 = d(var0);
         } else {
            var0.skipValue();
         }
      }

      var0.endObject();
      return new bgk(var1, var2);
   }

   static float[] c(JsonReader var0) throws IOException {
      var0.beginArray();
      float[] var1 = new float[]{
         Float.parseFloat(var0.nextString()), Float.parseFloat(var0.nextString()), Float.parseFloat(var0.nextString()), Float.parseFloat(var0.nextString())
      };
      var0.endArray();
      return var1;
   }

   static int d(JsonReader var0) throws IOException {
      int var1 = var0.nextInt();
      if (var1 >= 0 && var1 % 90 == 0 && var1 / 90 <= 3) {
         return var1;
      } else {
         throw new JsonParseException("Invalid rotation " + var1 + " found, only 0/90/180/270 allowed");
      }
   }
}
