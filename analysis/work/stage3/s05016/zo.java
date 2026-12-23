package net.badlion.a;
import mc.*;

public class zo<T extends zo<?>> extends Ah<T> {
   private At.a VK;
   private adL<Integer, Integer, zu<?>> VL;
   private zu<?> VM = null;
   private boolean Hx = false;
   private int hn = 0;
   private int ho = 0;

   public zo(String var1) {
      super(var1);
      this.a(new Kc[]{Kc.MOUSE_HOVER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
   }

   public zo<T> b(At.a var1) {
      this.VK = var1;
      return this;
   }

   public zo<T> a(adL<Integer, Integer, zu<?>> var1) {
      this.VL = var1;
      return this;
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         if (this.VK != null) {
            this.VK.onClick();
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         this.sU();
         return false;
      } else {
         if (this.H(var1, var2)) {
            this.Hx = true;
            this.hn = var1;
            this.ho = var2;
         } else {
            this.Hx = false;
         }

         this.sU();
         return this.Hx;
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : null;
   }

   private void sU() {
      if (this.VL != null) {
         if (this.Hx) {
            if (this.VM == null) {
               this.VM = this.VL.apply(this.hn, this.ho);
               if (this.VM.getLayer() == 0) {
                  this.VM.aH(2);
               }

               this.y(this.VM);
               this.VM.k(this.Hv);
               this.Bl();
            }
         } else {
            if (this.VM != null) {
               this.VM.rE();
               this.x(this.VM);
               this.VM = null;
               this.Bl();
            }
         }
      }
   }
}
