package net.badlion.clientcommon.util;
import mc.*;


import com.google.gson.TypeAdapter;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Map;

class as<T> extends TypeAdapter<T> {
   private final ar cFb;
   private final Map cFa;
   as(ar var1, Map var2) {
      this.cFb = var1;
      this.cFa = var2;
   }


   public void write(JsonWriter var1, T var2) throws IOException {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.value(ar.a(this.cFb, var2));
      }
   }

   public T read(JsonReader var1) throws IOException {
      if (var1.peek() == JsonToken.NULL) {
         var1.nextNull();
         return null;
      } else {
         return (T)this.cFa.get(var1.nextString());
      }
   }
}
