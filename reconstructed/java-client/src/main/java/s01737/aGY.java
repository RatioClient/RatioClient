package net.badlion.a;
import mc.*;


import com.google.gson.JsonElement;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;

class aGY<T> extends TypeAdapter<T> {
   private final aGX czO;
   private final TypeAdapter czK;
   aGY(aGX var1, TypeAdapter var2) {
      this.czO = var1;
      this.czK = var2;
   }

   public void write(JsonWriter var1, T var2)  throws IOException {
      if (var2 != null) {
         JsonTreeWriter var3 = new JsonTreeWriter();
         this.czK.write(var3, var2);
         Streams.write(var3.get(), var1);
      }
   }

   public T read(JsonReader var1)  throws IOException {
      JsonElement var2 = Streams.parse(var1);

      try {
         return (T)this.czK.read(new JsonTreeReader(var2));
      } catch (MalformedJsonException var4) {
         return null;
      }
   }
}
