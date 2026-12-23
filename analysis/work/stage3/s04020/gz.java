package net.badlion.a;
import mc.*;

public class gz {
   private final aND sE = new aND(0.0F, 5.0F);
   private final aCN sF = new aCN(-1);
   private boolean enabled = true;
   private f sG;

   public void z(int var1, int var2) {
      if (this.enabled) {
         if (this.sG != null) {
            double var3 = this.sG.getX();
            double var5 = this.sG.getY();
            dE var7 = db.getInstance().fu();
            var7.ia().setValue(true);
            db.getInstance().fI().l(lB.qS());
            db.getInstance().fD().mV().a(new gq(this.sG, -(var1 - var3), -(var2 - var5)));
            gv var8 = db.getInstance().fD();
            if (var8.mV().v(var1, var2)) {
               nc var9 = db.getInstance().fI().r(nc.rb());
               if (var9 != null) {
                  if (var9.sm() == null) {
                     var9.sa();
                  } else {
                     var9.sl();
                  }
               }
            }
         }
      }
   }

   public void c(int var1, int var2, boolean var3) {
      if (this.enabled) {
         if (!var3) {
            this.sG = this.A(var1, var2);
         } else {
            this.sG = null;
         }
      }
   }

   public void render() {
      if (this.enabled) {
         if (this.sG != null) {
            int var1 = (int)this.sG.getX();
            int var2 = (int)this.sG.getY();
            int var3 = (int)this.sG.getWidth();
            int var4 = (int)this.sG.getHeight();
            int var5 = -1988048;
            db.iW.aes();
            db.iW.s(var1, var2, 0.0F);
            db.iY.a(-1.0, -1.0, var3 + 1, var4 + 1, 872415231);
            db.iY.a(0.0, -1.0, var3, 0.0, var5);
            db.iY.a(-1.0, 0.0, 0.0, var4, var5);
            db.iY.a(var3, 0.0, var3 + 1, var4, var5);
            db.iY.a(0.0, var4, var3, var4 + 1, var5);
            db.iW.aet();
            int var6 = yQ.aD(db.minecraft.kY());
            int var7 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
            gv var8 = db.getInstance().fD();
            var8.mW().a(this.sG, var6, var7);
         }

         dE var10 = db.getInstance().fu();
         if (var10.ia().isFalse()) {
            this.sF.dL(this.sE.bHo());

            for (f var12 : db.getInstance().getWrapper().getModProfileManager().aon().cr()) {
               int var13 = (int)var12.getX();
               int var14 = (int)var12.getY();
               int var15 = (int)var12.getWidth();
               int var16 = (int)var12.getHeight();
               int var17 = this.sF.brc();
               byte var9 = 2;
               db.iW.aes();
               db.iW.s(var13, var14, 0.0F);
               db.iY.a(-var9, -var9, var15 + var9, 0.0, var17);
               db.iY.a(-var9, 0.0, 0.0, var16, var17);
               db.iY.a(var15, 0.0, var15 + var9, var16, var17);
               db.iY.a(-var9, var16, var15 + var9, var16 + var9, var17);
               db.iW.aet();
            }

            this.sE.update();
            if (this.sE.isFinished()) {
               this.sE.g(this.sE.bHp() > 0.0F ? 0.0F : 1.0F);
            }
         }
      }
   }

   private f A(int var1, int var2) {
      for (f var4 : db.getInstance().getWrapper().getModProfileManager().aon().cr()) {
         if (net.badlion.clientcommon.util.ap.b(var1, var2, var4.getX(), var4.getY(), var4.getWidth(), var4.getHeight())) {
            return var4;
         }
      }

      return null;
   }

   public gG.a B(int var1, int var2) {
      if (!this.enabled) {
         return null;
      } else if (this.sG != null) {
         return this.C(var1, var2) ? gG.a.HAND : gG.a.MOVE;
      } else {
         return null;
      }
   }

   private boolean C(int var1, int var2) {
      gv var3 = db.getInstance().fD();
      float var4 = var3.j(this.sG.getY(), this.sG.getHeight());
      int var5 = var3.mY();
      int var6 = (int)this.sG.getX() + var3.mZ();
      int var7 = (int)(this.sG.getX() + this.sG.getWidth()) - var3.mZ() - var5;
      return net.badlion.clientcommon.util.ap.b(var1, var2, var6, var4, var5, var5) || net.badlion.clientcommon.util.ap.b(var1, var2, var7, var4, var5, var5);
   }

   public void setEnabled(boolean var1) {
      this.enabled = var1;
   }
}
