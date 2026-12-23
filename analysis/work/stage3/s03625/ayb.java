package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;

public class ayb extends axT {
   public ayb(String var1) {
      super(var1);
   }

   @Override
   protected Collection<axS> bmA() {
      String var1 = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(Base64.getDecoder().decode(this.data))).toString();
      List var2 = (List)db.iR.fromJson(var1, new ayc(this).getType());
      HashMap var3 = new HashMap();

      for (net.badlion.a.ayf var5 : var2) {
         String var6 = var5.bmI() == null ? "Imported Waypoints" : var5.bmI();
         ayg var7 = var3.computeIfAbsent(var6, var0 -> {
            ayg var1x = new ayg();
            var1x.lg(var0);
            var1x.setName(var0);
            return var1x;
         });
         var7.a(var5);
      }

      ArrayList var8 = new ArrayList();

      for (ayg var10 : var3.values()) {
         var8.add(var10.bmJ());
      }

      return var8;
   }
}
