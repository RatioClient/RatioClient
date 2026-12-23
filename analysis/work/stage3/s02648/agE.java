package net.badlion.a;
import mc.*;

import com.google.common.collect.ImmutableList;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Collection;

public abstract class agE extends ahI<Integer> {
   public ahN<Integer> bea = new ahO.c(this, false);

   public agE(String var1, String var2, ahM var3, Integer var4) {
      super(var1, var2, var3, var4);
   }

   @Override
   public Collection<ahN<Integer>> aAx() {
      return ImmutableList.of(this.bea);
   }

   public void a(JsonWriter var1, Integer var2) {
      if (var2 == null) {
         var1.nullValue();
      } else {
         var1.value(var2);
      }
   }

   public Integer w(JsonReader var1) {
      JsonToken var2 = var1.peek();
      return var2 == JsonToken.NUMBER ? var1.nextInt() : null;
   }

   public static class a extends agE {
      public a(String var1, String var2, ahM var3, Integer var4) {
         super(var1, var2, var3, var4);
      }

      public void a(Integer var1, Object var2) {
      }
   }

   public static class b extends agE {
      public b(String var1, String var2, ahM var3, Integer var4) {
         super(var1, var2, var3, var4);
      }

      public void a(Integer var1, Object var2) {
         if (var2 instanceof agz) {
            ((agz)var2).eV(var1);
         }
      }
   }

   public static class c extends agE {
      public c(String var1, String var2, ahM var3, Integer var4) {
         super(var1, var2, var3, var4);
         this.bea = new ahO.c(this, true);
      }

      public void a(Integer var1, Object var2) {
         if (var2 instanceof agA) {
            ((agA)var2).setTime(var1.intValue());
         }
      }
   }
}
