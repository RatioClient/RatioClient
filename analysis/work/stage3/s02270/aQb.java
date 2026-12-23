package net.badlion.a;
import mc.*;

import java.util.UUID;

public class aQb implements WB {
   public static aQb cWp = new aQb();

   @Override
   public Yc p(UUID var1) {
      bpo var2 = ave.A().G();
      if (var2 == null) {
         return null;
      } else {
         pk var3 = var2.a(var1);
         return var3 == null ? null : var3.o.getBadlionWorld();
      }
   }
}
