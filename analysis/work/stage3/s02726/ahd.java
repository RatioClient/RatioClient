package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;

public final class ahd implements ahg {
   private final ahy bff;
   private final ahL bfg;
   private boolean bfh;

   public static ahd a(ahy var0, ahL var1) {
      return new ahd(var0, var1);
   }

   ahd(ahy var1, ahL var2) {
      this.bff = var1;
      this.bfg = var2;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      this.bff.f(this.bfg);
      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      this.bff.g(this.bfg);
      this.bfh = false;
   }
}
