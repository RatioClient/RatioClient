package net.badlion.a;
import mc.*;

public class aFR {
   private double czl = -1.0;
   private double czm = 0.0;

   public float bwO() {
      float var1 = 1.0F;
      long var2 = System.currentTimeMillis();
      if (xt.Sb) {
         this.czm = 600.0;
      } else if (!db.minecraft.Vs()) {
         this.czm = (var2 - this.czl + this.czm) % 10000.0;
      }

      this.czl = var2;
      var1 = (float)(var1 + this.czm / 2000.0);
      return net.badlion.a.aip.cW(var1);
   }
}
