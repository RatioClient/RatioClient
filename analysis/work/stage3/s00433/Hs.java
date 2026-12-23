package net.badlion.a;
import mc.*;

public class Hs extends zu<Hs> {
   private final zu<?> ajm;
   private final zu<?> AG;
   private final float aif = 20.0F;
   private boolean eP = false;
   private float Yo = 0.0F;
   private float Yp = 0.0F;
   private long Vl = System.nanoTime();

   public Hs() {
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.MOUSE_ACTION});
      this.d(
         new zu[]{
            this.ajm = ((Ab)new Ab().bT("replay-timeline-menu-slide-slider")).y(new CX().bT("replay-timeline-menu-slide-slider-divider")),
            this.AG = new Ab().bT("replay-timeline-menu-slide-content")
         }
      );
   }

   @Override
   public void no() {
      super.no();
      this.Yp = this.y;
      this.Yo = this.y;
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      if (this.eP) {
         int var2 = this.Bn();
         this.Yo = XG.v(var2, this.sV - this.FO(), this.sV);
         if (!db.minecraft.cG(0)) {
            this.eP = false;
            if (this.Yo < this.sV - this.FO() / 2.0F) {
               this.Yo = this.sV - this.FO();
            } else {
               this.Yo = this.sV;
            }
         }
      }

      long var5 = System.nanoTime();
      float var4 = (float)(var5 - this.Vl) / 1000000.0F;
      this.Vl = var5;
      this.Yp = this.Yp + (this.Yo - this.Yp) / Math.max(1.0F, 20.0F / var4);
      this.moveTo(this.x, this.Yp);
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 == Kd.a.PRESS && this.ajm.H(var1, var2)) {
         this.eP = true;
         return true;
      } else {
         return super.a(var1, var2, var3, var4);
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.ajm.H(var1, var2)) {
         if (this.Yo < this.sV - this.FO() / 2.0F) {
            this.Yo = this.sV;
         } else {
            this.Yo = this.sV - this.FO();
         }

         this.eP = false;
         return true;
      } else {
         return super.m(var1, var2, var3);
      }
   }

   private float FO() {
      return this.getHeight() - this.ajm.getHeight();
   }

   public zu<?> Et() {
      return this.AG;
   }
}
