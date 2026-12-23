package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

class SV implements Um<Float> {
   SV(ST var1, Um var2, String var3) {
      this.aJC = var1;
      this.aJD = var2;
      this.aJE = var3;
   }

   public String b(@Nullable Float var1) {
      return this.aJD != null ? this.aJD.format(var1) : this.aJE.toString() + ": " + var1;
   }
}
