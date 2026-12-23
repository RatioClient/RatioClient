package net.badlion.a;
import mc.*;

public class Bz extends Bk {
   private zu<?> ZW;
   private zu<?> ZX;

   public Bz(jn var1, aCU var2, boolean var3, Ch var4) {
      super(var1, var2, var3, var4);
      this.a(new Kc[]{Kc.MOUSE_HOVER});
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      super.d(var1, var2, var3);
      boolean var4 = this.H(var1, var2);
      if (this.ZW != null) {
         this.ZW.bj(!super.ZH && !var4);
         this.ZW.nL();
      }

      if (this.ZX != null) {
         this.ZX.bj(!var4);
         this.ZX.nL();
      }

      return var4 && !var3;
   }

   @Override
   protected void a(Ch var1) {
      this.bT("lite-cosmetics-menu-cosmetic-container")
         .j(new BB(this))
         .f(new BA(this))
         .d(
            new zu[]{
               new zt()
                  .bT("lite-cosmetics-menu-cosmetic-title-container")
                  .d(
                     new zu[]{
                        !this.ZG ? new zt().bT("lite-cosmetics-menu-cosmetic-favorite-icon") : null,
                        ((Ah)new Ah(this.Cf.getName() != null ? this.Cf.getName() : LC.b("Unknown")).bT("lite-cosmetics-menu-cosmetic-title")).e(new BC(this)),
                        !this.ZG
                           ? (
                              this.ZW = ((AJ)((AJ)new AJ(gP.vy, gP.vx, this.ZH, new BD(this)).bj(true)).bT("lite-cosmetics-menu-cosmetic-favorite-icon"))
                                 .bx(true)
                           )
                           : null
                     }
                  ),
               this.CC(),
               this.b(var1)
            }
         );
   }

   @Override
   protected zu<?> b(Ch var1) {
      return new zt()
         .bT("cosmetics-menu-cosmetic-bottom-row")
         .d(
            new zu[]{
               new zt()
                  .bT("cosmetics-menu-cosmetic-bottom-left")
                  .d(
                     new zu[]{
                        this.Cf.brq()
                           ? new AY(this.Cf.getModColor()).g(new BF(this)).bT("cosmetics-menu-cosmetic-color-picker").bJ(true).i(new BE(this))
                           : null,
                        this.CD()
                     }
                  ),
               new zt().bT("cosmetics-menu-cosmetic-bottom-middle").d(new zu[]{this.CA()}),
               new zt()
                  .bT("cosmetics-menu-cosmetic-bottom-right")
                  .d(
                     new zu[]{
                        var1 != null
                           ? (this.ZX = ((AC)new AC("cosmetics-menu-cosmetic-settings", var1.getTexture()).f(new BG(this, var1))).b(Ae.a.BOTH))
                           : null
                     }
                  )
            }
         );
   }

   @Override
   protected zu<?> CC() {
      return new zt().bT("cosmetics-menu-cosmetic-image-container").d(new zu[]{new Bx(this.Cf).bT("cosmetics-menu-cosmetic-image")});
   }
}
