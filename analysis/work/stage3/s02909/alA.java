package net.badlion.a;
import mc.*;

public class alA {
   private final alw btG;
   private String bvJ;
   private alE bvK = null;

   public alA(alw var1, String var2, alE var3) {
      this.btG = var1;
      this.bvJ = var2;
      if (var2.equals("???")) {
         var3 = alE.ADJACENT;
      }

      this.a(var3);
   }

   private void a(alE var1) {
      if (this.bvK != var1) {
         if ((this.bvK == null || this.bvK == alE.ADJACENT) && (var1 == alE.OPENED || var1 == alE.COMPLETED || var1 == alE.FAILED) && !this.btG.a(this)) {
            this.bvK = alE.ADJACENT;
         } else {
            this.bvK = var1;
         }
      }
   }

   public String getName() {
      return this.bvJ;
   }

   public void a(String var1, alE var2) {
      this.bvJ = var1;
      if (this.bvJ.equals("???")) {
         var2 = alE.ADJACENT;
      }

      this.a(var2);
   }
}
