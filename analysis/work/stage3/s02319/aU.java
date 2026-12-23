package net.badlion.a;
import mc.*;

import java.util.ArrayList;

public class aU implements oh {
   public void a(oq var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var1.o_(); var3++) {
         zx var4 = var1.a(var3);
         if (var4 != null) {
            var2.add(var4.getBadlionItemStack());
         } else {
            var2.add(null);
         }
      }

      ais.bhP.aw(var2);
   }
}
