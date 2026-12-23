package net.badlion.a;
import mc.*;

import java.util.List;

public class aLi implements aLa {
   @Override
   public void d(aKU var1) {
      int var2 = this.g(var1);
      var1.cMk.iT(var2);
      var1.cMk.a(var1);
   }

   @Override
   public boolean isOverlay() {
      return true;
   }

   private int g(aKU var1) {
      List var2 = var1.bFa();
      boolean var3 = var1.bEQ();
      boolean var4 = var1.bER();
      boolean var5 = var1.bES();
      boolean var6 = var1.bET();
      boolean var7 = var1.bEU();
      boolean var8 = var1.bEV();
      if (!var3 && var4 && !var5 && var6) {
         var1.cMk.a(null, (WJ)var2.get(3));
         if (var7) {
            var1.cMk.a(null, (WJ)var2.get(16));
            return 0;
         } else {
            return 1;
         }
      } else if (var3 && !var4 && !var5 && var6) {
         var1.cMk.a(null, (WJ)var2.get(4));
         if (var8) {
            var1.cMk.a(null, (WJ)var2.get(14));
            return 2;
         } else {
            return 3;
         }
      } else if (var3 && var4 && !var5 && var6) {
         var1.cMk.a(null, (WJ)var2.get(5));
         return 4;
      } else if (var3 && !var4 && var5 && var6) {
         var1.cMk.a(null, (WJ)var2.get(6));
         return 5;
      } else if (var3 && var4 && var5 && var6) {
         var1.cMk.a(null, (WJ)var2.get(8));
         return 6;
      } else {
         boolean var9 = var1.bEW();
         boolean var10 = var1.bEX();
         if (!var3 && var4 && var5 && !var6) {
            var1.cMk.a(null, (WJ)var2.get(10));
            if (var9) {
               var1.cMk.a(null, (WJ)var2.get(2));
               return 7;
            } else {
               return 8;
            }
         } else if (var3 && !var4 && var5 && !var6) {
            var1.cMk.a(null, (WJ)var2.get(11));
            if (var10) {
               var1.cMk.a(null, (WJ)var2.get(0));
               return 9;
            } else {
               return 10;
            }
         } else if (!var3 && var4 && var5 && var6) {
            var1.cMk.a(null, (WJ)var2.get(12));
            return 11;
         } else if (var3 && var4 && var5 && !var6) {
            var1.cMk.a(null, (WJ)var2.get(13));
            return 12;
         } else {
            byte var11 = 0;
            if (!var3 && !var4) {
               if (var5 || var6) {
                  var11 |= 1;
                  if (var5) {
                     var1.cMk.a(null, (WJ)var2.get(15));
                     var11 |= 2;
                  }

                  if (var6) {
                     var1.cMk.a(null, (WJ)var2.get(1));
                     var11 |= 4;
                  }
               }
            } else {
               if (var3) {
                  var1.cMk.a(null, (WJ)var2.get(9));
                  var11 |= 2;
               }

               if (var4) {
                  var1.cMk.a(null, (WJ)var2.get(7));
                  var11 |= 4;
               }
            }

            boolean var12 = var1.cMd;

            try {
               var1.cMj = true;
               var1.cMd = false;
               boolean var13 = var1.bEQ();
               boolean var14 = var1.bER();
               boolean var15 = var1.bES();
               boolean var16 = var1.bET();
               byte var17 = 0;
               int var18 = 0;
               if ((var13 || var15) && !var3 && !var5 && var7) {
                  var1.cMk.a(null, (WJ)var2.get(16));
                  var17 = (byte)(var17 | 1);
                  var18++;
               }

               if ((var14 || var15) && !var4 && !var5 && var8) {
                  var1.cMk.a(null, (WJ)var2.get(14));
                  var17 = (byte)(var17 | 2);
                  var18++;
               }

               if ((var14 || var16) && !var4 && !var6 && var10) {
                  var1.cMk.a(null, (WJ)var2.get(0));
                  var17 = (byte)(var17 | 4);
                  var18++;
               }

               if ((var13 || var16) && !var3 && !var6 && var9) {
                  var1.cMk.a(null, (WJ)var2.get(2));
                  var17 = (byte)(var17 | 8);
                  var18++;
               }

               if (var18 != 0) {
                  if (var18 > 1) {
                     var11 |= 8;
                     if ((var17 & 2) != 0 && (var17 & 4) != 0 || (var17 & 1) != 0 && (var17 & 8) != 0) {
                        var11 |= 16;
                     }

                     if ((var17 & 2) != 0 && (var17 & 4) != 0 || (var17 & 4) != 0 && (var17 & 8) != 0) {
                        var11 |= 32;
                     }
                  } else {
                     if ((var17 & 1) != 0 || (var17 & 2) != 0) {
                        var11 |= 16;
                     }

                     if ((var17 & 2) != 0 || (var17 & 4) != 0) {
                        var11 |= 32;
                     }
                  }
               }
            } finally {
               var1.cMj = false;
               var1.cMd = var12;
            }

            return var1.cMk.bFr().isEmpty() ? -1 : 13 + var11;
         }
      }
   }
}
