package net.badlion.clientcommon.util;
import mc.*;


import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Locale;

public class ar implements TypeAdapterFactory {
   static String a(ar var0, Object var1) {
      return var0.P(var1);
   }

   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      Class var3 = var2.getRawType();
      if (!var3.isEnum()) {
         return null;
      } else {
         HashMap var4 = new HashMap();

         for (Object var8 : var3.getEnumConstants()) {
            var4.put(this.P(var8), var8);
         }

         return new as<>(this, var4);
      }
   }

   private String P(Object var1) {
      return var1 instanceof Enum ? ((Enum)var1).name().toUpperCase(Locale.US) : var1.toString().toUpperCase(Locale.US);
   }
}
