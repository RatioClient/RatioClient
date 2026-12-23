package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class aMt {
   public static final aMo<aMt> cNx = new aMu();
   private final List<Integer> qp = new ArrayList<>();
   private int[] cQG;

   public int jd(int var1) {
      int var2 = this.size();
      if (this.cQG == null || this.cQG.length != var2) {
         this.cQG = new int[var2 + 1];
         int var3 = 0;
         int var4 = 0;

         for (int var6 : this.qp) {
            var4 += var6;
            this.cQG[var3++] = var4;
         }

         this.cQG[this.cQG.length - 1] = var4;
      }

      int var7 = var1 % (1 + this.cQG[this.cQG.length - 1]);

      for (int var8 = 0; var8 < var2; var8++) {
         if (this.cQG[var8] >= var7) {
            return var8;
         }
      }

      return -1;
   }

   public int size() {
      return this.qp.size();
   }
}
