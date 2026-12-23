package net.badlion.a;
import mc.*;

import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aGR extends TypeAdapter<MutableBoolean> {
   private static final Logger LOGGER = LogManager.getLogger(aGR.class);

   public void a(JsonWriter var1, MutableBoolean var2) {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.beginObject();
         var1.name("value");
         var1.value(var2.booleanValue());
         var1.endObject();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public MutableBoolean G(JsonReader var1) {
      MutableBoolean var2 = new MutableBoolean();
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
            case BOOLEAN:
               var2.setValue(var1.nextBoolean());
               if (!var4) {
                  return var2;
               }
               break;
            case NAME:
               var3 = var1.nextName();
               break;
            default:
               LOGGER.info("Unexpected Field MB: " + var5 + " fieldName: " + var3 + " obj: " + var4);
               return null;
         }
      }

      var1.endObject();
      return var2;
   }
}
