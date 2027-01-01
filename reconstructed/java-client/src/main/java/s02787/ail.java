package net.badlion.a;
import mc.*;


import java.io.IOException;
import com.google.gson.stream.JsonReader;

@aBN
public class ail {
   private final long time;
   private final String target;

   public ail(long var1, String var3) {
      this.time = var1;
      this.target = var3;
   }

   public aho aCl() {
      return new aho(this.time, this.target);
   }

   @Deprecated
   public static ahC C(JsonReader var0) throws IOException {
      var0.beginObject();
      var0.nextName();
      long var1 = var0.nextLong();
      var0.nextName();
      String var3 = var0.nextString();
      var0.endObject();
      return new aho(var1, var3);
   }
}
