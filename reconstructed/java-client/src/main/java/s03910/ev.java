package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

public class ev extends TypeAdapter<net.badlion.a.ey> {





   public ey read(JsonReader var1) throws IOException {
      return this.u(var1);
   }

   public void write(JsonWriter var1, net.badlion.a.ey var2) {
      throw new UnsupportedOperationException("Not implemented");
   }

   public net.badlion.a.ey u(JsonReader var1) throws IOException {
      if (var1.peek() != JsonToken.BEGIN_OBJECT) {
         var1.skipValue();
         return null;
      } else {
         var1.beginObject();
         net.badlion.a.ey var2 = new net.badlion.a.ey("");

         while (var1.hasNext()) {
            String var3 = var1.nextName();
            switch (var3) {
               case "x":
                  var2.x = (float)var1.nextDouble();
                  break;
               case "y":
                  var2.y = (float)var1.nextDouble();
                  break;
               case "z":
                  var2.z = (float)var1.nextDouble();
                  break;
               case "sx":
                  var2.dK = (float)var1.nextDouble();
                  break;
               case "sy":
                  var2.dL = (float)var1.nextDouble();
                  break;
               case "sz":
                  var2.dM = (float)var1.nextDouble();
                  break;
               case "rx":
                  var2.pA = (float)var1.nextDouble();
                  break;
               case "ry":
                  var2.pB = (float)var1.nextDouble();
                  break;
               case "rz":
                  var2.pC = (float)var1.nextDouble();
                  break;
               default:
                  var1.skipValue();
            }
         }

         var1.endObject();
         return var2;
      }
   }
}
