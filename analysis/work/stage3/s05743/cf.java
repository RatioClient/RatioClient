package net.badlion.clientcommon.util;
import mc.*;

import java.util.concurrent.TimeUnit;

public class cf {
   private long cJg = -1L;
   private long cJh;

   public cf(long var1, TimeUnit var3) {
      this.b(var1, var3);
   }

   public void b(long var1, TimeUnit var3) {
      this.cJh = var3.toMillis(var1);
   }

   public boolean aGZ() {
      if (this.bDa()) {
         this.bDb();
         return true;
      } else {
         return false;
      }
   }

   public boolean bDa() {
      long var1 = System.currentTimeMillis();
      return var1 - this.cJg >= this.cJh;
   }

   public void bDb() {
      this.cJg = System.currentTimeMillis();
   }

   public void reset() {
      this.cJg = -1L;
   }
}
