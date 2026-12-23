package net.badlion.a;
import mc.*;

public class DR extends zt implements zV.b {
   private final im adf;
   private final String title;
   private final KV ko;
   private final boolean favorite;
   private final zV BX;
   private String adg;
   private String CU;
   private boolean sz = true;

   public DR(im var1, String var2, KV var3, boolean var4) {
      this.adf = var1;
      this.title = var2;
      this.ko = var3;
      this.favorite = var4;
      this.Bc()
         .bT("friends-menu-friends-container")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("friends-menu-friends-container-header"))
                  .d(
                     new zu[]{
                        new Ah(var2).bT("friends-menu-friends-container-header-title"),
                        ((AJ)new AJ(gP.vu, gP.vt, new DS(this)).bT("friends-menu-friends-container-header-icon")).bx(true)
                     }
                  ),
               this.BX = new zV().bT("friends-menu-friends-search-container")
            }
         );
      this.DF();
   }

   private void DF() {
      this.adg = this.title;
      StringBuilder var1 = new StringBuilder();

      for (aGa var3 : this.ko.LE()) {
         if (this.favorite && var3.isFavorite() || !this.favorite && !var3.isFavorite()) {
            this.BX.a(new zV.a(var3.getUsername(), this.adf.a(var3)));
            var1.append(var3.getUsername());
         }
      }

      this.adg = this.adg + var1.toString();
   }

   private void toggle() {
      this.sz = !this.sz;
      if (!this.sz) {
         this.BX.rE();
         this.x(this.BX);
      } else {
         this.y(this.BX);
         this.BX.k(this.adf);
         if (this.CU != null) {
            this.BX.aK(this.CU);
         } else {
            this.BX.reset();
         }
      }

      this.Bd().Bl();
   }

   public void refresh() {
      this.BX.BN();
      this.DF();
      if (this.sz && this.BX.isRegistered()) {
         for (zu var2 : this.BX.getChildren()) {
            var2.k(this.adf);
         }

         if (this.CU != null) {
            this.BX.aK(this.CU);
         }
      }
   }

   @Override
   public void aK(String var1) {
      if (this.sz) {
         this.BX.aK(var1);
      }

      this.CU = var1;
   }

   @Override
   public void an(boolean var1) {
      super.an(var1);
   }

   @Override
   public String BS() {
      return this.adg;
   }

   @Override
   public void reset() {
      if (this.BX.isRegistered()) {
         this.BX.reset();
      }

      this.CU = null;
   }
}
