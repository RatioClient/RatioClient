package net.badlion.a;
import mc.*;
import mc.cq;
import mc.ns;
import static mc.cq.a.a;


import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.EnumMap;
import org.lwjgl.util.vector.Vector3f;

public class aD extends TypeAdapter<bgh> {

   public bgh read(JsonReader var1) throws IOException {
      return this.e(var1);
   }

   public void write(JsonWriter var1, bgh var2) {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgh e(JsonReader var1) throws IOException {
      return f(var1);
   }

   public static bgh f(JsonReader var0) throws IOException {
      Vector3f var1 = null;
      Vector3f var2 = null;
      bgj var3 = null;
      EnumMap var4 = null;
      boolean var5 = true;
      var0.beginObject();

      while (var0.hasNext()) {
         String var6 = var0.nextName();
         switch (var6) {
            case "from":
               var1 = g(var0);
               break;
            case "to":
               var2 = g(var0);
               break;
            case "rotation":
               Vector3f var15 = null;
               cq.a var16 = null;
               float var10 = Float.NaN;
               boolean var11 = false;
               var0.beginObject();

               while (var0.hasNext()) {
                  String var12 = var0.nextName();
                  switch (var12) {
                     case "origin":
                        var15 = g(var0);
                        var15.scale(0.0625F);
                        break;
                     case "axis":
                        String var14 = var0.nextString();
                        var16 = a(var14.toLowerCase());
                        if (var16 == null) {
                           throw new JsonParseException("Invalid rotation axis: " + var14);
                        }
                        break;
                     case "angle":
                        var10 = (float)var0.nextDouble();
                        if (var10 != 0.0F && ns.e(var10) != 22.5F && ns.e(var10) != 45.0F) {
                           throw new JsonParseException("Invalid rotation " + var10 + " found, only -45/-22.5/0/22.5/45 allowed");
                        }
                        break;
                     case "rescale":
                        var11 = var0.nextBoolean();
                        break;
                     default:
                        var0.skipValue();
                  }
               }

               var0.endObject();
               if (var15 == null) {
                  throw new JsonParseException("Missing origin");
               }

               if (var16 == null) {
                  throw new JsonParseException("Missing axis");
               }

               if (Float.isNaN(var10)) {
                  throw new JsonParseException("Missing angle");
               }

               var3 = new bgj(var15, var16, var10, var11);
               break;
            case "shade":
               if (var0.peek() != JsonToken.BOOLEAN) {
                  throw new JsonParseException("Expected shade to be a Boolean");
               }

               var5 = var0.nextBoolean();
               break;
            case "faces":
               var4 = new EnumMap<>(cq.class);
               var0.beginObject();

               while (var0.hasNext()) {
                  String var8 = var0.nextName();
                  cq var9 = cq.a(var8);
                  if (var9 == null) {
                     throw new JsonParseException("Unknown facing: " + var8);
                  }

                  var4.put(var9, aE.i(var0));
               }

               var0.endObject();
               break;
            default:
               var0.skipValue();
         }
      }

      var0.endObject();
      return new bgh(var1, var2, var4, var3, var5);
   }

   private static Vector3f g(JsonReader var0) throws IOException {
      var0.beginArray();
      Vector3f var1 = new Vector3f(Float.parseFloat(var0.nextString()), Float.parseFloat(var0.nextString()), Float.parseFloat(var0.nextString()));
      var0.endArray();
      return var1;
   }
}
