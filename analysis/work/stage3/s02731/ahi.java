package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;

public final class ahi implements ahg {
   private final ahy bff;
   private final ahL bfg;
   private boolean bfh;

   public static ahi b(ahy var0, ahL var1) {
      return new ahi(var0, var1);
   }

   ahi(ahy var1, ahL var2) {
      this.bff = var1;
      this.bfg = var2;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      this.bff.g(this.bfg);
      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      this.bff.f(this.bfg);
      this.bfh = false;
   }
}
