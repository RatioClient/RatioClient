package net.badlion.a;
import mc.*;

public class ald extends akX {
   public ald(akV var1) {
      super("Score", var1);
   }

   @Override
   public void h(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      if (db.minecraft.UP() != null) {
         Vg var11 = db.minecraft.UP().YF().cJ(8);
         if (!var11.isEmpty() && var11.kC().aau() && var11.aaG()) {
            if (var2.aKX()) {
               Yk var12 = var11.aba();
               if (var12 != null) {
                  this.a(var12, var3 + var1.aKz(), var5 + var1.aKz(), 100.0 - var1.aKz() * 2.0, 100.0 - var1.aKz() * 2.0);
               }
            }
         }
      }
   }

   @Override
   public void c(alj var1, alw var2, double var3, double var5, double var7, double var9) {
   }

   @Override
   public boolean b(alj var1, alw var2) {
      if (db.minecraft.UP() == null) {
         return false;
      } else {
         Vg var3 = db.minecraft.UP().YF().cJ(8);
         if (var3.isEmpty() || !var3.kC().aau() || !var3.aaG()) {
            return false;
         } else {
            return this.bsC.aKp() ? false : var2.aKX();
         }
      }
   }

   private void a(Yk var1, double var2, double var4, double var6, double var8) {
      WJ var10 = var1.getResourceLocation();
      if (var10 != null) {
         db.minecraft.UM().q(var10);
         this.bsC.a(var2, var4, (float)var6, (float)var8, 0.0F, 0.0F, (float)var6, (float)var8, (float)var6, (float)var8);
      }
   }
}
