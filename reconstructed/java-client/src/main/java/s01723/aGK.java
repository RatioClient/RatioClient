package net.badlion.a;
import mc.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

class aGK<T> extends TypeAdapter<T> {
   private final aGJ czL;
   private final TypeAdapter czK;
   aGK(aGJ var1, TypeAdapter var2) {
      this.czL = var1;
      this.czK = var2;
   }

   public void write(JsonWriter var1, T var2) throws IOException {
      if (var2 == null) {
         this.czK.write(var1, var2);
      } else {
         StringWriter var3 = new StringWriter();
         this.czK.write(new JsonWriter(var3), var2);
         JsonObject var4 = (JsonObject)aGJ.bxP().fromJson(var3.toString(), JsonObject.class);
         Streams.write(var4, var1);
      }
   }

   public T read(JsonReader var1) throws IOException {
      JsonElement var2 = Streams.parse(var1);
      this.czL.k(var2);
      return (T)this.czK.read(new JsonReader(new StringReader(var2.toString())));
   }
}
