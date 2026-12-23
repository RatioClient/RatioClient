package net.badlion.a;
import mc.*;

import java.util.List;

public class BY extends Bk {
   private zu<?> ZW;
   private final aCU aah;
   private final List<aCU> aai;
   private int aaj = 0;
   private BX aak;
   private Ah<?> CG;

   public BY(jn var1, List<aCU> var2) {
      super(var1, (aCU)var2.get(0), false, null);
      this.aai = var2;
      this.aah = (aCU)var2.get(0);

      for (int var3 = 0; var3 < var2.size(); var3++) {
         aCU var4 = (aCU)var2.get(var3);
         if (var4.isActive()) {
            this.C(var4);
            this.aaj = var3;
            break;
         }
      }

      this.a(new Kc[]{Kc.MOUSE_HOVER});
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      super.d(var1, var2, var3);
      boolean var4 = this.H(var1, var2);
      if (this.ZW != null && db.eX()) {
         this.ZW.bj(!super.ZH && !var4);
      }

      return var4 && !var3;
   }

   @Override
   protected void a(Ch var1) {
      boolean var2 = db.eX();
      String var3 = var2 ? "lite-" : "";
      this.CG = ((Ah)new Ah(this.Cf.getName() != null ? this.Cf.getName() : LC.b("Unknown")).bT(var3 + "cosmetics-menu-cosmetic-title")).e(new BZ(this));
      this.bT(var3 + "cosmetics-menu-cosmetic-container")
         .j(new Cb(this))
         .f(new Ca(this))
         .d(
            new zu[]{
               new zt()
                  .bT(var3 + "cosmetics-menu-cosmetic-title-container")
                  .d(
                     new zu[]{
                        var2 ? new zt().bT(var3 + "cosmetics-menu-cosmetic-favorite-icon") : null,
                        this.CG,
                        this.ZW = ((AJ)((AJ)new AJ(gP.vy, gP.vx, this.ZH, new Cc(this)).bj(var2)).bT(var3 + "cosmetics-menu-cosmetic-favorite-icon")).bx(true)
                     }
                  ),
               this.CC(),
               this.CL()
            }
         );
   }

   @Override
   protected zu<?> CC() {
      List var1 = this.getChildren();
      Cd var2 = new Cd(this, var1);
      Ce var3 = new Ce(this, var1);
      return new zt()
         .bT("cosmetics-menu-cosmetic-image-container")
         .d(
            new zu[]{
               new zt()
                  .bT("cosmetics-menu-cosmetic-image-side-buttons-container")
                  .d(
                     new zu[]{
                        ((AC)new AC(gP.uX).f(var2)).bT("cosmetics-menu-cosmetic-image-side-buttons-left"),
                        this.aak = new BX(this.Cf).bT("cosmetics-menu-cosmetic-image-preview"),
                        ((AC)new AC(gP.uY).f(var3)).bT("cosmetics-menu-cosmetic-image-side-buttons-right")
                     }
                  )
            }
         );
   }

   private void F(aCU var1) {
      this.C(var1);
      this.aak.E(var1);
      this.CG.ca(var1.getName());
      if (var1.isLocked()) {
         net.badlion.clientcommon.util.az var2 = new net.badlion.clientcommon.util.az(this.Cf.isActive());
         var2.a(false, LC.b("Re-subscribe to Premium to regain access to these cosmetics"));
         this.enabled = var2;
      } else {
         this.enabled = new net.badlion.clientcommon.util.az(this.Cf.isActive());
      }
   }

   private zt CL() {
      return new zt()
         .bT("cosmetics-menu-cosmetic-bottom-row")
         .d(
            new zu[]{
               (zu)(this.Cf.brq()
                  ? new AY(this.Cf.getModColor()).g(new Cg(this)).bT("cosmetics-menu-cosmetic-color-picker").bJ(true).i(new Cf(this))
                  : new zt().bT("cosmetics-menu-cosmetic-color-picker-fake")),
               this.CA(),
               new zt().bT("cosmetics-menu-cosmetic-color-picker-fake")
            }
         );
   }
}
