package net.badlion.a;
import mc.*;

public class Dm extends Db<IR, Dm> {
   private final IS acB;
   private final xU acC;

   public Dm(xU var1, IS var2, net.badlion.clientcommon.util.cx<IR> var3) {
      super(var2.HX(), var2.HX().getName(), var3);
      this.acB = var2;
      this.acC = var1;
      this.aco.bT("menu-style-dropdown-text");
   }

   @Override
   public void init() {
      this.Dv();
      this.nk().a(this.Bd(), this.Bg(), this, Kj.a.WIDTH);
      this.nl().a(this.Bd(), this.Bh(), this, Kj.a.HEIGHT);
      boolean var1 = true;
      DE var2 = null;

      for (IR var4 : this.acB.HY()) {
         if (!var4.Hx() || xU.Sp) {
            boolean var5 = db.eX() == var4.Hz() || !var4.Hx();
            var2 = new DE<>(var4, new Dn(this, var5)).s(this.nk().Ky(), this.nl().Ky());
            if (var5 && var4.Hx()) {
               var2.d(
                  new zu[]{
                     new Ah(var4.getName()).bT("theme-manager-style-dropdown-text"),
                     ((AC)((AC)((AC)((AC)new AC(gP.vm).f(new Do(this, var4))).bT("theme-manager-style-dropdown-button")).ob()).b(Ae.a.HORIZONTAL).aH(6))
                        .y(new II(LC.b("Rename")).a(IJ.a.MOUSE_LEFT)),
                     ((AC)((AC)((AC)new AC(gP.vL).f(new Dq(this, var4))).bT("theme-manager-style-dropdown-button")).b(Ae.a.HORIZONTAL).aH(6))
                        .y(new II(LC.b("Reset to Defaults")).a(IJ.a.MOUSE_TOP)),
                     ((AC)((AC)((AC)new AC(gP.vk).f(new Ds(this, var4))).bT("theme-manager-style-dropdown-button")).b(Ae.a.HORIZONTAL).aH(6))
                        .y(new II(LC.b("Delete")).a(IJ.a.MOUSE_RIGHT))
                  }
               );
            } else {
               aCN var6 = var5 ? null : aCN.afV.brk();
               if (var6 != null) {
                  var6.dL(0.45F);
               }

               var2.y(((Ah)new Ah(var4.getName()).bT("theme-manager-style-dropdown-text")).e(var6 == null ? null : new Du(this, var6)));
               if (!var5) {
                  String var7 = db.eX()
                     ? LC.b("This style was created on a non-lite BLC version and is not supported in this version.")
                     : LC.b("This style was created on BLC Lite and is not supported in this version.");
                  var2.y(new II(var7).aH(6));
               }
            }

            if (var1) {
               var2.bT("dropdown-segment-top");
               var1 = false;
            }

            this.a(var2);
         }
      }

      if (var2 != null) {
         var2.bT("dropdown-segment-bottom");
      }

      super.init();
   }
}
