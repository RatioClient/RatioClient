package net.badlion.a;
import mc.*;

public class qX extends qW {
   protected final Es<?> FJ = this.rJ();
   protected zV BX = this.sE();

   public qX() {
      super("profile-center-menu");
      this.pO();
      this.p(this.FJ);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(new yX(zc.CENTER, 100L));
   }

   protected Es<?> rJ() {
      return (Es<?>)new Et(LC.b("Profiles"))
         .d(new zu[]{new zt().bT("center-blcs-menu-container").y(new zt().bT("profile-center-menu-main-container").l(this.au(false)))});
   }

   protected zV sE() {
      return new zV().bT("profile-center-menu-left-scrollable").n(this.vJ());
   }

   protected void pO() {
      this.FJ.st().Bi().bU("center-igm-filter-box").bT("profile-center-menu-left-container").y(this.BX);
      this.FJ.a(aHj.PROFILES);
      this.FJ.sk().B(new qY(this));
   }
}
