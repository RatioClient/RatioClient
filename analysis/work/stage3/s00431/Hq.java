package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class Hq extends Hp<Hq> {
   private List<agO> ajg = new ArrayList<>();
   private boolean ajh = false;
   private int aji = -1;

   public Hq() {
      super(null, true);
      this.a(new Kc[]{Kc.KEY_PRESS, Kc.MOUSE_CLICK, Kc.MOUSE_DOUBLE_CLICK});
   }

   @Override
   public void f(IR var1) {
      float var2 = this.width / this.aeR;
      float var3 = 10.0F;
      float var4 = this.y + this.height - var3 - 1.0F;
      db.iW.adZ();
      db.iW.adT();

      for (Long var6 : db.getInstance().fC().ayk().aCi()) {
         float var7 = (float)var6.longValue() / 1000.0F;
         float var8 = this.x + var7 * var2 - this.height / 2.0F;
         gI.a(var8, this.y, this.height, this.height, aCN.afV, gP.xk);
      }

      int var11 = 0;

      for (agO var14 : this.ajg) {
         aCN var16;
         if (this.aji == var11) {
            var16 = new aCN().dL(0.5F);
         } else {
            var16 = new aCN();
         }

         float var9 = var14.getTime() / 1000.0F;
         if (var9 < this.aeR) {
            float var10 = this.x + var9 * var2 - var3 / 2.0F;
            gI.a(var10, var4, var3, var3, var16, gP.xj);
         }

         var11++;
      }

      if (this.aji >= 0 && this.aji < this.ajg.size() && this.ajh) {
         if (db.minecraft.cG(0)) {
            float var13 = db.minecraft.kY();
            agO var15 = this.ajg.get(this.aji);
            float var17 = XG.v((var13 - this.x) / this.width, 0.0F, 1.0F);
            float var18 = this.aeQ + (this.aeR - this.aeQ) * var17;
            var15.eW((int)(var18 * 1000.0F));
         } else {
            this.ajh = false;
         }
      }
   }

   @Override
   public boolean a(int var1, int var2, int var3, Kd.a var4) {
      if (var4 == Kd.a.PRESS || var4 == Kd.a.DRAG) {
         float var5 = 10.0F;
         int var6 = 0;

         for (agO var8 : this.ajg) {
            float var9 = this.x + var8.getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
            float var10 = this.y + this.height - var5 - 1.0F;
            if (Math.abs(var9 - var1) < var5 && Math.abs(var10 - var2) < var5) {
               this.aji = var6;
               this.ajh = var4 == Kd.a.DRAG;
               return true;
            }

            var6++;
         }

         this.aji = -1;
         this.ajh = false;
      }

      return super.a(var1, var2, var3, var4);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      return this.H(var1, var2);
   }

   @Override
   public boolean n(int var1, int var2, int var3) {
      float var4 = 10.0F;
      int var5 = 0;

      for (agO var7 : this.ajg) {
         float var8 = this.x + var7.getTime() / 1000.0F / (this.aeR - this.aeQ) * this.width;
         float var9 = this.y + this.height - var4 - 1.0F;
         if (Math.abs(var8 - var1) < var4 && Math.abs(var9 - var2) < var4) {
            this.aji = var5;
            db.getInstance().fI().a(new uc(this.ajg.get(this.aji)), true);
            return true;
         }

         var5++;
      }

      return super.n(var1, var2, var3);
   }

   @Override
   public boolean d(char var1, int var2) {
      if (this.aji >= 0 && this.aji < this.ajg.size() && var2 == db.jG.j(Xv.a.KEY_DELETE)) {
         this.ajg.remove(this.aji);
         this.aji = -1;
         this.ajh = false;
      }

      return super.d(var1, var2);
   }

   public void q(List<agO> var1) {
      this.ajg = var1;
   }
}
