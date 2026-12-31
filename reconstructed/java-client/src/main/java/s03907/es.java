package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

public class es extends TypeAdapter<net.badlion.a.eq> {





   public eq read(JsonReader var1) throws IOException {
      return this.t(var1);
   }

   public void write(JsonWriter var1, net.badlion.a.eq var2) {
      throw new UnsupportedOperationException("Not implemented");
   }

   public net.badlion.a.eq t(JsonReader var1) throws IOException {
      if (var1.peek() != JsonToken.BEGIN_OBJECT) {
         var1.skipValue();
         return null;
      } else {
         var1.beginObject();
         net.badlion.a.eq var2 = new net.badlion.a.eq();

         while (var1.hasNext()) {
            String var3 = var1.nextName();
            switch (var3) {
               case "texture":
                  var2.texture = db.jd.dY(var1.nextString());
                  break;
               case "normals":
                  var2.pp = var1.nextBoolean();
                  break;
               case "visible":
                  var2.visible = var1.nextBoolean();
                  break;
               case "smooth":
                  var2.smooth = var1.nextBoolean();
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
