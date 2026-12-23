package net.badlion.clientcommon.util;
import mc.*;

public class aS {
   private final String hash;
   private final int index;

   public aS(String var1, int var2) {
      this.hash = var1;
      this.index = var2;
   }

   public String getHash() {
      if (this.hash == null) {
         throw new NullPointerException("Hash cannot be null");
      } else {
         return this.hash;
      }
   }

   public int getIndex() {
      return this.index;
   }
}
