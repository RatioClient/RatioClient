package net.badlion.a;
import mc.*;
import mc.cq;


import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;

public class aE extends TypeAdapter<bgi> {

   public bgi read(JsonReader var1) throws IOException {
      return this.h(var1);
   }

   public void write(JsonWriter var1, bgi var2) {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgi h(JsonReader var1) throws IOException {
      return i(var1);
   }

   public static bgi i(JsonReader var0) throws IOException {
      cq var1 = null;
      int var2 = -1;
      String var3 = null;
      float[] var4 = null;
      int var5 = 0;
      var0.beginObject();

      while (var0.hasNext()) {
         String var6 = var0.nextName();
         switch (var6) {
            case "cullface":
               var1 = cq.a(var0.nextString());
               break;
            case "tintindex":
               var2 = var0.nextInt();
               break;
            case "texture":
               var3 = var0.nextString();
               break;
            case "uv":
               var4 = aC.c(var0);
               break;
            case "rotation":
               var5 = aC.d(var0);
               break;
            default:
               var0.skipValue();
         }
      }

      var0.endObject();
      if (var3 == null) {
         throw new JsonParseException("Missing texture");
      } else {
         return new bgi(var1, var2, var3, new bgk(var4, var5));
      }
   }
}
