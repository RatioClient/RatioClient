package net.badlion.a;
import mc.*;


public class mg extends lV {
   public mg() {
      super("sidebar-insider-menu");
      Ew var1 = (Ew)new Ew()
         .d(new zu[]{new zt().bT("sidebar-insider-menu-container").y(this.Ew = new zV().bT("sidebar-insider-menu-container-search").n((java.util.Collection<zV.a>)this.qW()))});
      var1.a(aHj.PREMIUM);
      this.BI = var1.sk();
      this.BI.a(new Kg());
      this.BI.B(var1x -> this.Ew.aK(var1x));
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
      this.a(new yX(zc.RIGHT, 100L));
   }

   @Override
   protected IJ.a qZ() {
      return IJ.a.LEFT;
   }
}
