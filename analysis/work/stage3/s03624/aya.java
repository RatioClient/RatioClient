package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.annotations.SerializedName;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.List;

public class aya extends axT {
   public aya(String var1) {
      super(var1);
   }

   @Override
   protected Collection<axS> bmA() {
      String var1 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
      aya.b var2 = (aya.b)db.iR.fromJson(var1, aya.b.class);
      ArrayList var3 = new ArrayList();

      for (aya.a var5 : var2.data) {
         axS var6 = new axS();
         var6.lc(var5.name);
         axP var7 = var6.bmx();
         if (var5.location == null) {
            var7.b(net.badlion.a.ayv.TYPE).setValue(false);
         } else {
            asw.b var8 = null;

            for (asw.b var12 : asw.b.values()) {
               if (var12.matches(var5.location)) {
                  var8 = var12;
                  break;
               }
            }

            if (var8 != null) {
               var7.a(var8);
            } else {
               var7.b(net.badlion.a.ayv.TYPE).setValue(false);
            }
         }

         for (JsonArray var14 : var5.points) {
            axR var15 = new axR();
            var15.B(var14.get(0).getAsInt());
            var15.C(var14.get(1).getAsInt());
            var15.D(var14.get(2).getAsInt());
            if (var14.size() == 4) {
               var15.setName(var14.get(3).getAsString());
            } else {
               var15.setName("");
            }

            var6.a(var15);
         }

         var3.add(var6);
      }

      return var3;
   }

   @aBN
   private static class a {
      @SerializedName("package")
      public String name;
      public String location;
      public Boolean active;
      public List<JsonArray> points;
   }

   @aBN
   private static class b {
      public List<aya.a> data;
   }
}
