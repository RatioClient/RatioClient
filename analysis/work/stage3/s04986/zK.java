package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;

class zK implements zJ.b {
   zK(zJ var1) {
      this.WX = var1;
   }

   public List<String> get() {
      return zJ.a(this.WX) == null ? Collections.emptyList() : zJ.a(this.WX).BB().dB(false);
   }
}
