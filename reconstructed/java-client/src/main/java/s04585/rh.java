package net.badlion.a;
import mc.*;


public class rh extends qW {
   private final zV BX;

   public rh() {
      super("profile-side-menu");
      Ew<Ew<?>> var1 = new Ew<>(); // raw Ew erases sk()'s EN return, breaking the method-ref
      var1.d(new zu[]{this.BX = new zV().bT("profile-side-menu-scrollable").n(this.bo("profile-side-menu-profile"))});
      var1.a(aHj.PROFILES);
      var1.sk().B(this.BX::aK);
      var1.sk().a(new Kg());
      var1.d(new zu[]{new CX().bT("profile-menu-divider")});
      var1.d(new zu[]{new zt().bT("profile-side-menu-main-container").l(this.au(true))});
      this.p(var1);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
      this.a(new yX(zc.RIGHT, 100L));
   }

   @Override
   public void sF() {
      super.sF();
      this.BX.BN();
      this.BX.n(this.bo("profile-side-menu-profile"));
      this.BX.Bl();
   }
}
