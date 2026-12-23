package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

class asM {
   private static final asM.a bXF = new asM.a(new UUID(0L, 0L), 0);
   private final Map<UUID, asM.a> bXG = new HashMap<>();
   private int adj;

   public boolean ac(UI var1) {
      return db.minecraft.Vt() ? var1.XR() <= 0 : this.ad(var1) == 0;
   }

   public int ad(UI var1) {
      if (db.minecraft.Vt()) {
         return var1.QQ();
      } else {
         asM.a var2 = this.bXG.getOrDefault(var1.WI(), bXF);
         int var3 = this.adj - var2.bXJ;
         int var4 = var2.bXI - (int)Math.signum((float)var2.bXI) * var3;
         if ((var2.bXI < 0 || var4 > 0) && (var2.bXI >= 0 || var4 < 0)) {
            return var4;
         } else {
            this.bXG.remove(var1.WI());
            return 0;
         }
      }
   }

   public void a(asM.a... var1) {
      for (asM.a var5 : var1) {
         var5.bXJ = this.adj;
         this.bXG.put(var5.bXH, var5);
      }
   }

   public void tick() {
      this.adj++;
   }

   public void reset() {
      this.bXG.clear();
      this.adj = 0;
   }

   public static class a {
      private final UUID bXH;
      private final int bXI;
      private int bXJ;

      public a(UUID var1, int var2) {
         this.bXH = var1;
         this.bXI = var2;
      }
   }
}
