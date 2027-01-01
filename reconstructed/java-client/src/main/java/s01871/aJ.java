package net.badlion.a;
import mc.*;
import mc.jy;


import com.google.gson.JsonParseException;
import com.google.gson.TypeAdapter;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.StringUtils;

public class aJ extends TypeAdapter<bgl> {

   public bgl read(JsonReader var1)  throws IOException {
      return this.r(var1);
   }

   public void write(JsonWriter var1, bgl var2)  throws IOException {
      throw new UnsupportedOperationException("Not implemented");
   }

   public bgl r(JsonReader var1)  throws IOException {
      Object var2 = Collections.emptyList();
      String var3 = "";
      Object var4 = Collections.emptyMap();
      boolean var5 = true;
      bgr var6 = bgr.a;
      var1.beginObject();

      while (var1.hasNext()) {
         String var7 = var1.nextName();
         switch (var7) {
            case "elements":
               var2 = new ArrayList();
               var1.beginArray();

               while (var1.hasNext()) {
                  ((List)var2).add(aD.f(var1));
               }

               var1.endArray();
               break;
            case "parent":
               var3 = var1.nextString();
               break;
            case "textures":
               var4 = new HashMap();
               var1.beginObject();

               while (var1.hasNext()) {
                  ((Map)var4).put(var1.nextName(), var1.nextString());
               }

               var1.endObject();
               break;
            case "ambientocclusion":
               var5 = var1.nextBoolean();
               break;
            case "display":
               var6 = aF.k(var1);
               break;
            default:
               var1.skipValue();
         }
      }

      var1.endObject();
      boolean var9 = StringUtils.isEmpty(var3);
      boolean var10 = ((List)var2).isEmpty();
      if (var10 && var9) {
         throw new JsonParseException("BlockModel requires either elements or parent, found neither");
      } else if (!var9 && !var10) {
         throw new JsonParseException("BlockModel requires either elements or parent, found both");
      } else {
         return var10
            ? new bgl(new jy(var3), (Map<String, String>)var4, var5, true, var6)
            : new bgl((List<bgh>)var2, (Map<String, String>)var4, var5, true, var6);
      }
   }
}
