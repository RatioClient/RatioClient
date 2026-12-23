package net.badlion.a;
import mc.*;

public class Fj<T extends Fj<?>> extends zu<T> {
   private float afS = 0.0F;
   private final aND afT = new aND(this.afS, 5.0F);

   public Fj() {
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      this.afT.update();
      gM var2 = this.nv();
      Ji var3 = var2.oe();
      gI.b(this.x, this.y, this.width, this.height, var3.IA() ? var3.IB() : 0.0F, var2.getColor());
      gI.b(this.x, this.y, this.width * this.afT.bHo(), this.height, var3.IA() ? var3.IB() : 0.0F, var2.oh());
      this.a(var2.op(), var3);
   }

   public Fj<?> aG(float var1) {
      this.afS = var1;
      this.afT.g(this.afS);
      return this;
   }

   public boolean isFinished() {
      return Math.abs(this.afT.bHo() - 1.0F) < 1.0E-6;
   }
}
