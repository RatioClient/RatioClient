package net.badlion.a;
import mc.*;

public class gx {
   private final gv kE;

   public gx(gv var1) {
      this.kE = var1;
   }

   public void a(net.badlion.a.fp var1) {
      if (!this.kE.mV().mN().isEmpty()) {
         double var2 = 0.0;
         double var4 = 0.0;
         if (!db.getInstance().fr().is1_14() || var1.isPressed()) {
            if (var1.kO() == db.jG.j(Xv.a.KEY_LEFT)) {
               var2 = -1.0;
            } else if (var1.kO() == db.jG.j(Xv.a.KEY_RIGHT)) {
               var2 = 1.0;
            } else if (var1.kO() == db.jG.j(Xv.a.KEY_UP)) {
               var4 = -1.0;
            } else if (var1.kO() == db.jG.j(Xv.a.KEY_DOWN)) {
               var4 = 1.0;
            }
         }

         int var6 = this.kE.mV().mJ();

         for (gq var8 : this.kE.mV().mN()) {
            this.kE.mV().a(var8.mz(), var8.mz().getX() + var2, var8.mz().getY() + var4);
         }
      }
   }
}
