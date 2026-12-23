package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class anZ extends aiP {
   private static final String bCN = "blc/skyblock/rift/mirrorverse.json";
   private static final Logger LOGGER = LogManager.getLogger(anZ.class);
   private static final aCN bCV = new aCN(-16711936);
   private static final aCN bCW = new aCN(-65536);
   private static final aCN bCX = new aCN(-12255488);
   private final Set<Integer> bCY = new HashSet<>();
   private anZ.b[] bCZ = new anZ.b[0];
   private anZ.a[] bDa = new anZ.a[0];
   private anZ.c[] bDb = new anZ.c[0];

   public anZ() {
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/rift/mirrorverse.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            Map var4 = (Map)db.iQ.fromJson(var2, new aoa(this).getType());
            List var5 = (List)var4.get("lavaParkour");
            List var6 = (List)var4.get("lavaMaze");
            List var7 = (List)var4.get("lazarBlocks");
            this.bCZ = new anZ.b[var5.size()];

            for (int var8 = 0; var8 < var5.size(); var8++) {
               int[] var9 = (int[])var5.get(var8);
               this.bCZ[var8] = new anZ.b(var9[0], var9[1], var9[2]);
            }

            this.bDa = new anZ.a[var6.size()];

            for (int var21 = 0; var21 < var6.size(); var21++) {
               int[] var23 = (int[])var6.get(var21);
               this.bDa[var21] = new anZ.a(var23[0], var23[1]);
            }

            this.bDb = new anZ.c[var7.size()];

            for (int var22 = 0; var22 < var7.size(); var22++) {
               int[] var24 = (int[])var7.get(var22);
               this.bDb[var22] = new anZ.c(var24[0], var24[1], var24[2]);
            }
         } catch (Exception var20) {
            LOGGER.error("An error occurred while trying to load the mirrorverse file!", var20);
         }
      } else {
         LOGGER.error("Unable to load the mirrorverse file!");
      }
   }

   @aiG
   private void c(fY var1) {
      if (asw.getCurrentLocation() == asw.MIRROR_VERSE) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (!var2.mirrorVerseSolverEnabled.isFalse()) {
            UP var3 = db.minecraft.UP();
            Yc var4 = db.minecraft.kA();
            if (var3 != null && var4 != null) {
               float var5 = db.minecraft.UR().ake();

               for (anZ.a var9 : this.bDa) {
                  var9.cM(var5);
               }

               for (anZ.c var28 : this.bDb) {
                  var28.cM(var5);
               }

               if (var3.lO() >= -121.0) {
                  this.bCY.clear();
               }

               int var21 = 0;

               for (anZ.b var10 : this.bCZ) {
                  boolean var11 = var10.n(var3);
                  if (var11) {
                     this.bCY.add(var21);
                  }

                  if (var11 || !this.bCY.contains(var21)) {
                     var10.cM(var5);
                  }

                  var21++;
               }

               for (UI var27 : var4.e(-118.0, 51.0, -128.0, -107.0, 60.0, -117.0)) {
                  if (!var27.Xa() && !var27.Wz() && !var27.WL()) {
                     double var30 = var27.Xu() + (var27.lO() - var27.Xu()) * var5;
                     double var31 = var27.Xv() + (var27.lP() - var27.Xv()) * var5 + 0.02;
                     double var13 = var27.Xw() + (var27.lQ() - var27.Xw()) * var5;
                     double var15 = 1.0;
                     double var17 = var27.getHeight();
                     if (var27.Xf()) {
                        var15 = 0.5;
                        var17 /= 2.0;
                     }

                     var13 = -116.5 - (var13 + 116.5);
                     aCN var19;
                     if (var27.Xf()) {
                        var19 = bCX;
                     } else if (var27.Xn()) {
                        var19 = bCW;
                     } else {
                        var19 = bCV;
                     }

                     net.badlion.clientcommon.util.ci.a(var30 - var15 / 2.0, var31, var13 - var15 / 2.0, var15, var17, var15, var19, false, 3.0F, true, var5);
                  }
               }
            }
         }
      }
   }

   private static class a {
      private static final aCN akT = new aCN(1711341312);
      public final int x;
      public final int z;

      public a(int var1, int var2) {
         this.x = var1;
         this.z = var2;
      }

      public void cM(float var1) {
         net.badlion.clientcommon.util.ci.a(this.x + 0.01, 52.0, this.z + 0.01, 0.98, 0.0, 0.98, akT, true, true, var1);
      }
   }

   private static class b {
      private static final aCN akT = new aCN(1711341312);
      public final int x;
      public final int y;
      public final int z;

      public b(int var1, int var2, int var3) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
      }

      public void cM(float var1) {
         net.badlion.clientcommon.util.ci.a(this.x - 1, this.y, this.z - 1, 2.0, 1.0, 2.0, akT, true, true, var1);
      }

      public boolean n(UP var1) {
         return var1.lO() > this.x - 1
            && var1.lP() > this.y
            && var1.lQ() > this.z - 1
            && var1.lO() < this.x + 1
            && var1.lP() < this.y + 2
            && var1.lQ() < this.z + 1;
      }
   }

   private static class c {
      private static final aCN akT = new aCN(-16711936);
      private static final aCN bDd = new aCN(1426128640);
      public final int x;
      public final int y;
      public final int z;

      public c(int var1, int var2, int var3) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
      }

      public void cM(float var1) {
         net.badlion.clientcommon.util.ci.a(this.x, this.y, this.z, 1.0, 1.0, 1.0, akT, false, 3.0F, true, var1);
         net.badlion.clientcommon.util.ci.a(this.x, this.y, this.z, 1.0, 1.0, 1.0, bDd, true, true, var1);
      }
   }
}
