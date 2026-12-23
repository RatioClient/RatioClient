package net.badlion.a;
import mc.*;

public class Bf extends Aq<Bf> {
   private final net.badlion.clientcommon.util.cx<WY> Ln;
   private final WY ZD;
   private final aCN modColor;

   public Bf(WY var1, net.badlion.clientcommon.util.cx<WY> var2) {
      this.ZD = var1;
      this.Ln = var2;
      this.modColor = new aCN(this.ZD.getColor()).dL(1.0F);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gM var2 = this.nv();
      Ji var3 = var2.oe();
      if (this.modColor != null) {
         gI.b(this.x, this.y, this.width, this.height, var3.IB(), this.modColor);
      } else {
         gI.c(this.x, this.y, this.width, this.height, var3.IB(), 1.0F, var2.getColor());
      }
   }

   @Override
   public void onClick() {
      if (this.ZD != null) {
         this.Ln.update(this.ZD);
      }
   }
}
