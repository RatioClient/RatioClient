package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class aF extends TypeAdapter<bgr> {

   public bgr read(JsonReader var1) throws IOException {
      return this.j(var1);
   }

   public void write(JsonWriter var1, bgr var2) throws IOException {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgr j(JsonReader var1) throws IOException {
      return k(var1);
   }

   public static bgr k(JsonReader var0) throws IOException {
      bgq var1 = bgq.a;
      bgq var2 = bgq.a;
      bgq var3 = bgq.a;
      bgq var4 = bgq.a;
      bgq var5 = bgq.a;
      bgq var6 = bgq.a;
      var0.beginObject();

      while (var0.hasNext()) {
         String var7 = var0.nextName();
         switch (var7) {
            case "thirdperson":
               var1 = aG.m(var0);
               break;
            case "firstperson":
               var2 = aG.m(var0);
               break;
            case "head":
               var3 = aG.m(var0);
               break;
            case "gui":
               var4 = aG.m(var0);
               break;
            case "ground":
               var5 = aG.m(var0);
               break;
            case "fixed":
               var6 = aG.m(var0);
               break;
            default:
               var0.skipValue();
         }
      }

      var0.endObject();
      return new bgr(var1, var2, var3, var4, var5, var6);
   }
}
