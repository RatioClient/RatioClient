package net.badlion.a;
import mc.*;


import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import org.joml.Vector3d;

public class agD implements ahb {
   public agC aAw() {
      return this.aAv();
   }

   public static final ahM bdU = new agJ("camera", "");
   public static final ahL<Vector3d> bdV = new agF("position", "", bdU, new Vector3d(0.0, 0.0, 0.0));
   public static final ahL<agu> bdW = new agK("rotation", "", bdU, new agu(0.0F, 0.0F, 0.0F));
   public static final ahL<Integer> bdX = new agE.c("timestamp", "", null, 0);
   public static final ahL<Integer> bdY = new agE.b("spectate", "", null, 0);
   public static final ahL<Integer> bdZ = new agE.a("dimension", "", null, 0);

   public ahy aAr() {
      net.badlion.a.ahv var1 = new net.badlion.a.ahv(0.5);
      var1.f(bdV);
      var1.f(bdW);
      return var1;
   }

   public ahy aAs() {
      ahz var1 = new ahz();
      var1.f(bdY);
      return var1;
   }

   public ahy aAt() {
      ahz var1 = new ahz();
      var1.f(bdX);
      return var1;
   }

   public agC aAu() {
      agC var1 = this.aAv();
      var1.aBe();
      var1.aBe();
      return var1;
   }

   public agC aAv() {
      agC var1 = new agC();
      var1.f(bdV);
      var1.f(bdW);
      var1.f(bdY);
      var1.f(bdX);
      var1.f(bdZ);
      return var1;
   }

   @Override
   public void a(JsonWriter var1, ahy var2) throws IOException {
      if (var2 instanceof ahz) {
         var1.value("linear");
      } else if (var2 instanceof ahw) {
         var1.value("cubic-spline");
      } else {
         if (!(var2 instanceof net.badlion.a.ahv)) {
            throw new IOException("Unknown interpolator type: " + var2);
         }

         var1.beginObject();
         var1.name("type").value("catmull-rom-spline");
         var1.name("alpha").value(((net.badlion.a.ahv)var2).aBo());
         var1.endObject();
      }
   }

   @Override
   public ahy v(JsonReader var1) throws IOException {
      JsonToken var2 = var1.peek();
      if (var2 == JsonToken.STRING) {
         String var4 = var1.nextString();
         return (ahy)(var4.equals("cubic-spline") ? new ahw() : new ahz());
      } else if (var2 == JsonToken.BEGIN_OBJECT) {
         var1.beginObject();
         var1.nextName();
         var1.nextString();
         var1.nextName();
         net.badlion.a.ahv var3 = new net.badlion.a.ahv(var1.nextDouble());
         var1.endObject();
         return var3;
      } else {
         return null;
      }
   }
}
