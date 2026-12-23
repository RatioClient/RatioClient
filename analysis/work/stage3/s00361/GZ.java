package net.badlion.a;
import mc.*;

class GZ implements adM<Void> {
   GZ(GU var1, String var2) {
      this.aiJ = var1;
      this.aiK = var2;
   }

   public void b(Void var1) {
      db.jl.d(GU.d(this.aiJ), this.aiK, true);
      if (db.jl.md(GU.d(this.aiJ))) {
         GU.e(this.aiJ).fb(GU.d(this.aiJ));
         GU.f(this.aiJ).cb(GU.d(this.aiJ));
      } else {
         GU.a(this.aiJ, GU.Fq().submit(new Ha(this)));
      }
   }
}
