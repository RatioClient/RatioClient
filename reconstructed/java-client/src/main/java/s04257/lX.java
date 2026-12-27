package net.badlion.a;
import mc.*;


public class lX extends lV {
   public lX() {
      super("center-insider-menu");
      Et var1 = (Et)new Et(null)
         .d(new zu[]{new zt().bT("center-insider-menu-container").d(new zu[]{this.Ew = new zV().bT("center-insider-menu-container-search").n((java.util.Collection<zV.a>)this.qW())})});
      var1.a(aHj.PREMIUM);
      this.BI = var1.sk();
      this.BI.B(var1x -> this.Ew.aK(var1x));
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
      this.a(new yX(zc.CENTER, 100L));
   }
}
