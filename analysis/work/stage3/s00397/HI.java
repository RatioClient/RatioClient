package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public class HI extends Ae<HI> {
   private final boolean ajE;
   private final int index;
   private final MutableInt ajF;
   private final WK ajv;
   private boolean Hx = false;

   public HI(net.badlion.clientcommon.util.co<WJ> var1, int var2, MutableInt var3, WK var4) {
      super(var1);
      this.ajE = var2 == -1;
      this.index = var2;
      this.ajF = var3;
      this.ajv = var4;
      this.a(new Kc[]{Kc.MOUSE_HOVER, Kc.MOUSE_CLICK});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      aCN var2 = var1.HN();
      aCN var3 = new aCN();
      if (this.Hx) {
         gI.a(this.x, this.y, this.width, this.height, new aCN(Integer.MIN_VALUE));
         if (this.ajE) {
            gI.a(this.x, this.y, this.width, this.height, var2, gP.vh);
         } else {
            gI.a(this.x - this.width / 4.0F, this.y, this.width, this.height, this.ad(this.Bm(), this.Bn()) ? var2 : var3, gP.vg);
            if (this.index > 0) {
               gI.a(this.x + this.width / 2.0F, this.y, this.width / 2.0F, this.height / 2.0F, this.ae(this.Bm(), this.Bn()) ? var2 : var3, gP.vi);
            }

            if (this.index < this.ajF.intValue() - 1) {
               gI.a(
                  this.x + this.width / 2.0F,
                  this.y + this.height / 2.0F,
                  this.width / 2.0F,
                  this.height / 2.0F,
                  this.af(this.Bm(), this.Bn()) ? var2 : var3,
                  gP.vj
               );
            }
         }
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         return false;
      } else {
         this.Hx = this.H(var1, var2);
         return this.Hx;
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.Hx && var3 == 0) {
         uT var4 = (uT)this.Hv;
         if (this.ajE) {
            var4.a(this.ajv, 0);
         } else if (this.ad(var1, var2)) {
            var4.a(this.ajv, -1);
         } else if (this.index != 0 && this.ae(var1, var2)) {
            var4.b(this.ajv, this.index - 1);
         } else if (this.index < this.ajF.intValue() - 1 && this.af(var1, var2)) {
            var4.b(this.ajv, this.index + 1);
         }

         return true;
      } else {
         return false;
      }
   }

   private boolean ad(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x, this.y, this.width / 2.0F, this.height);
   }

   private boolean ae(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x + this.width / 2.0F, this.y, this.width / 2.0F, this.height / 2.0F);
   }

   private boolean af(int var1, int var2) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, this.x + this.width / 2.0F, this.y + this.height / 2.0F, this.width / 2.0F, this.height / 2.0F);
   }
}
