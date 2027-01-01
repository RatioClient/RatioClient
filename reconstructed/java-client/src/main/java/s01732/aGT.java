package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aGT extends TypeAdapter<MutableDouble> {





   public MutableDouble read(JsonReader var1)  throws IOException {
      return this.H(var1);
   }

   private static final Logger LOGGER = LogManager.getLogger(aGT.class);

   public void write(JsonWriter var1, MutableDouble var2)  throws IOException {
      var1.beginObject();
      var1.name("value");
      var1.value(var2.doubleValue());
      var1.endObject();
   }

   public MutableDouble H(JsonReader var1)  throws IOException {
      MutableDouble var2 = new MutableDouble();
      String var3 = "";
      boolean var4 = false;

      while (var1.hasNext()) {
         JsonToken var5 = var1.peek();
         switch (var5) {
            case BEGIN_OBJECT:
               var4 = true;
               var1.beginObject();
               break;
            case NULL:
               var1.nextNull();
               return null;
            case NUMBER:
               var2.setValue(var1.nextDouble());
               if (!var4) {
                  return var2;
               }
               break;
            case NAME:
               var3 = var1.nextName();
               break;
            default:
               LOGGER.info("Unexpected Field MD: " + var5 + " fieldName: " + var3 + " obj: " + var4);
               return null;
         }
      }

      var1.endObject();
      return var2;
   }
}
