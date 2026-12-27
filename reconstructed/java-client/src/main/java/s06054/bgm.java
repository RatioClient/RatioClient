package mc;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import java.io.Reader;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.a.aH;
import net.badlion.a.aI;
import mc.bgm;

public class bgm {
   static final Gson a = new GsonBuilder().registerTypeAdapter(bgm.class, new aH()).registerTypeAdapter(bgm.c.class, new aI()).create();
   private final Map<String, bgm.d> b = Maps.newHashMap();

   public static bgm a(Reader var0) {
      return (bgm)a.fromJson(var0, bgm.class);
   }

   public bgm(Collection<bgm.d> var1) {
      for (bgm.d var3 : var1) {
         this.b.put(var3.a, var3);
      }
   }

   public bgm(List<bgm> var1) {
      for (bgm var3 : var1) {
         this.b.putAll(var3.b);
      }
   }

   public bgm.d b(String var1) {
      bgm.d var2 = this.b.get(var1);
      if (var2 == null) {
         throw new bgm.b();
      } else {
         return var2;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof bgm) {
         bgm var2 = (bgm)var1;
         return this.b.equals(var2.b);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.b.hashCode();
   }

   public static class a implements JsonDeserializer<bgm> {
      public bgm deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
         JsonObject var4 = var1.getAsJsonObject();
         List var5 = this.a(var3, var4);
         return new bgm((java.util.Collection<bgm.d>)var5);
      }

      protected List<bgm.d> a(JsonDeserializationContext var1, JsonObject var2) {
         JsonObject var3 = ni.s(var2, "variants");
         ArrayList var4 = Lists.newArrayList();

         for (Entry var6 : var3.entrySet()) {
            var4.add(this.a(var1, var6));
         }

         return var4;
      }

      protected bgm.d a(JsonDeserializationContext var1, Entry<String, JsonElement> var2) {
         String var3 = (String)var2.getKey();
         ArrayList var4 = Lists.newArrayList();
         JsonElement var5 = (JsonElement)var2.getValue();
         if (var5.isJsonArray()) {
            for (JsonElement var7 : var5.getAsJsonArray()) {
               var4.add((bgm.c)var1.deserialize(var7, bgm.c.class));
            }
         } else {
            var4.add((bgm.c)var1.deserialize(var5, bgm.c.class));
         }

         return new bgm.d(var3, var4);
      }
   }

   public class b extends RuntimeException {
   }

   public static class c {
      private final jy a;
      private final bor b;
      private final boolean c;
      private final int d;

      public c(jy var1, bor var2, boolean var3, int var4) {
         this.a = var1;
         this.b = var2;
         this.c = var3;
         this.d = var4;
      }

      public jy a() {
         return this.a;
      }

      public bor b() {
         return this.b;
      }

      public boolean c() {
         return this.c;
      }

      public int d() {
         return this.d;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof bgm.c)) {
            return false;
         } else {
            bgm.c var2 = (bgm.c)var1;
            return this.a.equals(var2.a) && this.b == var2.b && this.c == var2.c;
         }
      }

      @Override
      public int hashCode() {
         int var1 = this.a.hashCode();
         var1 = 31 * var1 + (this.b != null ? this.b.hashCode() : 0);
         return 31 * var1 + (this.c ? 1 : 0);
      }

      public static class a implements JsonDeserializer<bgm.c> {
         public bgm.c deserialize(JsonElement var1, Type var2, JsonDeserializationContext var3) {
            return this.a(var1, var2, var3);
         }

         public bgm.c a(JsonElement var1, Type var2, JsonDeserializationContext var3) {
            JsonObject var4 = var1.getAsJsonObject();
            String var5 = this.b(var4);
            bor var6 = this.a(var4);
            boolean var7 = this.d(var4);
            int var8 = this.c(var4);
            return new bgm.c(this.a(var5), var6, var7, var8);
         }

         private jy a(String var1) {
            jy var2 = new jy(var1);
            return new jy(var2.b(), "block/" + var2.a());
         }

         private boolean d(JsonObject var1) {
            return ni.a(var1, "uvlock", false);
         }

         protected bor a(JsonObject var1) {
            int var2 = ni.a(var1, "x", 0);
            int var3 = ni.a(var1, "y", 0);
            bor var4 = bor.a(var2, var3);
            if (var4 == null) {
               throw new JsonParseException("Invalid BlockModelRotation x: " + var2 + ", y: " + var3);
            } else {
               return var4;
            }
         }

         protected String b(JsonObject var1) {
            return ni.h(var1, "model");
         }

         protected int c(JsonObject var1) {
            return ni.a(var1, "weight", 1);
         }
      }
   }

   public static class d {
      public final String a;
      private final List<bgm.c> b;

      public d(String var1, List<bgm.c> var2) {
         this.a = var1;
         this.b = var2;
      }

      public List<bgm.c> b() {
         return this.b;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof bgm.d)) {
            return false;
         } else {
            bgm.d var2 = (bgm.d)var1;
            return !this.a.equals(var2.a) ? false : this.b.equals(var2.b);
         }
      }

      @Override
      public int hashCode() {
         int var1 = this.a.hashCode();
         return 31 * var1 + this.b.hashCode();
      }
   }
}
