package net.badlion.a;
import mc.*;

import java.util.Map;

public class akk {
   private final boolean bqZ;
   private final boolean bra;
   private final int brb;
   private final Map<String, amR> brc;

   akk(boolean var1, boolean var2, int var3, Map<String, amR> var4) {
      this.bqZ = var1;
      this.bra = var2;
      this.brb = var3;
      this.brc = var4;
   }

   public boolean aIm() {
      return this.bqZ;
   }

   public boolean isSatisfied() {
      return this.bra;
   }

   public boolean N(Vg var1) {
      amR var2 = this.brc.get(var1.getDisplayName());
      return var2 != null ? var1.getStackSize() <= var2.aOy() : var1.getStackSize() <= this.brb;
   }
}
