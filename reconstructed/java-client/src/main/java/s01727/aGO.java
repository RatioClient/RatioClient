package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import net.badlion.a.Xv.a;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class aGO extends TypeAdapter<Xv.a> {
   public a read(JsonReader var1) throws IOException {
      return this.E(var1);
   }


   public void write(JsonWriter var1, Xv.a var2) throws IOException {
      if (var2 != null) {
         var1.value(var2.name());
      } else {
         var1.nullValue();
      }
   }

   public Xv.a E(JsonReader var1) throws IOException {
      try {
         int var2;
         try {
            var1.beginObject();
            var1.nextName();
            var2 = var1.nextInt();
            var1.endObject();
         } catch (IllegalStateException var4) {
            var2 = var1.nextInt();
         }

         switch (db.getInstance().fr()) {
            case v1_7:
            case v1_8:
            case v1_12:
               return (Xv.a)Xv.aOe.inverse().get(var2);
            default:
               return (Xv.a)Xv.aOf.inverse().get(var2);
         }
      } catch (NumberFormatException var5) {
         return var1.hasNext() ? Xv.a.valueOf(var1.nextString()) : null;
      }
   }
}
