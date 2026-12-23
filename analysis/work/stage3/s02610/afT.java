package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

class afT implements Runnable {
   afT(afR var1, String var2, byte[] var3, int var4) {
      this.bcC = var1;
      this.val$hash = var2;
      this.bcD = var3;
      this.bcE = var4;
   }

   @Override
   public void run() {
      Object var1 = this.bcC.bcq;
      if (var1 == null) {
         var1 = new HashMap();
      }

      if (!var1.containsValue(this.val$hash)) {
         this.bcC.bcp.aAD().c(this.val$hash, this.bcD);
      }

      var1.put(this.bcE, this.val$hash);
      this.bcC.bcp.aAD().k((Map<Integer, String>)var1);
   }
}
