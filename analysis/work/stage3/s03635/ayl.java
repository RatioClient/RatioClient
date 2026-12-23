package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

public class ayl extends axT {
   public ayl(String var1) {
      super(var1);
   }

   protected Collection<net.badlion.a.ayl.a> bmK() {
      Map var1 = (Map)db.iR.fromJson(this.data, new net.badlion.a.aym(this).getType());
      return var1.values();
   }

   @Override
   protected Collection<axS> bmA() {
      HashMap var1 = new HashMap();

      for (net.badlion.a.ayl.a var3 : this.bmK()) {
         String var4 = var3.area != null && !var3.area.isEmpty() ? var3.area : "Imported Waypoints";
         axS var5 = var1.computeIfAbsent(var4, var0 -> {
            axS var1x = new axS();
            var1x.lc(var0);
            axP var2 = var1x.bmx();
            asw.b var3x = null;

            for (asw.b var7 : asw.b.values()) {
               if (var7.matches(var0)) {
                  var3x = var7;
                  break;
               }
            }

            if (var3x != null) {
               var2.a(var3x);
            } else {
               var2.b(net.badlion.a.ayv.TYPE).setValue(false);
            }

            return var1x;
         });
         axR var6 = new axR();
         var6.B(var3.x.intValue());
         var6.C(var3.y.intValue());
         var6.D(var3.z.intValue());
         var6.setName(var3.options.name);
         var5.a(var6);
      }

      return var1.values();
   }

   @aBN
   protected static class a {
      public Integer x;
      public Integer y;
      public Integer z;
      public String area;
      public net.badlion.a.ayl.b options;
   }

   @aBN
   protected static class b {
      public String name;
   }
}
