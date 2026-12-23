package net.badlion.a;
import mc.*;

import org.joml.Vector3i;
import org.joml.Vector3ic;

public class aoe extends aiP {
   private static final aoe.a[] bDp = new aoe.a[]{
      new aoe.a(5, -62, 71, -83),
      new aoe.a(1, -44, 71, -62),
      new aoe.a(11, -66, 72, -119),
      new aoe.a(3, -33, 70, -134),
      new aoe.a(6, -110, 73, -107),
      new aoe.a(10, -89, 73, -115),
      new aoe.a(4, -39, 71, -95),
      new aoe.a(14, -69, 65, -63)
   };
   public static final String bDq = "Hacked Terminal Color Picker";
   public static final String bDr = "RETRO_ENCABULATING_VISOR";

   public void cZ(float var1) {
      ais var2 = aiP.getSkyblockAddons();
      if (asw.isInTheRift() && !var2.riftTerminalHelper.isFalse()) {
         UP var3 = db.minecraft.UP();
         if (var3 != null) {
            String var4 = asA.ad(var3.cI(4));
            if ("RETRO_ENCABULATING_VISOR".equals(var4)) {
               for (aoe.a var8 : bDp) {
                  var8.cM(var1);
               }
            }
         }
      }
   }

   public void a(int var1, float var2, float var3, Vg var4) {
      ais var5 = aiP.getSkyblockAddons();
      if (asw.isInTheRift() && !var5.riftTerminalHelper.isFalse()) {
         if (var4 != null && !var4.isEmpty() && var4.kC() != null) {
            if (db.minecraft.UP() != null && db.minecraft.UP().Zb() != null && db.minecraft.UP().Zb() instanceof UZ) {
               UZ var6 = (UZ)db.minecraft.UP().Zb();
               String var7 = WY.getTextWithoutFormattingCodes(var6.ZQ());
               if ("Hacked Terminal Color Picker".equals(var7)) {
                  if (var4.aaZ()) {
                     if (var4.aaI() == this.aQX()) {
                        gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, new aCN(0.0F, 1.0F, 0.0F, 1.0F));
                     }
                  }
               } else if (var1 >= 9 && (var7.equals("Hacking") || var7.startsWith("Hacking ")) && var1 <= 53 && var4.kC().aad()) {
                  int var8 = var1 / 9 - 1;
                  Vg var9 = var6.cJ(2 + var8);
                  if (!var9.isEmpty() && var9.kC() != null && var9.kC().aad()) {
                     int var10 = var9.getStackSize();
                     if (var10 == var4.getStackSize()) {
                        int var11 = var1 % 9 - 2;
                        if (var11 == var8) {
                           gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, new aCN(0.0F, 1.0F, 0.0F, 1.0F));
                        } else {
                           gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, new aCN(1.0F, 0.0F, 0.0F, 1.0F));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private int aQX() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return -1;
      } else {
         int var2 = -1;
         double var3 = Double.POSITIVE_INFINITY;

         for (aoe.a var8 : bDp) {
            double var9 = var8.J(var1);
            if (var9 < var3) {
               var3 = var9;
               var2 = var8.getColor();
            }
         }

         return var2;
      }
   }

   private static class a {
      private final int color;
      private final Vector3ic bDs;

      public a(int var1, int var2, int var3, int var4) {
         this.color = var1;
         this.bDs = new Vector3i(var2, var3, var4);
      }

      public double J(UI var1) {
         return this.bDs.distanceSquared((int)var1.lO(), (int)var1.lP(), (int)var1.lQ());
      }

      public int getColor() {
         return this.color;
      }

      public void cM(float var1) {
         net.badlion.clientcommon.util.ci.a(
            this.bDs.x() + 0.5, this.bDs.y() + 1, this.bDs.z() + 0.5, WY.LIGHT_PURPLE + "TERMINAL!", false, true, false, true, var1
         );
      }
   }
}
