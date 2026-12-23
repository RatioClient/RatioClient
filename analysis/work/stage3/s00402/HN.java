package net.badlion.a;
import mc.*;

public class HN extends HM {
   private final HJ ajQ;
   private boolean ajR = false;

   public HN(HJ var1, HJ var2) {
      super(var1);
      this.ajQ = var2;
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      super.d(var1, var2, var3);
      if (!this.Hx && this.ajR) {
         this.Hx = this.ajQ.H(var1, var2);
      }

      if (!this.Hx && this.ajR) {
         this.Hx = net.badlion.clientcommon.util.ap.b(var1, var2, this.VV.x, this.ajQ.y, this.ajQ.x - this.VV.x + 5.0F, this.ajQ.height);
      }

      this.Ge();
      return this.Hx;
   }

   @Override
   public boolean H(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.VV.width, this.height);
   }

   @Override
   public void o(int var1, int var2, int var3) {
      super.o(var1, var2, var3);
      this.Ge();
   }

   private void Ge() {
      if (this.Hx && !this.ajR) {
         this.ajQ.aH(this.Wf + 1);
         this.ajQ.a(new Ku(this.VV.x + this.VV.width + 3.0F), new Ku(this.y));
         this.Hv.p(this.ajQ);
         this.ajQ.k(this.Hv);
         this.ajQ.Bl();
         this.ajR = true;
      }

      if (!this.Hx && this.ajR) {
         this.Hv.getElements().remove(this.ajQ);
         this.ajQ.rE();
         this.ajR = false;
      }
   }
}
