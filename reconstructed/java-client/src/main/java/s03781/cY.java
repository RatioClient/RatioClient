package net.badlion.a;
import mc.*;
import mc.cj;


import com.google.common.collect.AbstractIterator;

final class cY extends AbstractIterator<cj.a> {
   private final int iI;
   private final int iJ;
   private final int iK;
   private final int iL;
   private final int iM;
   private final int iN;
   private cj.a iH;

   cY(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.iI = var1;
      this.iJ = var2;
      this.iK = var3;
      this.iL = var4;
      this.iM = var5;
      this.iN = var6;
   }

   protected cj.a eU() {
      cj.a var1 = this.iH;
      if (var1 == null) {
         var1 = new cj.a(this.iI, this.iJ, this.iK);
         return this.iH = var1;
      } else {
         int var2 = var1.n();
         int var3 = var1.o();
         int var4 = var1.p();
         if (var2 == this.iL && var3 == this.iM && var4 == this.iN) {
            return (cj.a)this.endOfData();
         } else {
            if (var2 < this.iL) {
               var2++;
            } else if (var3 < this.iM) {
               var2 = this.iI;
               var3++;
            } else if (var4 < this.iN) {
               var2 = this.iI;
               var3 = this.iJ;
               var4++;
            }

            return var1.c(var2, var3, var4);
         }
      }
   }

   protected Object computeNext() {
      return this.eU();
   }
}
