package net.badlion.a;
import mc.*;

public class wz extends wx {
   protected final Es<?> FJ;
   protected zu<?> Ro;

   public wz() {
      super("center-blcs-menu");
      this.xy();
      this.FJ = this.sN();
      this.FJ.a(aHj.SETTINGS);
      this.BI = this.FJ.sk();
      this.BI.B(new wA(this));
      this.sP();
      this.p(this.FJ);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
      this.a(new yX(zc.CENTER, 100L));
      this.bQ("settings-menu");
      this.a(1, new JW(LC.b("New Emote Settings"), LC.b("We added new options for emotes for you to use"), this.Ro));
   }

   public zu<?> d(wF var1) {
      Ay var2 = new IH("center-igm-filter-tab", var1.getTexture(), var1.getName()).s(new wC(this, var1)).f(new wB(this, var1));
      this.FJ.st().y(var2);
      if (var1 == wF.EMOTES) {
         this.Ro = var2;
      }

      return var2;
   }

   protected Es<?> sN() {
      return (Es<?>)new Et(LC.b("Categories"))
         .d(new zu[]{new zt().bT("center-blcs-menu-container").y(this.Ew = new zV().bT("center-blcs-menu-container-search").n(this.c(this.Rk)))});
   }

   protected void sP() {
      for (wF var4 : wF.settings()) {
         if (var4 != wF.NONE) {
            this.d(var4);
         }
      }
   }

   @Override
   protected wF sO() {
      return wF.GENERAL;
   }
}
