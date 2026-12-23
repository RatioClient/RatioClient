package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

class auO implements Function<Boolean, Boolean> {
   auO(auK var1, auV var2) {
      this.cig = var1;
      this.cif = var2;
   }

   public Boolean d(Boolean var1) {
      this.cif.getGraphicModeSettings().jg().setEnabled(var1);
      return var1;
   }
}
