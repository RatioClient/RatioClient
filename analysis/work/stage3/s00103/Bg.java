package net.badlion.a;
import mc.*;

public abstract class Bg extends zu<Bg> {
   protected final AZ ZA;
   private boolean eP;
   protected double progress;

   public Bg(AZ var1) {
      this.ZA = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_ACTION});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.renderBackground();
      int var2 = this.Bn();
      if (this.eP) {
         this.eP = db.minecraft.cG(0);
      }

      double var3 = this.progress;
      float var5;
      if (this.eP) {
         var5 = XG.v(var2, this.y, this.y + this.height);
         this.progress = XG.v((var5 - this.y) / this.height, 0.0F, 1.0F);
      } else {
         var5 = (float)this.progress * this.height + this.y;
      }

      if (var3 != this.progress) {
         this.Cz();
      }

      byte var6 = 5;
      byte var7 = 2;
      gI.b(this.x - var7, var5 - var6 + 4.0F, this.width + var7 * 2, var6 * 2, new aCN(-16777216), 4.0F);
      gI.b(this.x - var7, var5 - var6, this.width + var7 * 2, var6 * 2, 2.0F, new aCN(-1));
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 == Kd.a.PRESS && this.H(var1, var2)) {
         this.eP = true;
         return true;
      } else {
         return false;
      }
   }

   public double Cy() {
      return this.progress;
   }

   public void h(double var1) {
      this.progress = var1;
   }

   public abstract void renderBackground();

   public abstract void Cz();
}
