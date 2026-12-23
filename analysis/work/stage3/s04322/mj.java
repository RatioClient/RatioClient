package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;
import java.util.Locale;

class mj implements Predicate<aeN> {
   mj(mh var1, String var2) {
      this.EW = var1;
      this.EX = var2;
   }

   public boolean b(aeN var1) {
      return var1.BB().getDisplayName().toLowerCase(Locale.ROOT).contains(this.EX);
   }
}
