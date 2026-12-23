package net.badlion.a;
import mc.*;

import java.util.List;

public class nV extends Ab<nV> {
   private final yM Hv;
   private final aoH Hw;
   private boolean Hx;
   private AS Hy;

   public nV(yM var1, aoH var2, int var3) {
      this.Hw = var2;
      this.Hv = var1;
      this.bT("sim-menu-item");
      if (ais.bhx.f(var2)) {
         this.bT("sim-menu-item-favorite");
      }

      Vg var4;
      if (var3 > 0 && !this.Hw.BB().isEmpty()) {
         var4 = this.Hw.BB().aaL();
         var4.cQ(var3);
      } else {
         var4 = this.Hw.BB();
      }

      this.y(
         new zI(var4)
            .bT("sim-menu-item-item")
            .<zI>a(var2.getItemRarity())
            .<zI>bu(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().itemsUiDisplayCosmetics.booleanValue())
            .<zI>bt(false)
            .bs(var1 instanceof nX)
      );
      this.a(new Kc[]{Kc.MOUSE_HOVER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE, Kc.MOUSE_SCROLL});
   }

   public nV(yM var1, aoH var2) {
      this(var1, var2, 1);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.H(var1, var2) && (this.Hv instanceof nW || this.Hv instanceof nX)) {
         if (var3 == 0 && this.Hw.aRU() != null) {
            this.sV();
            return true;
         }

         if (this.Hv instanceof nW && var3 == 1) {
            ((nW)this.Hv).a(this, this.Hw, var1, var2);
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean aj(int var1) {
      if (this.Hy != null && this.Hy.Bj() != null && this.Hy.Bj().Bz().nM()) {
         this.Hy.Bj().Bz().a(false, true, var1);
         return true;
      } else {
         return super.aj(var1);
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : null;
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

   private void sU() {
      if (this.Hv.tj() && this.Hx) {
         if (this.Hy == null) {
            dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
            if (var1.getScrollableTooltip().isTrue()) {
               float var2 = db.minecraft.UI();
               if (var1.getScrollableSizeLimit().isTrue()) {
                  var2 = var1.getScrollableMaxHeight().floatValue() * 25.0F;
               }

               this.Hy = new AS(var2).a(new Jg(new aCN(-2147483648 | this.Hw.getItemRarity().getColorCode().getColor())));
            } else {
               this.Hy = new AS().a(new Jg(new aCN(-2147483648 | this.Hw.getItemRarity().getColorCode().getColor())));
            }

            List var5 = this.Hw.BB().dB(false);
            ais.bhm.a(true, this.Hw.BB(), var5);

            for (String var4 : var5) {
               this.Hy.y(((Ah)new Ah(var4).bT("sim-menu-item-lore")).c(this.Hw.BB()));
            }

            ais.bhm.aHf();
            if (this.Hy.getLayer() == 0) {
               this.Hy.aH(5);
            }

            this.Hv.p(this.Hy);
            this.Hy.k(this.Hv);
            this.Hy.Bl();
            if (this.Hv instanceof nW && this.Hy != null && this.Hy.Bj() != null && this.Hy.Bj().Bz().nM()) {
               ((nW)this.Hv).ao(true);
            }
         }
      } else {
         this.sY();
      }
   }

   private void sV() {
      if (this.Hw != null && this.Hw.BB() != null) {
         this.sY();
         nX var1 = db.getInstance().fI().r(nX.class);
         if (var1 != null) {
            if (!var1.sW().getInternalName().equals(this.Hw.getInternalName())) {
               db.getInstance().fI().b(new nX(this.Hw), true);
            }
         } else {
            db.getInstance().fI().c(new nX(this.Hw), true);
         }
      }
   }

   public aoH sW() {
      return this.Hw;
   }

   public AS sX() {
      return this.Hy;
   }

   public void sY() {
      if (this.Hy != null) {
         this.Hy.rE();
         this.Hv.getElements().remove(this.Hy);
         this.Hy = null;
         if (this.Hv instanceof nW && this.Hy != null && this.Hy.Bj() != null && this.Hy.Bj().Bz().nM()) {
            ((nW)this.Hv).ao(false);
         }
      }
   }
}
