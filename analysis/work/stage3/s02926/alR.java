package net.badlion.a;
import mc.*;

public class alR extends alQ {
   private final String bwB;
   private final String bwC;

   public alR(String var1, String var2) {
      this.bwB = var1;
      this.bwC = var2;
   }

   @Override
   public void g(alH var1) {
      var1.hG(this.bwC);
   }

   @Override
   public void h(alH var1) {
      var1.hG(this.bwB);
   }
}
