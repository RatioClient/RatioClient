package net.badlion.clientcommon.util;
import mc.*;

public class w extends Thread {
   private int crV = 1;
   private co<Boolean> cDq;

   public w(co<Boolean> var1) {
      this.cDq = var1;
   }

   @Override
   public void run() {
      while (true) {
         boolean var1 = this.cDq.get();
         if (var1) {
            return;
         }

         int var2 = this.ie(this.crV);

         try {
            Thread.sleep(var2 * 1000);
         } catch (InterruptedException var4) {
            var4.printStackTrace();
         }

         if (var2 < 210) {
            this.crV++;
         }
      }
   }

   private int ie(int var1) {
      if (var1 <= 1) {
         return var1;
      } else {
         byte var2 = 1;
         byte var3 = 1;

         for (int var4 = 2; var4 < var1; var4++) {
            byte var5 = var2;
            var2 += var3;
            var3 = var5;
         }

         return var2;
      }
   }
}
