package net.badlion.a;
import mc.*;

public class Hk<T extends Hk<T>> extends AM<T> {
   private final UP ri;
   private final AJ<?> aiW;
   private final sr aiX;

   public Hk(sr var1, UP var2, boolean var3) {
      this.aiX = var1;
      this.ri = var2;
      WJ var4 = db.jl.eN();
      VH var5 = db.minecraft.UY().o(var2.WI());
      if (var5 != null) {
         var4 = var5.acZ();
      } else if ((var2.WI().hashCode() & 1) == 1) {
         var4 = db.jl.bAd();
      }

      this.f(new Hn(this, var2))
         .j(new Hm(this, var2))
         .bT("replay-players-menu-player-container")
         .d(
            new zu[]{
               new DZ(var4, null).bT("replay-players-menu-player-head"),
               new Ah(var2.getName()).bT("replay-players-menu-player-text"),
               this.aiW = new AJ<AJ<?>>(gP.vH, gP.vI, var3, new Hl(this, var1, var2)).bT("replay-players-menu-player-toggle")
            }
         );
   }

   public void ct(boolean var1) {
      this.aiW.bH(var1);
      this.aiX.wr().a(this.ri.WI(), var1);
   }
}
