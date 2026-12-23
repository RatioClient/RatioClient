package net.badlion.a;
import mc.*;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;

public class agP {
   public static List<agO> gf(String var0) {
      ArrayList var1 = new ArrayList();
      JsonReader var2 = new JsonReader(new StringReader(var0));
      var2.beginArray();

      while (var2.hasNext()) {
         var1.add(A(var2));
      }

      var2.endArray();
      return var1;
   }

   private static agO A(JsonReader var0) {
      agO var1 = new agO();
      var0.beginObject();

      while (var0.hasNext()) {
         String var2 = var0.nextName();
         if (var2.equals("realTimestamp")) {
            var1.eW(var0.nextInt());
         } else {
            var0.beginObject();

            while (var0.hasNext()) {
               String var3 = var0.nextName();
               if (var3.equals("name")) {
                  var1.setName(var0.nextString());
               } else {
                  var0.beginObject();

                  while (var0.hasNext()) {
                     String var4 = var0.nextName();
                     if (var4.equals("x")) {
                        var1.B(var0.nextDouble());
                     } else if (var4.equals("y")) {
                        var1.C(var0.nextDouble());
                     } else if (var4.equals("z")) {
                        var1.D(var0.nextDouble());
                     } else if (var4.equals("yaw")) {
                        var1.cQ((float)var0.nextDouble());
                     } else if (var4.equals("pitch")) {
                        var1.setPitch((float)var0.nextDouble());
                     } else if (var4.equals("roll")) {
                        var1.cR((float)var0.nextDouble());
                     }

                     if (var0.peek() == JsonToken.NUMBER) {
                        var0.skipValue();
                     }
                  }

                  var0.endObject();
               }
            }

            var0.endObject();
         }
      }

      var0.endObject();
      return var1;
   }

   public static String N(List<agO> var0) {
      StringWriter var1 = new StringWriter();
      JsonWriter var2 = new JsonWriter(var1);
      var2.beginArray();

      for (agO var4 : var0) {
         a(var4, var2);
      }

      var2.endArray();
      return var1.toString();
   }

   private static void a(agO var0, JsonWriter var1) {
      var1.beginObject();
      var1.name("realTimestamp").value(var0.getTime());
      var1.name("value");
      var1.beginObject();
      var1.name("name").value(var0.getName());
      var1.name("position");
      var1.beginObject();
      var1.name("x").value(var0.getX());
      var1.name("y").value(var0.getY());
      var1.name("z").value(var0.lg());
      var1.name("yaw").value(var0.getYaw());
      var1.name("pitch").value(var0.getPitch());
      var1.name("roll").value(var0.aAz());
      var1.endObject();
      var1.endObject();
      var1.endObject();
   }
}
