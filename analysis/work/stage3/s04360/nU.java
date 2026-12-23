package net.badlion.a;
import mc.*;

public class nU extends yM {
   private final zu<?> Ht;
   private boolean Hu;

   public nU() {
      zu var1 = new zt()
         .bT("sim-main-anchor")
         .d(new zu[]{this.Ht = ((Ab)new Ab().bT("sim-main-arrow-container")).d(new zu[]{new Ae(gP.vK).bT("sim-main-arrow-icon")})});
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aG(false);
   }

   @Override
   public boolean e(int var1, int var2, boolean var3) {
      yQ var4 = db.getInstance().fI();
      nW var5 = var4.r(nW.class);
      if (!this.Hu && var5 == null && this.Ht.H(var1, var2)) {
         this.Ht.bj(true);
         var4.k(nW.class);
         this.Hu = true;
      }

      return super.e(var1, var2, var3);
   }

   @Override
   public void tick() {
      if (db.minecraft.kA() == null) {
         this.close();
      } else {
         super.tick();
      }
   }

   @Override
   public void close(boolean var1) {
      db.getInstance().fI().o(nW.class);
      super.close(var1);
   }
}
