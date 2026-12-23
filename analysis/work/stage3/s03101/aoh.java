package net.badlion.a;
import mc.*;

import org.joml.Vector3i;

public class aoh extends aiP {
   private static final Vector3i[] bDz = new Vector3i[]{
      new Vector3i(-110, 69, 34), new Vector3i(-109, 69, 35), new Vector3i(-109, 69, 36), new Vector3i(-109, 69, 37), new Vector3i(-110, 69, 38)
   };
   private static final int bDA = 1;
   private static final int bDB = 8;
   private static final int bDC = 7;
   private int[] bDD = null;

   @aiG
   private void c(fY var1) {
      if (this.bDD != null) {
         int var2 = 0;

         for (Vector3i var6 : bDz) {
            net.badlion.clientcommon.util.ci.a(var6.x + 0.5, var6.y + 1, var6.z + 0.5, "" + this.bDD[var2], false, true, true, false, var1.lY());
            var2++;
         }
      }
   }

   @aiG
   private void e(fT var1) {
      ais var2 = aiP.getSkyblockAddons();
      if (asw.isInTheRift() && !var2.riftRuneTreeSolver.isFalse()) {
         int[] var3 = this.aRd();
         if (var3 != null) {
            this.bDD = this.o(var3);
         }
      } else {
         this.bDD = null;
      }
   }

   private int[] o(int[] var1) {
      for (int var2 = 0; var2 < 8; var2++) {
         int[] var3 = (int[])var1.clone();
         int[] var4 = new int[5];
         var4[0] = var2;
         this.d(var3, 0, var2);

         for (int var5 = 1; var5 < 5; var5++) {
            var4[var5] = 7 * var3[var5 - 1] % 8;
            this.d(var3, var5, var4[var5]);
         }

         boolean var10 = true;

         for (int var9 : var3) {
            if (var9 != 0) {
               var10 = false;
            }
         }

         if (var10) {
            return var4;
         }
      }

      return null;
   }

   private void d(int[] var1, int var2, int var3) {
      if (var2 > 0) {
         var1[var2 - 1] = (var1[var2 - 1] + var3) % 8;
      }

      var1[var2] = (var1[var2] + var3) % 8;
      if (var2 < 4) {
         var1[var2 + 1] = (var1[var2 + 1] + var3) % 8;
      }
   }

   private int[] aRd() {
      Yc var1 = db.minecraft.kA();
      if (var1 == null) {
         return null;
      } else {
         int[] var2 = new int[5];
         int var3 = 0;

         for (Vector3i var7 : bDz) {
            Xk var8 = db.minecraft.Vr().T(var7.x, var7.y, var7.z);
            UT var9 = var1.l(var8);
            if (var9 == null) {
               return null;
            }

            Integer var10 = var9.ZD();
            if (var10 == null) {
               return null;
            }

            int var11 = (var10 / 2 + 14) % 8;
            var2[var3] = var11;
            var3++;
         }

         return var2;
      }
   }
}
