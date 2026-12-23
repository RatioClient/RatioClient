package net.badlion.a;
import mc.*;

public class Fa extends zu<Fa> {
   private final zu<?> afu;
   private final zu<?> AG;
   private boolean afv;

   public Fa(boolean var1) {
      this.c(Kc.RENDER);
      this.afv = var1;
      this.afu = ((Ab)((Ab)new Ab().bT("theme-manager-insider-overlay")).aH(1))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("theme-manager-insider-overlay-box"))
                  .d(
                     new zu[]{
                        new Ah(LC.b("Upgrade to Premium and create your own custom themes!")).bT("theme-manager-insider-overlay-text"),
                        new AI("theme-manager-insider-overlay-button", gP.zJ, LC.b("Purchase Premium")).f(new Fb(this))
                     }
                  )
            }
         );
      this.d(
         new zu[]{
            this.afv ? this.afu : null,
            this.AG = new zt().bT(db.eX() ? "theme-manager-lite-left-container-scrollable" : "theme-manager-left-container-scrollable")
         }
      );
   }

   @Override
   public void a(IR var1) {
      if (this.afv && !this.afu.isRegistered()) {
         this.y(this.afu);
         this.afu.k(this.Hv);
         this.AG.b(Kc.RENDER);
         this.AG.AU();
         this.Bl();
      } else if (!this.afv && this.afu.isRegistered()) {
         this.x(this.afu);
         this.afu.rE();
         this.AG.AV();
         this.AG.AU();
         this.Bl();
      }

      super.a(var1);
   }

   public void cj(boolean var1) {
      this.afv = var1;
   }

   public zu<?> Et() {
      return this.AG;
   }

   public Fa e(zu<?>... var1) {
      this.AG.d(var1);
      return this;
   }
}
