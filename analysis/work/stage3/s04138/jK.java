package net.badlion.a;
import mc.*;

public class jK extends yM {
   public jK(Class<? extends yM> var1) {
      zu var2 = new zt()
         .bT("cosmetics-store-menu-root")
         .d(
            new zu[]{
               ((Ab)new Ab().bT("cosmetics-store-menu-main-container"))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("cosmetics-store-menu-header"))
                           .d(
                              new zu[]{
                                 new zt().bT("cosmetics-store-menu-header-left").d(new zu[]{new Fl("center-menu")}),
                                 new zt()
                                    .bT("cosmetics-store-menu-header-center")
                                    .d(
                                       new zu[]{
                                          new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Store")).s(() -> true),
                                          new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Your Cosmetics"))
                                             .f(() -> db.getInstance().fI().d(new jX(var1), true))
                                       }
                                    ),
                                 new zt()
                                    .bT("cosmetics-store-menu-header-right")
                                    .d(
                                       new zu[]{
                                          new EN().bT("cosmetics-store-menu-header-right-search"),
                                          new AB("cosmetics-store-menu-header-right").f(() -> this.close(true))
                                       }
                                    )
                              }
                           ),
                        ((Ab)new Ab().bT("cosmetics-store-menu-sub-header"))
                           .d(new zu[]{new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Featured")).f(() -> {
                              this.close();
                              db.getInstance().fI().f(new jJ(this.zI()));
                           }), new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Cosmetics")).f(() -> {
                              this.close();
                              db.getInstance().fI().f(new jI(this.zI()));
                           }), new IH("cosmetics-store-menu-sub-header-premium", (String)null, LC.b("Premium")).s(() -> true)}),
                        ((Ab)new Ab().bT("cosmetics-store-menu-content-container"))
                           .d(
                              new zu[]{
                                 ((Ae)new Ae(gP.zV).bT("cosmetics-store-menu-content-container-store-promo"))
                                    .bx(true)
                                    .a(Ae.a.BOTH)
                                    .d(
                                       new zu[]{
                                          new zt()
                                             .bT("cosmetics-store-menu-content-container-store-promo-container")
                                             .d(
                                                new zu[]{
                                                   new AO("cosmetics-store-menu-content-container-store-promo", LC.b("View More"))
                                                      .f(
                                                         () -> db.minecraft
                                                            .dI(
                                                               "https://store.badlion.net/category/premium?utm_campaign=PremESCMenu&utm_medium=Client&utm_source=Cosmetic_Menu"
                                                            )
                                                      )
                                                }
                                             )
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
      this.p(var2);
      this.init();
      this.g(var1);
      if (db.minecraft.kA() == null) {
         this.aN(true);
      }

      this.aM(true);
      this.aG(false);
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
