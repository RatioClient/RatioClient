package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.List;
import org.apache.commons.lang3.Validate;

public class cp extends TypeAdapter<bph> {

   public bph read(JsonReader var1)  throws IOException {
      return this.s(var1);
   }

   public void write(JsonWriter var1, bph var2)  throws IOException {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bph s(JsonReader var1)  throws IOException {
      bph var2 = new bph();
      List var3 = var2.a();
      var2.a(bpg.a);
      var1.beginObject();

      while (var1.hasNext()) {
         String var4 = var1.nextName();
         if ("replace".equals(var4)) {
            var2.a(var1.nextBoolean());
         } else if ("category".equals(var4)) {
            bpg var12 = bpg.a(var1.nextString());
            Validate.notNull(var12, "Invalid category", new Object[0]);
            var2.a(var12);
         } else if (!"sounds".equals(var4)) {
            var1.skipValue();
         } else {
            var1.beginArray();

            while (var1.hasNext()) {
               bph.a var5 = new bph.a();
               if (var1.peek() == JsonToken.STRING) {
                  var5.a(var1.nextString());
               } else {
                  var1.beginObject();

                  while (var1.hasNext()) {
                     String var6 = var1.nextName();
                     switch (var6) {
                        case "name":
                           var5.a(var1.nextString());
                           break;
                        case "type":
                           bph.a.a var8 = bph.a.a.a(var1.nextString());
                           Validate.notNull(var8, "Invalid type", new Object[0]);
                           var5.a(var8);
                           break;
                        case "volume":
                           float var9 = (float)var1.nextDouble();
                           Validate.isTrue(var9 > 0.0F, "Invalid volume", new Object[0]);
                           var5.a(var9);
                           break;
                        case "pitch":
                           float var10 = (float)var1.nextDouble();
                           Validate.isTrue(var10 > 0.0F, "Invalid pitch", new Object[0]);
                           var5.b(var10);
                           break;
                        case "weight":
                           int var11 = var1.nextInt();
                           Validate.isTrue(var11 > 0, "Invalid weight", new Object[0]);
                           var5.a(var11);
                           break;
                        case "stream":
                           var5.a(var1.nextBoolean());
                           break;
                        default:
                           var1.skipValue();
                     }
                  }

                  var1.endObject();
               }

               var3.add(var5);
            }

            var1.endArray();
         }
      }

      var1.endObject();
      return var2;
   }
}
