package net.badlion.a;
import mc.*;

public class Fk extends zu<Fk> {
   private static final aCN afU = new aCN(-14826497);
   private static final aCN afV = new aCN(-1);
   private static final aCN afW = new aCN(-741078);

   public Fk() {
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      float var2 = this.width * 0.2F;
      float var3 = this.width * 0.1F;
      float var4 = this.width * 0.7F;
      gI.a(this.x, this.y, var2, this.height, afU);
      gI.a(this.x + var2, this.y, var3, this.height, afV);
      gI.a(this.x + var2 + var3, this.y, var4, this.height, afW);
   }
}
