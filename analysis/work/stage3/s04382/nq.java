package net.badlion.a;
import mc.*;

public class nq extends qZ {
   public nq() {
      this.aT(false);
      this.DP.setEnabled(false);
      if (db.minecraft.kA() == null) {
         this.aN(true);
      }
   }

   @Override
   public Es<?> rJ() {
      return new nh();
   }

   @Override
   protected String sD() {
      return super.sD();
   }

   @Override
   protected zV sE() {
      return new zV().bT("lite-profile-center-menu-center-scrollable").n(this.vJ());
   }

   @Override
   protected void pO() {
      this.FJ.st().d(new zu[]{new ni(LC.b("New Profile")).f(() -> {
         db.getInstance().getWrapper().getModProfileManager().aob();
         this.close();
         yM var1 = db.getInstance().fI().k(qW.rb());
         var1.b(this.zH());
      }), new ni(LC.b("Presets")).f(() -> {
         yM var0 = db.getInstance().fI().a(ry.class, true);
         var0.g(qW.rb());
      }), new ni(LC.b("Search")).f(() -> {
         yM var0 = db.getInstance().fI().a(rM.class, true);
         var0.g(qW.rb());
      }), new ni(LC.b("Uploaded")).f(() -> {
         yM var0 = db.getInstance().fI().a(rP.class, true);
         var0.g(qW.rb());
      }), new ni(LC.b("Open Folder")).f(() -> db.minecraft.k(db.getInstance().getModProfileManager().aoo())), new ni(LC.b("Settings")).f(() -> {
         Yl var0 = db.getInstance().getWrapper().getActiveModProfile();
         db.getInstance().fI().f(new rE(var0));
      })});
      this.FJ.y(new zt().bT(this.sD()).d(new zu[]{this.BX}));
      ((nh)this.FJ).am(false);
      this.FJ.a(aHj.PROFILES);
      this.FJ.sk().B(this.BX::aK);
   }

   @Override
   public void sF() {
      super.sF();
      this.BX.BN();
      this.BX.n(this.vJ());
      this.BX.Bl();
   }
}
