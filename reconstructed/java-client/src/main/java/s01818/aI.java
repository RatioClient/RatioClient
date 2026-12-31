package net.badlion.a;
import mc.*;
import mc.jy;


import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import mc.bgm.c;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

public class aI extends TypeAdapter<bgm.c> {
   public c read(JsonReader var1) throws IOException {
      return this.p(var1);
   }


   public void write(JsonWriter var1, bgm.c var2) {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgm.c p(JsonReader var1) throws IOException {
      return q(var1);
   }

   public static bgm.c q(JsonReader var0) throws IOException {
      String var1 = null;
      int var2 = 0;
      int var3 = 0;
      boolean var4 = false;
      int var5 = 1;
      var0.beginObject();

      while (var0.hasNext()) {
         String var6 = var0.nextName();
         switch (var6) {
            case "uvlock":
               if (var0.peek() == JsonToken.BOOLEAN) {
                  var4 = var0.nextBoolean();
               } else {
                  var4 = Boolean.parseBoolean(var0.nextString());
               }
               break;
            case "weight":
               var5 = var0.nextInt();
               break;
            case "model":
               var1 = var0.nextString();
               break;
            case "x":
               var2 = var0.nextInt();
               break;
            case "y":
               var3 = var0.nextInt();
               break;
            default:
               var0.skipValue();
         }
      }

      var0.endObject();
      if (var1 == null) {
         throw new JsonParseException("No block location");
      } else {
         bor var8 = bor.a(var2, var3);
         if (var8 == null) {
            throw new JsonParseException("Invalid BlockModelRotation x: " + var2 + ", y: " + var3);
         } else {
            return new bgm.c(s(var1), var8, var4, var5);
         }
      }
   }

   private static jy s(String var0) {
      jy var1 = new jy(var0);
      return new jy(var1.b(), "block/" + var1.a());
   }
}
