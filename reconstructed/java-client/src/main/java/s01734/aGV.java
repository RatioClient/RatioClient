package net.badlion.a;
import mc.*;


import com.google.gson.TypeAdapter;
import java.io.IOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import org.apache.commons.lang3.mutable.MutableInt;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aGV extends TypeAdapter<MutableInt> {





   public MutableInt read(JsonReader var1) throws IOException {
      return this.I(var1);
   }

   private static final Logger LOGGER = LogManager.getLogger(aGV.class);

   public void write(JsonWriter var1, MutableInt var2) throws IOException {
      var1.beginObject();
      var1.name("value");
      var1.value(var2.intValue());
      var1.endObject();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public MutableInt I(JsonReader var1) throws IOException {
      MutableInt var2 = new MutableInt();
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
               var2.setValue(var1.nextInt());
               if (!var4) {
                  return var2;
               }
               break;
            case NAME:
               var3 = var1.nextName();
               break;
            default:
               LOGGER.info("Unexpected Field MI: " + var5 + " fieldName: " + var3 + " obj: " + var4);
               return null;
         }
      }

      var1.endObject();
      return var2;
   }
}
