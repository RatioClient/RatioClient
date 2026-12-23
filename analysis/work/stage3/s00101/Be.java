package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.Locale;

public class Be extends zu<Be> {
   private final AZ ZA;
   private float ZB;
   private float ZC;
   private boolean eP;

   public Be(AZ var1) {
      this.ZA = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_ACTION});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      Color var2 = net.badlion.clientcommon.util.W.J(this.ZA.Cu(), 1.0F, 1.0F);
      int var3 = (int)Long.parseLong(String.format(Locale.ROOT, "FF%02x%02x%02x", var2.getRed(), var2.getGreen(), var2.getBlue()), 16);
      gI.b(this.x, this.y, this.width, this.height, 4.0F, new aCN(var3));
      gI.a(this.x, this.y, this.width, this.height, 4.0F, 4.0F, 4.0F, 4.0F, new aCN(), true, gP.vf.nz());
      if (this.eP) {
         this.eP = db.minecraft.cG(0);
      }

      float var4 = this.x + this.ZB * this.width;
      float var5 = this.y + this.ZC * this.height;
      if (this.eP) {
         var4 = XG.v(this.Bm(), this.x, this.x + this.width);
         var5 = XG.v(this.Bn(), this.y, this.y + this.height);
         this.ZB = (var4 - this.x) / this.width;
         this.ZC = (var5 - this.y) / this.height;
         this.ZA.av(XG.v(this.ZB, 0.0F, 1.0F));
         this.ZA.aw(XG.v(1.0F - this.ZC, 0.0F, 1.0F));
         this.ZA.Cp();
      }

      gI.a(var4 - 4.0F, var5 - 4.0F, 7.0F, 7.0F, new Jg(true, 2.0F, new aCN(), 5.0F));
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

   public void A(float var1, float var2) {
      this.ZB = var1;
      this.ZC = 1.0F - var2;
   }
}
