package net.badlion.a;
import mc.*;

public class Ip extends Ab<Ip> {
   private static final aCN akT = new aCN(805288192);
   private final float afS;

   public Ip(float var1) {
      this.afS = var1;
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      float var2 = this.height * this.afS;
      gI.a(this.x, this.y + this.height - var2, this.width, var2, akT);
   }
}
