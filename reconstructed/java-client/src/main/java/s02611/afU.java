package net.badlion.a;
import mc.*;


import java.util.HashMap;
import java.util.Map;
import org.apache.commons.codec.digest.DigestUtils;

class afU implements Runnable {
   final afR bcC;
   final byte[] bcD;
   final int bcE;
   afU(afR var1, byte[] var2, int var3) {
      this.bcC = var1;
      this.bcD = var2;
      this.bcE = var3;
   }

   @Override
   public void run() {
      String var1 = DigestUtils.shaHex(this.bcD);
      Map<Integer, String> var2 = this.bcC.bcq;
      if (var2 == null) {
         var2 = new HashMap<>();
      }

      if (!var2.containsValue(var1)) {
         this.bcC.bcp.aAD().c(var1, this.bcD);
      }

      var2.put(this.bcE, var1);
      this.bcC.bcp.aAD().k((Map<Integer, String>)var2);
   }
}
