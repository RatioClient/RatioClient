package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.reflect.TypeToken;

public class aGX implements TypeAdapterFactory {
   public <T> TypeAdapter<T> create(Gson var1, TypeToken<T> var2) {
      if (!afK.class.isAssignableFrom(var2.getRawType())) {
         return null;
      } else {
         TypeAdapter var3 = var1.getDelegateAdapter(this, var2);
         return new aGY(this, var3);
      }
   }
}
