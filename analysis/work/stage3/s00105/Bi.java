package net.badlion.a;
import mc.*;

public class Bi extends Bg {
   public Bi(AZ var1) {
      super(var1);
   }

   @Override
   public void renderBackground() {
      byte var1 = 4;
      aCN var2 = new aCN();
      aCN var3 = new aCN(-8355712);
      gI.a(this.x, this.y, this.width, this.height, var1, var1, var1, var1, var2, var3, var3, var2, false, false, null, null, -1.0F, -1.0F, -1.0F, -1.0F);
   }

   @Override
   public void Cz() {
      this.ZA.setAlpha(1.0F - (float)this.progress);
   }
}
