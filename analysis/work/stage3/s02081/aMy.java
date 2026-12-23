package net.badlion.a;
import mc.*;

abstract class aMy {
   private final String[] cQI;
   private boolean cQm;

   aMy(String var1) {
      this.cQI = var1.split("\\.");
   }

   void invert() {
      this.cQm ^= true;
   }

   protected abstract boolean a(VN var1, String var2);

   protected abstract boolean b(VO var1, int var2);

   boolean y(VN var1) {
      Object var2 = this.Z(var1);
      String var3 = this.cQI[this.cQI.length - 1];
      Boolean var4 = null;

      try {
         if (var2 instanceof VO) {
            VO var5 = (VO)var2;
            if ("*".equals(var3)) {
               for (int var6 = 0; var6 < var5.adA(); var6++) {
                  if (this.b(var5, var6)) {
                     var4 = true;
                     break;
                  }
               }
            } else {
               var4 = this.b(var5, Integer.parseInt(var3));
            }
         } else {
            var4 = this.a((VN)var2, var3);
         }
      } catch (Exception var7) {
         return false;
      }

      return var4 == null ? false : var4 ^ this.cQm;
   }

   private Object Z(Object var1) {
      Object var2 = var1;

      for (int var3 = 0; var3 < this.cQI.length - 1; var3++) {
         if (var2 == null) {
            return null;
         }

         String var4 = this.cQI[var3];
         if (var2 instanceof VN) {
            VN var5 = (VN)var2;
            if (var5.m(var4, 10)) {
               var2 = var5.en(var4);
            } else {
               if (!var5.m(var4, 9)) {
                  return null;
               }

               var2 = var5.em(var4);
            }
         } else {
            if (!(var2 instanceof VO)) {
               return null;
            }

            VO var8 = (VO)var2;

            try {
               var2 = var8.da(Integer.parseInt(var4));
            } catch (Exception var7) {
               return null;
            }
         }
      }

      return var2;
   }
}
