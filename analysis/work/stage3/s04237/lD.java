package net.badlion.a;
import mc.*;

public class lD extends yM implements lC {
   private final net.badlion.a.gz DP = new net.badlion.a.gz();
   private final net.badlion.a.zq DI;
   private final zt DJ;
   private boolean DQ = true;
   private boolean DR = false;
   private int DS;

   public lD() {
      zu var1 = new zt()
         .bT("lite-editing-full-screen-anchor")
         .y(
            new zt()
               .bT("lite-editing-anchor")
               .d(
                  new zu[]{
                     ((AC)new AC(gP.vA).bT("editing-anchor-button-btn")).f(() -> db.getInstance().fI().a(lF.class, true)),
                     ((AC)new AC(gP.wN).c(new String[]{"editing-anchor-button-btn", "editing-anchor-button-below"})).f(() -> {
                        this.DQ = false;
                        this.close();
                        db.getInstance().fI().k(nc.rb()).aY(true);
                     }),
                     this.DJ = new zt()
                        .bT("editing-align-anchor")
                        .d(new zu[]{new Ah(LC.b("Alignment")).bT("editing-align-text"), this.DI = new zQ(null, null).a(new lE(this))})
                        .bj(db.getInstance().fD().mV().mN().size() <= 0)
                  }
               )
         );
      this.zy().be(true).bf(true);
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public gG.a B(int var1, int var2) {
      gG.a var3 = super.B(var1, var2);
      if (var3 == null) {
         var3 = this.DP.B(var1, var2);
         if (var3 == null) {
            var3 = db.getInstance().fD().mW().na();
         }
      }

      return var3;
   }

   @Override
   public void tick() {
      super.tick();
      if (this.DR) {
         this.DS++;
      } else {
         this.DS = 0;
      }

      byte var1 = 0;
      byte var2 = 0;
      if (db.jG.k(Xv.a.KEY_LEFT)) {
         var1 = -1;
      } else if (db.jG.k(Xv.a.KEY_RIGHT)) {
         var1 = 1;
      } else if (db.jG.k(Xv.a.KEY_UP)) {
         var2 = -1;
      } else if (db.jG.k(Xv.a.KEY_DOWN)) {
         var2 = 1;
      }

      if (var1 == 0 && var2 == 0) {
         this.DR = false;
      } else {
         if (this.DS > 10 || !this.DR) {
            for (gq var4 : db.getInstance().fD().mV().mN()) {
               db.getInstance().fD().mV().a(var4.mz(), var4.mz().getX() + var1, var4.mz().getY() + var2);
            }
         }

         this.DR = true;
      }
   }

   @Override
   public net.badlion.a.zq qR() {
      return this.DI;
   }

   @Override
   public void af(boolean var1) {
      if (this.DJ != null) {
         this.DJ.bj(var1);
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fD().open();
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      if (this.DQ) {
         db.minecraft.k(null);
      }

      if (db.getInstance().fD().isOpen()) {
         db.getInstance().fD().close();
      }
   }

   @Override
   protected void qr() {
      super.qr();
      this.DP.render();
   }

   @Override
   public boolean e(int var1, int var2, boolean var3) {
      boolean var4 = super.e(var1, var2, var3);
      this.DP.c(var1, var2, var4);
      return var4;
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4 && !this.H(var1, var2)) {
         this.DP.z(var1, var2);
      }

      return var4;
   }
}
