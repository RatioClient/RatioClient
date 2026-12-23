package net.badlion.a;
import mc.*;

public class alP extends alQ {
   private final net.badlion.a.ama bwA;

   public alP(net.badlion.a.ama var1) {
      this.bwA = var1;
   }

   @Override
   public void g(alH var1) {
      var1.getComponents().remove(this.bwA);
   }

   @Override
   public void h(alH var1) {
      var1.getComponents().add(this.bwA);
   }
}
