package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;

public class YO {
   private final Map<String, YQ> aSc = new LinkedHashMap<>();
   private final Ys agJ;
   private final float agb;

   public YO(Ys var1, float var2) {
      this.agJ = var1;
      this.agb = var2;
   }

   public YQ a(YJ var1) {
      return this.a(var1, (String)null);
   }

   public YQ a(YJ var1, gN var2) {
      return this.u(var1.getName(), var2.nz());
   }

   public YQ a(YJ var1, String var2) {
      YQ var3 = this.u(var1.getName(), var2);
      var3.ez(var1.isCollapsed());
      return var3;
   }

   public YQ a(String var1, gN var2) {
      return this.u(var1, var2.nz());
   }

   public YQ fg(String var1) {
      return this.u(var1, (String)null);
   }

   public YQ u(String var1, String var2) {
      YQ var3 = this.aSc.get(var1);
      if (var3 == null) {
         var3 = new YQ(this.agJ, var1, var2, this.agb);
         this.aSc.put(var1, var3);
      }

      return var3;
   }

   public Map<String, Map<zu<?>, String>> r(Yq var1) {
      LinkedHashMap var2 = new LinkedHashMap();
      ArrayList var3 = new ArrayList<>(this.aSc.entrySet());
      Collections.sort(var3, new YP(this));

      for (Entry var5 : var3) {
         if (!((YQ)var5.getValue()).isEmpty()) {
            var2.put(var5.getKey(), ((YQ)var5.getValue()).r(var1));
         }
      }

      return var2;
   }
}
