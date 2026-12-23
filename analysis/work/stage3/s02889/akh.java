package net.badlion.a;
import mc.*;

public class akh {
   private final Ve qC;
   private final String itemName;
   private final int bqU;
   private long bqV;

   public akh(Ve var1, String var2, int var3) {
      this.qC = var1;
      this.itemName = var2;
      this.bqU = var3 * 1000;
      this.bqV = System.currentTimeMillis();
   }

   public Ve kC() {
      return this.qC;
   }

   public String aaF() {
      return this.itemName;
   }

   public int aIi() {
      return this.bqU;
   }

   public void aIj() {
      this.bqV = System.currentTimeMillis();
   }

   public long aIk() {
      return this.bqV;
   }

   public double aIl() {
      double var1 = (double)(System.currentTimeMillis() - this.bqV) / this.bqU;
      return var1 > 1.0 ? 1.0 : var1;
   }
}
