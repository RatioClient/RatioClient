package net.badlion.a;
import mc.*;

public class CX extends zu<CX> {
   public CX() {
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      aCN var2 = this.nv().getColor();
      if (var2 == null || gM.DEFAULT_COLOR.equals(var2)) {
         var2 = var1.HL();
      }

      Ji var3 = this.nv().oe();
      if (var3 == null || gM.tQ.equals(var3)) {
         var3 = new Ji(2.0F);
      }

      if (var3.IA()) {
         gI.c(
            this.x,
            this.y,
            this.width,
            this.height,
            var3.IC() ? var3.IG() : 0.0F,
            var3.IE() ? var3.II() : 0.0F,
            var3.ID() ? var3.IH() : 0.0F,
            var3.IF() ? var3.IJ() : 0.0F,
            var2
         );
      } else {
         gI.a(this.x, this.y, this.width, this.height, var2);
      }

      this.a(this.nv().op(), var3);
      super.a(var1);
   }
}
