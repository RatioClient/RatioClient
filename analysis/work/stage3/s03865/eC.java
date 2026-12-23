package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class eC {
   public byte pQ;
   public byte pR;
   public List<eE> pS = new ArrayList<>();

   public eC(String var1, int var2) {
      this.pQ = this.aj(var1);
      this.pR = (byte)var2;
   }

   private byte aj(String var1) {
      switch (var1) {
         case "location":
            return 1;
         case "rotation":
            return 2;
         case "scale":
            return 3;
         default:
            return 0;
      }
   }

   public float v(float var1) {
      int var2 = this.pS.size();
      if (var2 <= 0) {
         return 0.0F;
      } else if (var2 == 1) {
         return this.pS.get(0).value;
      } else {
         eE var3 = this.pS.get(0);
         if (var3.pT > var1) {
            return var3.value;
         } else {
            for (int var4 = 0; var4 < var2; var4++) {
               var3 = this.pS.get(var4);
               if (var3.pT > var1 && var4 != 0) {
                  eE var5 = this.pS.get(var4 - 1);
                  float var6 = (var1 - var5.pT) / (var3.pT - var5.pT);
                  return var5.a(var6, var3);
               }
            }

            return var3.value;
         }
      }
   }

   public eE b(float var1, boolean var2) {
      int var3 = this.pS.size();
      if (var3 == 0) {
         return null;
      } else if (var3 == 1) {
         return this.pS.get(0);
      } else {
         eE var4 = null;

         for (int var5 = 0; var5 < var3; var5++) {
            var4 = this.pS.get(var5);
            if (var4.pT > var1 && var5 != 0) {
               return var2 ? var4 : this.pS.get(var5 - 1);
            }
         }

         return var4;
      }
   }

   public void a(eB var1, float var2) {
      if (this.pQ == 1) {
         if (this.pR == 0) {
            var1.x = this.v(var2);
         } else if (this.pR == 1) {
            var1.y = this.v(var2);
         } else if (this.pR == 2) {
            var1.z = this.v(var2);
         }
      } else if (this.pQ == 2) {
         if (this.pR == 0) {
            var1.pA = this.v(var2);
         } else if (this.pR == 1) {
            var1.pB = this.v(var2);
         } else if (this.pR == 2) {
            var1.pC = this.v(var2);
         }
      } else if (this.pQ == 3) {
         if (this.pR == 0) {
            var1.dK = this.v(var2);
         } else if (this.pR == 1) {
            var1.dL = this.v(var2);
         } else if (this.pR == 2) {
            var1.dM = this.v(var2);
         }
      }
   }

   public void a(eB var1, float var2, float var3) {
      float var4 = this.v(var2);
      if (this.pQ == 1) {
         if (this.pR == 0) {
            var1.x = var4 + (var1.x - var4) * var3;
         } else if (this.pR == 1) {
            var1.y = var4 + (var1.y - var4) * var3;
         } else if (this.pR == 2) {
            var1.z = var4 + (var1.z - var4) * var3;
         }
      } else if (this.pQ == 2) {
         if (this.pR == 0) {
            var1.pA = var4 + (var1.pA - var4) * var3;
         } else if (this.pR == 1) {
            var1.pB = var4 + (var1.pB - var4) * var3;
         } else if (this.pR == 2) {
            var1.pC = var4 + (var1.pC - var4) * var3;
         }
      } else if (this.pQ == 3) {
         if (this.pR == 0) {
            var1.dK = var4 + (var1.dK - var4) * var3;
         } else if (this.pR == 1) {
            var1.dL = var4 + (var1.dL - var4) * var3;
         } else if (this.pR == 2) {
            var1.dM = var4 + (var1.dM - var4) * var3;
         }
      }
   }
}
