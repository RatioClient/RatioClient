package net.badlion.a;
import mc.*;

public class Fi extends zu<Fi> implements zd {
   private static final String afN = "https://client.badlion.net/";
   private Long afO;
   private float afP = 3000.0F;
   private float afQ;
   private float afR;
   private float alpha = 1.0F;

   public Fi(boolean var1) {
      this.c(Kc.RENDER);
      if (var1) {
         this.a(new Kc[]{Kc.CURSOR_TYPE, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER});
      }
   }

   @Override
   public void a(IR var1) {
      long var2 = System.nanoTime();
      if (this.afO == null) {
         this.afO = var2;
      }

      db.iW.aeq();
      db.iW.adW();
      db.iW.adZ();
      long var4 = var2 - this.afO;
      float var6 = (float)var4 / 1.0E9F;
      float var7 = var6 * this.afP;
      if (Math.abs(this.afQ - this.afR) < var7) {
         this.afQ = this.afR;
      } else if (this.afR > this.afQ) {
         this.afQ += var7;
      } else {
         this.afQ -= var7;
      }

      aCN var8 = new aCN().dL(this.alpha);
      gI.a(this.x - this.afQ, this.y - this.afQ, this.width + this.afQ * 2.0F, this.height + this.afQ * 2.0F, var8, gP.uB);
      gI.a(this.x, this.y, this.width, this.height, var8, gP.uC);
      this.afO = var2;
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : super.B(var1, var2);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2) && var3 == 0) {
         db.minecraft.dI("https://client.badlion.net/");
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (this.H(var1, var2) && !var3) {
         this.aF(10.0F);
         return true;
      } else {
         this.aF(0.0F);
         return super.d(var1, var2, var3);
      }
   }

   public void setAlpha(float var1) {
      this.alpha = var1;
   }

   public float getAlpha() {
      return this.alpha;
   }

   public Fi aE(float var1) {
      this.afP = var1;
      return this;
   }

   public void aF(float var1) {
      this.afR = var1;
   }

   public boolean isDone() {
      return this.afQ == this.afR;
   }

   @Override
   public void setOpacity(float var1) {
      this.setAlpha(var1);
   }

   @Override
   public void As() {
      this.setAlpha(1.0F);
   }
}
