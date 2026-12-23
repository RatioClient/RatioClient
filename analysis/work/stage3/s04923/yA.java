package net.badlion.a;
import mc.*;

class yA extends AC {
   yA(yz var1, gN var2, net.badlion.a.azb var3, boolean var4) {
      super(var2);
      this.Tz = var1;
      this.Tx = var3;
      this.Ty = var4;
   }

   @Override
   public void a(IR var1) {
      if (this.Tx.bnF()) {
         this.a(yz.zi(), yz.zj());
      }

      boolean var2 = this.Tx.bnh();
      boolean var3 = this.Tx.bni();
      if (this.tl() && this.Ty) {
         db.jl.c(gP.vq);
         db.iW.color(1.0F, 0.0F, 0.0F, 1.0F);
         gI.b(this.x + this.width / 2.0F - 12.0F, this.y + this.height / 2.0F - 12.0F, 0.0F, 0.0F, 24.0F, 24.0F);
      } else if (var3) {
         db.jl.c(gP.wi);
         gI.b(this.x + this.width / 2.0F - 12.0F, this.y + this.height / 2.0F - 12.0F, 0.0F, 0.0F, 24.0F, 24.0F);
      } else if (var2) {
         db.jl.c(gP.wg);
         gI.b(this.x + this.width / 2.0F - 12.0F, this.y + this.height / 2.0F - 12.0F, 0.0F, 0.0F, 24.0F, 24.0F);
      }
   }
}
