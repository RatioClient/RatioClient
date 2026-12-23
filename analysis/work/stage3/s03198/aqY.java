package net.badlion.a;
import mc.*;

import java.util.Locale;

public class aqY extends aiP {
   private static final int bQP = 5;
   private transient int bQQ = 0;
   private transient int[] bDD;

   @aiG
   private void l(fT var1) {
      if (!this.aXK()) {
         this.bDD = null;
      } else {
         UZ var2 = (UZ)db.minecraft.UP().Zb();
         this.bDD = new int[14];
         this.bQQ = 0;

         for (int var3 = 10; var3 < 26; var3++) {
            if (var3 != 17 && var3 != 18) {
               Vg var4 = var2.cJ(var3);
               if (!var4.isEmpty() && var4.getStackSize() <= 14) {
                  this.bDD[var4.getStackSize() - 1] = var3;
                  int var5 = db.getInstance().fr().is1_14AndUp()
                     ? net.badlion.clientcommon.util.ba.getMetaNumber(var4.aaF().toUpperCase(Locale.ROOT))
                     : var4.aaI();
                  if (var5 == 5) {
                     this.bQQ = Math.max(var4.getStackSize(), this.bQQ);
                  }
               }
            }
         }

         for (int var6 = 0; var6 < this.bDD.length; var6++) {
            if (this.bDD[var6] == 0 && this.bQQ == var6) {
               this.bQQ = var6 + 1;
            }
         }
      }
   }

   @aiG
   private void d(fe var1) {
      if (this.bDD != null && this.aXK()) {
         UZ var2 = (UZ)db.minecraft.UP().Zb();
         if (this.bQQ <= this.bDD.length - 1) {
            aqX.a(var2.cK(this.bDD[this.bQQ]), aiP.getSkyblockAddons().terminalSolverIndicatorColor, this.bQQ + 1);
         }

         if (this.bQQ + 1 <= this.bDD.length - 1) {
            aCN var3 = aiP.getSkyblockAddons().terminalSolverIndicatorColor.brk();
            aqX.a(var2.cK(this.bDD[this.bQQ + 1]), var3.dL(var3.getAlpha() / 2.0F), this.bQQ + 2);
         }
      }
   }

   @Override
   public boolean isEnabled() {
      if (super.isEnabled() && this.aXK()) {
         return true;
      } else {
         this.bDD = null;
         return false;
      }
   }

   private boolean aXK() {
      return asA.bbb().filter(var0 -> var0.equals("Click in order!")).isPresent();
   }

   public boolean aUK() {
      return this.aXK();
   }
}
