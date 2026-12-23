package net.badlion.a;
import mc.*;

import java.util.concurrent.atomic.AtomicReference;

class SB implements Runnable {
   SB(Sf var1, AtomicReference var2) {
      this.aJr = var1;
      this.aJs = var2;
   }

   @Override
   public void run() {
      db.minecraft.VQ();
      PY var1 = (PY)this.aJs.get();
      Wr var2 = this.aJr.aJo.get();
      if (var1 != null && var2 != null) {
         Qa var3 = var1.Tu();
         int var4 = (Integer)((Qd)this.aJs.get()).TK();
         if (var4 == 0) {
            Integer[] var5 = Sf.Uf();
            var4 = var5[var5.length - 1];
         }

         int var9 = var1.getWidth();
         int var6 = var1.getHeight();
         int var7 = var3.aL(var9, var2.getWidth()) * var4 + (var9 - var6) * var4;
         int var8 = var3.aM(var6, var2.getHeight()) * var4 + var6 / 2 * var4;
         db.minecraft.setCursorPosition(var7, var8);
      }
   }
}
