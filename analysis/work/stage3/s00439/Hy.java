package net.badlion.a;
import mc.*;

public class Hy<T extends Hy<?>> extends zu<T> {
   private static final aCN ajq = new aCN(-16725194);
   private static final aCN ajr = new aCN(-1);
   private float afS;
   private boolean Nd;

   public Hy() {
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      if (this.Nd) {
         gI.b(this.x, this.y, this.width, this.height, 3.0F, ajr);
         gI.b(this.x, this.y, this.width * this.afS, this.height, 3.0F, ajq);
      }

      super.a(var1);
   }

   public Hy<T> cv(boolean var1) {
      this.Nd = var1;
      return this;
   }

   public Hy<T> aK(float var1) {
      this.afS = var1;
      return this;
   }
}
