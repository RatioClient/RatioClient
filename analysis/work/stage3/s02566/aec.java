package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;

public class aec {
   private final ByteBuffer aYf;
   private final int scale;
   private final aed[] aYg;
   private UA aYh;
   private boolean aaf;

   public aec(ByteBuffer var1, int var2) {
      this.scale = var2;
      this.aYf = var1;
      this.aYg = new aed[1847296 / var2 / var2];
   }

   public int a(int var1, int var2, int var3, int var4, UA var5) {
      this.aYh = var5;
      this.aaf = var5 == UA.DOWN || var5 == UA.EAST || var5 == UA.SOUTH;
      Arrays.fill(this.aYg, null);
      ArrayList var6 = new ArrayList();

      for (int var7 = 0; var7 < var1; var7++) {
         int var8 = var7 + var2;
         aed var9 = this.et(var8);
         this.a(var9, var3, var4);
         var6.add(var9);
      }

      for (aed var12 : var6) {
         if (!var12.removed) {
            this.a(var12);
         }
      }

      var6.removeIf(var0 -> var0.removed);
      ((Buffer)this.aYf).position(var2 * 10 * 4);

      for (aed var13 : var6) {
         this.b(var13);
      }

      return var6.size();
   }

   private void a(aed var1) {
      var1.aYq = true;

      while (var1.d(var1.aYn)) {
         var1 = var1.aYn;
      }

      ArrayList var2 = new ArrayList();
      ArrayList var3 = new ArrayList();
      var2.add(var1.aYo);
      var3.add(var1.aYp);

      while (var1.d(var1.aYm)) {
         aed var4 = var1.aYm;
         var4.removed = true;
         var1.aYj = var4.aYj;
         var1.aYi = var4.aYi;
         var1.aYm = var4.aYm;
         if (var4.aYo != null) {
            var4.aYo.aYp = var1;
         }

         if (var4.aYp != null) {
            var4.aYp.aYo = var1;
         }

         var2.add(var4.aYo);
         var3.add(var4.aYp);
      }

      label81:
      while (true) {
         for (aed var5 : var2) {
            boolean var6 = var1.e(var5);
            if (!var6) {
               break label81;
            }
         }

         ArrayList var8 = new ArrayList();

         for (aed var14 : var2) {
            var1.aYj = var14.aYj;
            var14.removed = true;
            if (var14.aYo != null) {
               var8.add(var14.aYo);
            }
         }

         var1.aYk = ((aed)var2.get(0)).aYk;
         if (var2.size() != var8.size()) {
            break;
         }

         var2 = var8;
      }

      while (true) {
         for (aed var12 : var3) {
            boolean var15 = var1.e(var12);
            if (!var15) {
               return;
            }
         }

         ArrayList var10 = new ArrayList();

         for (aed var16 : var3) {
            var1.aYi = var16.aYi;
            var16.removed = true;
            if (var16.aYp != null) {
               var10.add(var16.aYp);
            }
         }

         var1.aYl = ((aed)var3.get(0)).aYl;
         if (var3.size() != var10.size()) {
            return;
         }

         var3 = var10;
      }
   }

   private void a(aed var1, int var2, int var3) {
      int var4 = this.scale;
      int var5 = var1.aYk.x - var2;
      short var6 = var1.aYk.y;
      int var7 = var1.aYk.aYs - var3;
      if (this.aaf) {
         int var8 = var5;
         var5 = var7;
         var7 = var8;
      }

      this.aYg[this.u(var5, var6, var7)] = var1;
      if (var7 >= var4 + 1) {
         aed var9 = this.aYg[this.u(var5, var6, var7 - var4)];
         if (var9 != null) {
            var1.aYo = var9;
            var9.aYp = var1;
         }
      }

      if (var7 <= 64 - var4 - 1) {
         aed var10 = this.aYg[this.u(var5, var6, var7 + var4)];
         if (var10 != null) {
            var1.aYp = var10;
            var10.aYo = var1;
         }
      }

      if (var5 >= var4 + 1) {
         aed var11 = this.aYg[this.u(var5 - var4, var6, var7)];
         if (var11 != null) {
            var1.aYn = var11;
            var11.aYm = var1;
         }
      }

      if (var5 < 64 - var4 - 1) {
         aed var12 = this.aYg[this.u(var5 + var4, var6, var7)];
         if (var12 != null) {
            var1.aYm = var12;
            var12.aYn = var1;
         }
      }
   }

   private aed et(int var1) {
      int var2 = var1 * 10 * 4;
      aee var3 = this.eu(var2);
      aee var4 = this.eu(var2 + 10);
      aee var5 = this.eu(var2 + 20);
      aee var6 = this.eu(var2 + 30);
      return new aed(var3, var4, var5, var6);
   }

   private void b(aed var1) {
      this.a(var1.aYi);
      this.a(var1.aYj);
      this.a(var1.aYk);
      this.a(var1.aYl);
   }

   private aee eu(int var1) {
      byte var2 = this.aYf.get(var1);
      byte var3 = this.aYf.get(var1 + 1);
      byte var4 = this.aYf.get(var1 + 2);
      short var5 = this.aYf.getShort(var1 + 3);
      short var6 = this.aYf.getShort(var1 + 5);
      short var7 = this.aYf.getShort(var1 + 7);
      byte var8 = this.aYf.get(var1 + 9);
      return new aee(var2, var3, var4, var5, var6, var7, var8);
   }

   private void a(aee var1) {
      this.aYf.put(var1.aYr);
      this.aYf.put(var1.g);
      this.aYf.put(var1.b);
      this.aYf.putShort(var1.x);
      this.aYf.putShort(var1.y);
      this.aYf.putShort(var1.aYs);
      this.aYf.put(var1.aYt);
   }

   private int u(int var1, int var2, int var3) {
      int var4 = var1 / this.scale;
      int var5 = var2 / this.scale;
      int var6 = var3 / this.scale;
      return (var5 - -68) * 16 * 16 * 4 * 4 / this.scale / this.scale + var4 * 16 * 4 / this.scale + var6;
   }
}
