package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import net.badlion.a.gD.a;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;

public class aGQ extends TypeAdapter<gD.a> {
   public a read(JsonReader var1) throws IOException {
      return this.F(var1);
   }


   private static final gD.a[] czN = gD.a.values();

   public void write(JsonWriter var1, gD.a var2) throws IOException {
      if (var2 != gD.a.NONE && var2 != null) {
         var1.value(var2.ordinal());
      } else {
         var1.value(-1L);
      }
   }

   public gD.a F(JsonReader var1) throws IOException {
      int var2 = var1.nextInt();
      return var2 == -1 ? gD.a.NONE : czN[var2];
   }
}
