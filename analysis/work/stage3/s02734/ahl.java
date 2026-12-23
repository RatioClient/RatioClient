package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;

public final class ahl implements ahg {
   private final ahG bfn;
   private final ahy bff;
   private ahy bfo;
   private boolean bfh;

   public static ahl b(ahG var0, ahy var1) {
      return new ahl(var0, var1);
   }

   ahl(ahG var1, ahy var2) {
      this.bfn = var1;
      this.bff = var2;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      this.bfo = this.bfn.aBd();
      this.bfn.b(this.bff);
      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      this.bfn.b(this.bfo);
      this.bfh = false;
   }
}
