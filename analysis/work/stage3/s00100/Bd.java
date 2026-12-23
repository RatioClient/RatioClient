package net.badlion.a;
import mc.*;

public class Bd extends Aq<Bd> {
   private final net.badlion.clientcommon.util.cx<aCN> Ln;
   private final aCN modColor;

   public Bd(aCN var1, net.badlion.clientcommon.util.cx<aCN> var2) {
      this.modColor = var1;
      this.Ln = var2;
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
      if (this.modColor != null) {
         this.Ln.update(this.modColor);
      }
   }
}
