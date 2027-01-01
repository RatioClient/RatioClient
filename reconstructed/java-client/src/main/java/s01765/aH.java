package net.badlion.a;
import mc.*;


import com.google.gson.JsonSyntaxException;
import com.google.gson.TypeAdapter;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import mc.bgm;

public class aH extends TypeAdapter<bgm> {

   public bgm read(JsonReader var1) throws IOException {
      return this.o(var1);
   }

   public void write(JsonWriter var1, bgm var2) {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgm o(JsonReader var1) throws IOException {
      ArrayList<bgm.d> var2 = null;
      var1.beginObject();

      while (var1.hasNext()) {
         String var3 = var1.nextName();
         if ("variants".equals(var3)) {
            var2 = new ArrayList<>();
            var1.beginObject();

            while (var1.hasNext()) {
               String var5 = var1.nextName();
               Object var4;
               if (var1.peek() != JsonToken.BEGIN_ARRAY) {
                  var4 = Collections.singletonList(aI.q(var1));
               } else {
                  var4 = new ArrayList();
                  var1.beginArray();

                  while (var1.hasNext()) {
                     ((List)var4).add(aI.q(var1));
                  }

                  var1.endArray();
               }

               var2.add(new bgm.d(var5, (List<bgm.c>)var4));
            }

            var1.endObject();
         } else {
            var1.skipValue();
         }
      }

      var1.endObject();
      if (var2 == null) {
         throw new JsonSyntaxException("Missing variants");
      } else {
         return new bgm(var2);
      }
   }
}
