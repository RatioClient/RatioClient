package net.badlion.a;
import mc.*;

public class alb {
   private final akV bsC;

   public alb(akV var1) {
      this.bsC = var1;
   }

   public void a(alj var1, alw var2, alG var3, double var4, double var6, double var8, double var10) {
   }

   public void b(alj var1, alw var2, alG var3, double var4, double var6, double var8, double var10) {
      if (var3.aLA() != null) {
         aCN var12 = var1.a(var3.aLA(), true);
         boolean var13 = var3.aLB().aMd() == var3.aLC().aMd();
         double var14;
         double var16;
         double var18;
         double var20;
         if (var13) {
            var18 = var1.e(var2);
            var20 = var1.d(var2);
            var14 = var4 + var1.aKz() + var3.aLB().b(var1) + var1.c(var2);
            var16 = var6 + var1.aKz() + var3.aLB().c(var1) + var1.c(var2) / 2.0 - var20 / 2.0;
         } else {
            var18 = var1.d(var2);
            var20 = var1.e(var2);
            var14 = var4 + var1.aKz() + var3.aLB().b(var1) + var1.c(var2) / 2.0 - var18 / 2.0;
            var16 = var6 + var1.aKz() + var3.aLB().c(var1) + var1.c(var2);
         }

         this.bsC.b(var14 + var1.e(var2) / 2.0, var16 + var1.e(var2) / 2.0, var18, var20, var12);
      }
   }
}
