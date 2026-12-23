package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;

public final class ahf implements ahg {
   private boolean bfh;

   public static ahf aAT() {
      return new ahf();
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      var1.aBe();
      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      var1.getPaths().remove(var1.getPaths().size() - 1);
      this.bfh = false;
   }
}
