package net.badlion.clientcommon.manager.buffer;
import mc.*;

public class d {
   private boolean Cj = false;
   private int asS = 0;
   private int asT = 0;

   public void ao(int var1, int var2) {
      if (this.Cj) {
         if (var1 < this.asS) {
            int var3 = this.asS - var1 + this.asT;
            this.asS = var1;
            this.asT = var3;
         } else if (var1 > this.asS) {
            this.asT = var1 + var2 - this.asS;
         }
      } else {
         this.Cj = true;
         this.asS = var1;
         this.asT = var2;
      }
   }

   public void reset() {
      this.asS = 0;
      this.asT = 0;
      this.Cj = false;
   }

   public int Mz() {
      return this.asS;
   }

   public int MA() {
      return this.asT;
   }

   public boolean isChanged() {
      return this.Cj;
   }
}
