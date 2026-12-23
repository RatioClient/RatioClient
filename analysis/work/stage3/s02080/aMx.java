package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.commons.lang3.StringEscapeUtils;

public class aMx {
   private final List<aMy> cQH = new ArrayList<>();

   public aMx(Map<String, String> var1) {
      for (Entry var3 : var1.entrySet()) {
         this.cQH.add(this.al((String)var3.getKey(), (String)var3.getValue()));
      }
   }

   public boolean y(VN var1) {
      for (aMy var3 : this.cQH) {
         if (!var3.y(var1)) {
            return false;
         }
      }

      return true;
   }

   public boolean az(Vg var1) {
      return this.y(var1.aaN());
   }

   private aMy al(String var1, String var2) {
      var2 = StringEscapeUtils.unescapeJava(var2);
      boolean var3 = var2.startsWith("!");
      String var4 = var3 ? var2.substring(1) : var2;
      Object var5;
      if (var4.startsWith("exists:")) {
         var4 = var4.substring(var4.indexOf(":") + 1);
         var5 = new aMz(var1, Boolean.parseBoolean(var4));
      } else if (var4.startsWith("range:")) {
         var4 = var4.substring(var4.indexOf(":") + 1);
         var5 = new aMB(var1, aMp.cQu.parse(var4, null));
      } else if (var4.startsWith("raw:")) {
         var4 = var4.substring(var4.indexOf(":") + 1);
         var5 = new aMC(var1, var4);
      } else {
         var5 = new aMA(var1, new aMl(var4));
      }

      if (var3) {
         ((aMy)var5).invert();
      }

      return (aMy)var5;
   }
}
