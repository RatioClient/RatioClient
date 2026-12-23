package net.badlion.a;
import mc.*;

import java.util.Date;

class up implements net.badlion.clientcommon.util.co<String> {
   up(un var1) {
      this.Pl = var1;
   }

   public String get() {
      long var1 = un.a(this.Pl).getLongValue();
      return LC.b("Starting time: ") + un.b(this.Pl).format(new Date(var1));
   }
}
