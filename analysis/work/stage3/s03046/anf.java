package net.badlion.a;
import mc.*;

import java.util.List;

public class anf extends aiP {
   private boolean auz = false;
   private ani bAA;
   private int bAB = -1;

   @aiG
   private void c(fK var1) {
      this.auz = true;
   }

   @aiG
   private void e(fT var1) {
      if (this.auz) {
         this.auz = false;
         this.bAA = null;
         this.bAB = -1;
         if (db.minecraft.UP() != null && db.minecraft.UP().Zb() instanceof UZ) {
            if (asw.isOnSkyblock() && !aiP.getSkyblockAddons().fossilExcavatorSolverEnabled.isFalse()) {
               UZ var2 = (UZ)db.minecraft.UP().Zb();
               String var3 = WY.getTextWithoutFormattingCodes(var2.ZQ());
               if ("Fossil Excavator".equals(var3)) {
                  ang var4 = ang.al(var2.getContents());
                  List var5 = var4.aPw();
                  if (!var5.isEmpty()) {
                     int var6 = 0;

                     for (int var7 = 0; var7 < 9; var7++) {
                        for (int var8 = 0; var8 < 6; var8++) {
                           if (var4.bt(var7, var8) == anl.UNKNOWN) {
                              int var9 = var7 + var8 * 9;
                              int var10 = 0;

                              for (ani var12 : var5) {
                                 if (var12.matches(var7, var8)) {
                                    var10++;
                                 }
                              }

                              if (var10 > var6) {
                                 var6 = var10;
                                 this.bAB = var9;
                              }
                           }
                        }
                     }

                     if (var5.size() == 1 && var4.aPx()) {
                        this.bAA = (ani)var5.get(0);
                     }
                  }
               }
            }
         }
      }
   }

   public void a(int var1, float var2, float var3, Vg var4) {
      if (!aiP.getSkyblockAddons().fossilExcavatorSolverEnabled.isFalse()) {
         int var5 = var1 % 9;
         int var6 = var1 / 9;
         boolean var7 = this.bAB == var1;
         if (this.bAA != null) {
            var7 = this.bAA.matches(var5, var6);
         }

         if (var7 && anl.from(var4) == anl.UNKNOWN) {
            gI.c(var2, var3, 16.0F, 16.0F, 0.0F, 0.0F, 0.0F, 0.0F, new aCN(this.bAA == null ? 1.0F : 0.0F, 1.0F, 0.0F, 1.0F));
         }
      }
   }
}
