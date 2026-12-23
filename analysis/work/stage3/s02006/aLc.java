package net.badlion.a;
import mc.*;

public class aLc extends aLb {
   @Override
   public int e(aKU var1) {
      boolean var2 = var1.bEQ();
      boolean var3 = var1.bER();
      boolean var4 = var1.bES();
      boolean var5 = var1.bET();
      Xk var6 = null;
      if (var1.bFb()) {
         var6 = var1.qx.a(var1.cLZ, 1);
         var2 &= !var1.N(var6);
         var3 &= !var1.O(var6);
         var4 &= !var1.P(var6);
         var5 &= !var1.Q(var6);
      }

      byte var7 = 0;
      if (!var2 && !var3 && !var4 && !var5) {
         var7 = 0;
      } else if (!var2 && var3 && !var4 && !var5) {
         var7 = 1;
      } else if (var2 && var3 && !var4 && !var5) {
         var7 = 2;
      } else if (var2 && !var3 && !var4 && !var5) {
         var7 = 3;
      } else if (!var2 && !var3 && !var4 && var5) {
         var7 = 12;
      } else if (!var2 && var3 && !var4 && var5) {
         var7 = 13;
      } else if (var2 && var3 && !var4 && var5) {
         var7 = 14;
      } else if (var2 && !var3 && !var4 && var5) {
         var7 = 15;
      } else if (!var2 && !var3 && var4 && var5) {
         var7 = 24;
      } else if (!var2 && var3 && var4 && var5) {
         var7 = 25;
      } else if (var2 && var3 && var4 && var5) {
         var7 = 26;
      } else if (var2 && !var3 && var4 && var5) {
         var7 = 27;
      } else if (!var2 && !var3 && var4 && !var5) {
         var7 = 36;
      } else if (!var2 && var3 && var4 && !var5) {
         var7 = 37;
      } else if (var2 && var3 && var4 && !var5) {
         var7 = 38;
      } else if (var2 && !var3 && var4 && !var5) {
         var7 = 39;
      }

      if (var7 != 0 && var1.cLV) {
         boolean var8 = var1.bEU();
         boolean var9 = var1.bEV();
         boolean var10 = var1.bEW();
         boolean var11 = var1.bEX();
         if (var6 != null) {
            var8 &= !var1.R(var6);
            var9 &= !var1.S(var6);
            var10 &= !var1.T(var6);
            var11 &= !var1.U(var6);
         }

         switch (var7) {
            case 13:
               if (!var11) {
                  return 4;
               }
               break;
            case 14:
               if (!var10 && !var11) {
                  return 7;
               }

               if (!var11) {
                  return 29;
               }

               if (!var10) {
                  return 31;
               }
               break;
            case 15:
               if (!var10) {
                  return 5;
               }
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
            case 24:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
            case 34:
            case 35:
            case 36:
            default:
               break;
            case 25:
               if (!var9 && !var11) {
                  return 6;
               }

               if (!var9) {
                  return 28;
               }

               if (!var11) {
                  return 30;
               }
               break;
            case 26:
               if (!var8 && var9 && !var10 && !var11) {
                  return 8;
               }

               if (!var8 && !var9 && !var10 && var11) {
                  return 9;
               }

               if (var8 && !var9 && var10 && !var11) {
                  return 10;
               }

               if (var8 && var9 && !var10 && !var11) {
                  return 11;
               }

               if (var8 && !var9 && !var10 && !var11) {
                  return 20;
               }

               if (!var8 && !var9 && var10 && !var11) {
                  return 21;
               }

               if (!var8 && !var9 && var10 && var11) {
                  return 22;
               }

               if (!var8 && var9 && !var10 && var11) {
                  return 23;
               }

               if (var8 && var9 && var10 && !var11) {
                  return 32;
               }

               if (var8 && var9 && !var10 && var11) {
                  return 33;
               }

               if (!var8 && var9 && var10 && !var11) {
                  return 34;
               }

               if (var8 && !var9 && !var10 && var11) {
                  return 35;
               }

               if (var8 && !var9 && var10 && var11) {
                  return 44;
               }

               if (!var8 && var9 && var10 && var11) {
                  return 45;
               }

               if (!var8 && !var10 && !var9 && !var11) {
                  return 46;
               }
               break;
            case 27:
               if (!var8 && !var10) {
                  return 19;
               }

               if (!var10) {
                  return 41;
               }

               if (!var8) {
                  return 43;
               }
               break;
            case 37:
               if (!var9) {
                  return 16;
               }
               break;
            case 38:
               if (!var8 && !var9) {
                  return 18;
               }

               if (!var8) {
                  return 40;
               }

               if (!var9) {
                  return 42;
               }
               break;
            case 39:
               if (!var8) {
                  return 17;
               }
         }

         return var7;
      } else {
         return var7;
      }
   }
}
