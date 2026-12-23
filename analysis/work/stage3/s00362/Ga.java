package net.badlion.a;
import mc.*;

public class Ga extends Ab<Ga> {
   private final aoH Hw;
   private boolean Hx;
   private AS Hy;

   public Ga(aoH var1, boolean var2) {
      this.Hw = var1;
      this.bT("sba-col-menu-item");
      if (var2) {
         this.bT("sba-col-menu-item-unlocked");
      }

      this.y(new zI(this.Hw.BB()).bT("sba-col-menu-item-item").bq(true));
      this.a(new Kc[]{Kc.MOUSE_HOVER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
   }

   @Override
   protected void nR() {
      this.Hx = false;
      this.sU();
      super.nR();
   }

   @Override
   public void an(boolean var1) {
      this.Hx = false;
      this.sU();
      super.an(var1);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2) && this.Hw.aSd() != null) {
         db.minecraft.dI(this.Hw.aSd());
         return true;
      } else {
         return false;
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) && this.Hw.aSd() != null ? gG.a.HAND : null;
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         this.sU();
         return false;
      } else {
         this.Hx = this.H(var1, var2);
         this.sU();
         return this.Hx;
      }
   }

   private void sU() {
      if (!this.Hx) {
         if (this.Hy != null) {
            this.Hy.rE();
            this.Hv.getElements().remove(this.Hy);
            this.Hy = null;
         }
      } else {
         if (this.Hy == null) {
            this.Hy = new AS().a(new Jg(new aCN(-2147483648 | this.Hw.getItemRarity().getColorCode().getColor())));

            for (String var3 : this.Hw.BB().dB(false)) {
               this.Hy.y(new Ah(var3).bT("sba-col-menu-item-lore"));
            }

            if (this.Hy.getLayer() == 0) {
               this.Hy.aH(5);
            }

            this.Hv.p(this.Hy);
            this.Hy.k(this.Hv);
            this.Hy.Bl();
         }
      }
   }
}
