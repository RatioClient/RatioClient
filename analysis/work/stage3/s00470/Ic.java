package net.badlion.a;
import mc.*;

public class Ic extends Id {
   private zu<?> ake;
   protected zu<?> ZW;

   public Ic(BW var1, aAn var2, xa var3) {
      super(var1, var2, var3);
      this.a(new Kc[]{Kc.MOUSE_HOVER});
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      boolean var4 = this.H(var1, var2);
      if (this.ZW != null) {
         this.ZW.bj(!this.akf.isFavorite() && !var4);
         this.ZW.nL();
      }

      if (this.ake != null) {
         this.ake.bj(!var4);
         this.ake.nL();
      }

      return super.d(var1, var2, var3);
   }

   @Override
   protected void Gf() {
      this.bT("lite-skin-element-skin-container").M(236.0F);
      this.d(
         new zu[]{
            new zt()
               .bT("lite-skin-element-title-container")
               .d(
                  new zu[]{
                     this.ake = ((AJ)new AJ(gP.vG, gP.vG, true, this.akj).bj(true)).bT("lite-skin-element-cross-icon"),
                     new Ah(this.akf.getName()).bT("lite-skin-element-title"),
                     this.ZW = ((AJ)((AJ)new AJ(gP.vy, gP.vx, this.akf.isFavorite(), this.aki).bj(true)).bT("lite-skin-element-favorite-icon")).bx(true)
                  }
               ),
            new zt().bT("skin-element-skin-preview-container").d(new zu[]{this.BO}),
            this.akm = new zt().bT("skin-element-bottom-row").d(new zu[]{((AO)new AO(LC.b("Use")).f(() -> {
               db.getInstance().fn().a(No.CLIENT_SKIN_MENU_USE_CLICKED, new Np().Qr());
               this.akk.onClick();
            })).bT("lite-skin-element-skin-btn")})
         }
      );
   }
}
