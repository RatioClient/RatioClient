package net.badlion.a;
import mc.*;


import com.google.common.base.Function;

class ss implements Function<Boolean, Boolean> {
   final sr Nn;
   ss(sr var1) {
      this.Nn = var1;
   }

   public Boolean d(Boolean var1) {
      db.getInstance().getActiveModProfile().getReplay().azu().setValue(var1);
      return null;
   }

   @Override
   public Boolean apply(Boolean var1) {
      return this.d(var1);
   }
}
