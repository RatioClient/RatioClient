package net.badlion.a;
import mc.*;

public class ahY extends ahU {
   public ahY(ahX var1) {
      super(var1);
   }

   @Override
   protected void aBB() {
      UI var1 = db.minecraft.Vj();
      this.bfX.n(var1.lO(), var1.lP(), var1.lQ());
      this.bfX.d(var1.WH(), var1.WG());
   }

   @Override
   protected void endUpdate() {
   }

   @Override
   protected void P(float var1, float var2) {
   }

   @Override
   protected void Q(float var1, float var2) {
   }

   @Override
   protected void R(float var1, float var2) {
   }

   @Override
   protected void S(float var1, float var2) {
   }

   @Override
   protected void T(float var1, float var2) {
   }

   @Override
   protected void U(float var1, float var2) {
      db.getInstance().fC().wr().aBN();
   }

   @Override
   public void tick() {
      UI var1 = db.minecraft.Vj();
      if (var1 != null) {
         this.bfX.d(var1.WH(), var1.WG());
         this.bfX.dL();
      }
   }
}
