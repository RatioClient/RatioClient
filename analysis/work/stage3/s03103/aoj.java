package net.badlion.a;
import mc.*;

import java.io.DataInputStream;
import java.io.EOFException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aoj {
   private static final Logger LOGGER = LogManager.getLogger(aoj.class);
   private static final int[] bDI = new int[]{3, 2, 4, 1, 5, 0, 6};
   private static final Map<Long, Integer> bDJ = aRg();
   private static final int bDK = 7;
   private final int[][] bDL = ge(86);
   private int bDM;
   private final aok[] bDN = gf(43);
   private int bDO;
   private final aol bDP = new aol(10000000);

   public int b(aok var1) {
      for (int var2 = 0; var2 < 7; var2++) {
         if (var1.gi(var2)) {
            return var2;
         }
      }

      aok var4 = new aok();
      var4.e(var1);
      var4.aRh();

      for (int var3 = 0; var3 < 7; var3++) {
         if (var4.gi(var3)) {
            return var3;
         }
      }

      return this.c(var1);
   }

   private int c(aok var1) {
      int var2 = 0;
      int var3 = Integer.MIN_VALUE;
      aok var4 = new aok();

      for (int var5 = 0; var5 < 7; var5++) {
         if (var1.gg(var5)) {
            var4.e(var1);
            var4.gh(var5);
            int var6 = -this.d(var4);
            if (var6 > var3) {
               var3 = var6;
               var2 = var5;
            }
         }
      }

      return var2;
   }

   public int d(aok var1) {
      return this.a(var1, Integer.MAX_VALUE);
   }

   public int a(aok var1, int var2) {
      if (var1.aRl()) {
         return (43 - var1.aRj()) / 2;
      } else {
         int var3 = -(42 - var1.aRj()) / 2;
         int var4 = (43 - var1.aRj()) / 2;

         while (var3 < var4) {
            int var5 = var3 + (var4 - var3) / 2;
            if (var5 <= 0 && var3 / 2 < var5) {
               var5 = var3 / 2;
            } else if (var5 >= 0 && var4 / 2 > var5) {
               var5 = var4 / 2;
            }

            int var6 = this.a(var1, var5, var5 + 1, var2);
            if (var6 <= var5) {
               var4 = var6;
            } else {
               var3 = var6;
            }
         }

         return var3;
      }
   }

   private int a(aok var1, int var2, int var3, int var4) {
      if (var4 != 0 && !var1.aRk()) {
         long var5 = var1.aRn();
         if (var5 == 0L) {
            return -(42 - var1.aRj()) / 2;
         } else {
            if (var1.aRj() == 7) {
               Integer var7 = bDJ.get(var1.aRi());
               if (var7 != null) {
                  return var7;
               }
            }

            int var19 = (41 - var1.aRj()) / 2;
            int var8 = this.bDP.get(var1.aRi());
            if (var8 != Integer.MIN_VALUE) {
               var19 = var8 - 19;
            }

            if (var3 > var19) {
               var3 = var19;
               if (var2 >= var19) {
                  return var19;
               }
            }

            int var9 = 0;
            int[] var10 = this.bDL[this.bDM++];
            int[] var11 = this.bDL[this.bDM++];

            for (int var12 = bDI.length - 1; var12 >= 0; var12--) {
               long var13 = var5 & aok.gl(bDI[var12]);
               if (var13 != 0L) {
                  int var15 = bDI[var12];
                  var10[var9] = 0;
                  var11[var9] = 0;
                  var9++;
                  int var16 = var1.S(var13);

                  for (int var17 = 0; var17 < var9; var17++) {
                     if (var16 >= var11[var17]) {
                        int var18 = var11[var17];
                        var11[var17] = var16;
                        var16 = var18;
                        var18 = var10[var17];
                        var10[var17] = var15;
                        var15 = var18;
                     }
                  }
               }
            }

            aok var20 = this.bDN[this.bDO++];

            for (int var21 = 0; var21 < var9; var21++) {
               int var14 = var10[var21];
               var20.e(var1);
               var20.gh(var14);
               int var22 = -this.a(var20, -var3, -var2, var4 - 1);
               if (var22 >= var3) {
                  this.bDM -= 2;
                  this.bDO--;
                  return var22;
               }

               if (var22 > var2) {
                  var2 = var22;
               }
            }

            this.bDM -= 2;
            this.bDO--;
            this.bDP.d(var1.aRi(), var2 + 19);
            return var2;
         }
      } else {
         return 0;
      }
   }

   private static int[][] ge(int var0) {
      int[][] var1 = new int[var0][];

      for (int var2 = 0; var2 < var0; var2++) {
         var1[var2] = new int[bDI.length];
      }

      return var1;
   }

   private static aok[] gf(int var0) {
      aok[] var1 = new aok[var0];

      for (int var2 = 0; var2 < var0; var2++) {
         var1[var2] = new aok();
      }

      return var1;
   }

   private static Map<Long, Integer> aRg() {
      try (InputStream var0 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/fourinarowEval7.dat")) {
         if (var0 != null) {
            DataInputStream var2 = new DataInputStream(var0);
            HashMap var3 = new HashMap();

            try {
               while (true) {
                  long var21 = var2.readLong();
                  int var6 = var2.readInt();
                  var3.put(var21, var6);
               }
            } catch (EOFException var17) {
               return var3;
            }
         }

         LOGGER.error("Failed to load precomputed four in a row solver data");
      } catch (Exception var20) {
         LOGGER.error("Failed to load precomputed four in a row solver data: " + var20.getMessage(), var20);
      }

      return new HashMap<>();
   }
}
