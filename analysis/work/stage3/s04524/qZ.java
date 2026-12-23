package net.badlion.a;
import mc.*;

public class qZ extends qX {
   protected final net.badlion.a.gz DP = new net.badlion.a.gz();

   public qZ() {
      this.zy().bg(false);
      this.zy().bf(true);
      this.aT(true);
   }

   @Override
   public Es<?> rJ() {
      EA var1 = new EA();
      var1.DJ();
      var1.ss();
      return var1;
   }

   @Override
   protected zV sE() {
      return new zV().bT("lite-profile-center-menu-center-scrollable").n(this.vJ());
   }

   @Override
   protected Hc<?> a(YB var1, String var2) {
      db.getInstance().getWrapper().getModProfileManager().n(var1);
      GT var3 = new GT(var1);
      if (var2 != null) {
         var3.bT(var2);
      }

      return var3;
   }

   protected String sD() {
      return "lite-profile-center-menu-center-main";
   }

   @Override
   protected void pO() {
      this.FJ
         .y(
            new zt()
               .bT(this.sD())
               .d(
                  new zu[]{
                     ((Ab)new Ab().bT("lite-settings-center-blcs-menu-container-profiles-header"))
                        .d(
                           new zu[]{
                              new AO("lite-profile-menu-button", LC.b("New Profile")).f(new ra(this)),
                              new AO("lite-profile-menu-button", LC.b("Presets")).f(new rb(this)),
                              new AO("lite-profile-menu-button", LC.b("Search")).f(new rc(this)),
                              new AO("lite-profile-menu-button", LC.b("Uploaded")).f(new rd(this)),
                              new AO("lite-profile-menu-button", LC.b("Open Folder")).f(new re(this)),
                              new AO("lite-profile-menu-button", LC.b("Settings")).f(new rf(this))
                           }
                        ),
                     this.BX
                  }
               )
         );
      this.FJ.a(aHj.PROFILES);
      this.FJ.sk().B(new rg(this));
   }

   @Override
   protected void qr() {
      super.qr();
      this.DP.render();
   }

   @Override
   public boolean e(int var1, int var2, boolean var3) {
      boolean var4 = super.e(var1, var2, var3);
      this.DP.c(var1, var2, var4 || this.H(var1, var2));
      return var4;
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4 && !this.H(var1, var2)) {
         this.DP.z(var1, var2);
      }

      return var4;
   }

   @Override
   public gG.a B(int var1, int var2) {
      gG.a var3 = super.B(var1, var2);
      if (var3 == null) {
         var3 = this.DP.B(var1, var2);
      }

      return var3;
   }
}
