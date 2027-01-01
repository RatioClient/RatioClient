package net.badlion.a;
import mc.*;


import com.google.gson.JsonElement;
import com.google.gson.JsonIOException;
import com.google.gson.JsonObject;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.Streams;
import com.google.gson.internal.bind.JsonTreeReader;
import com.google.gson.internal.bind.JsonTreeWriter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

class aHa<T> extends TypeAdapter<T> {
   private final aGZ czP;
   private final TypeAdapter czK;
   aHa(aGZ var1, TypeAdapter var2) {
      this.czP = var1;
      this.czK = var2;
   }

   public void write(JsonWriter var1, T var2)  throws IOException {
      if (var2 == null) {
         this.czK.write(var1, var2);
      } else {
         JsonTreeWriter var3 = new JsonTreeWriter();
         this.czK.write(var3, var2);
         JsonElement var4 = var3.get();
         if (!(var4 instanceof JsonObject)) {
            throw new JsonIOException("Not a json object: " + var4);
         } else {
            JsonObject var5 = (JsonObject)var4;
            this.czP.a((net.badlion.clientcommon.mods.render.bF)var2, var5);
            Streams.write(var5, var1);
         }
      }
   }

   public T read(JsonReader var1)  throws IOException {
      JsonElement var2 = Streams.parse(var1);
      this.czP.k(var2);
      return (T)this.czK.read(new JsonTreeReader(var2));
   }
}
