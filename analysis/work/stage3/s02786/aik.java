package net.badlion.a;
import mc.*;

import com.google.gson.stream.JsonReader;
import java.lang.reflect.Constructor;
import org.jetbrains.annotations.Nullable;

@aBN
public class aik {
   private final String name;
   private final long startTime;
   private final long endTime;
   private final String settings;

   public aik(String var1, long var2, long var4, String var6) {
      this.name = var1;
      this.startTime = var2;
      this.endTime = var4;
      this.settings = var6;
   }

   @Nullable
   public agS aAB() {
      try {
         Constructor var1 = Class.forName(this.name).getConstructor(long.class, long.class);
         agS var2 = (agS)var1.newInstance(this.startTime, this.endTime);
         if (!this.settings.isEmpty()) {
            var2.deserialize(this.settings);
         }

         return var2;
      } catch (Exception var3) {
         return null;
      }
   }

   @Deprecated
   public static agS B(JsonReader var0) {
      var0.beginObject();
      var0.nextName();
      String var1 = var0.nextString();
      var0.nextName();
      long var2 = var0.nextLong();
      var0.nextName();
      long var4 = var0.nextLong();
      var0.nextName();
      String var6 = var0.nextString();
      var0.endObject();

      try {
         Constructor var7 = Class.forName(var1).getConstructor(long.class, long.class);
         agS var8 = (agS)var7.newInstance(var2, var4);
         if (!var6.isEmpty()) {
            var8.deserialize(var6);
         }

         return var8;
      } catch (Exception var9) {
         var9.printStackTrace();
         return null;
      }
   }
}
