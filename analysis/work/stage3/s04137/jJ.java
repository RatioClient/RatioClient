package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.stream.Collectors;

public class jJ extends yM {
   private zN<?> Ca;

   public jJ(Class<? extends yM> var1) {
      yk.za().ifPresent(var0 -> var0.aB(true));
      List var2 = db.getInstance().eY().bsi().buK().stream().filter(var0 -> var0.brv().getCategory() != aNG.OTHER).collect(Collectors.toList());
      String var3 = "https://store.badlion.net/";
      zu var4 = new zt()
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
                                    .d(new zu[]{((EN)new EN().bT("cosmetics-store-menu-header-right-search")).B(var1x -> {
                                       if (this.Ca != null) {
                                          this.Ca.aK(var1x);
                                       }
                                    }), new AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})
                              }
                           ),
                        ((Ab)new Ab().bT("cosmetics-store-menu-sub-header"))
                           .d(
                              new zu[]{
                                 new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Featured")).s(() -> true),
                                 new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Cosmetics")).f(() -> {
                                    this.close();
                                    db.getInstance().fI().f(new jI(this.zI()));
                                 }),
                                 new IH("cosmetics-store-menu-sub-header-premium", (String)null, LC.b("Premium")).f(() -> {
                                    this.close();
                                    db.getInstance().fI().f(new jK(this.zI()));
                                 })
                              }
                           ),
                        ((Ab)new Ab().bT("cosmetics-store-menu-content-container"))
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("cosmetics-store-menu-content-container-left")
                                    .d(
                                       new zu[]{
                                          ((AC)new AC("cosmetics-store-menu-content-container-left-image", yk.za().map(ye::getTextureKey).orElse(null))
                                                .f(() -> {
                                                   try {
                                                      db.minecraft.dI(XR.a(var3, "store", "minecraft", "mainpromo"));
                                                   } catch (URISyntaxException var2x) {
                                                      db.minecraft.dI(var3);
                                                   }
                                                }))
                                             .b(Ae.a.BOTH),
                                          ((Ab)new Ab().bT("cosmetics-store-menu-content-container-left-hot"))
                                             .d(
                                                new zu[]{
                                                   new Ah(LC.b("What's Hot!")).bT("cosmetics-store-menu-content-container-left-hot-title"),
                                                   new Ah(LC.b("12d 10h 30m")).bT("cosmetics-store-menu-content-container-left-hot-time"),
                                                   ((Ab)new Ab().bT("cosmetics-store-menu-content-container-left-hot-content")).l(this.ql())
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("cosmetics-store-menu-content-container-right")
                                    .d(
                                       new zu[]{
                                          this.Ca = new zN<zN<?>>(30, 4, var2, var1x -> this.a(var1x, false))
                                             .b((var0, var1x) -> var0.getName().toLowerCase(Locale.ROOT).contains(var1x.toLowerCase(Locale.ROOT)))
                                             .bT("cosmetics-store-menu-content-container-right-content"),
                                          new zt()
                                             .bT("cosmetics-store-menu-content-container-right-bottom")
                                             .d(new zu[]{new AO("cosmetics-store-menu-content-container-right", LC.b("View More")).f(() -> {
                                                try {
                                                   db.minecraft.dI(XR.a(var3, "store", "minecraft", "viewmore"));
                                                } catch (URISyntaxException var2x) {
                                                   db.minecraft.dI(var3);
                                                }
                                             })})
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
      this.p(var4);
      this.init();
      this.g(var1);
      this.aO(false);
      if (db.minecraft.kA() == null) {
         this.aN(true);
      }

      this.aM(true);
      this.aG(false);
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private List<zu<?>> ql() {
      return db.getInstance()
         .eY()
         .bsi()
         .buK()
         .stream()
         .filter(var0 -> Objects.nonNull(var0.brw()))
         .filter(var0 -> var0.brw().has("hot_cosmetic"))
         .filter(var0 -> var0.brw().get("hot_cosmetic").getAsBoolean())
         .map(var1 -> this.a(var1, true))
         .collect(Collectors.toList());
   }

   private zu<?> a(aCU var1, boolean var2) {
      return ((Ab)new Ab().bT("cosmetics-store-menu-element" + (var2 ? "-featured" : "")))
         .d(
            new zu[]{
               new zt()
                  .bT("cosmetics-store-menu-element-header")
                  .d(
                     new zu[]{
                        ((zu)(var1.brq() ? new AY(var1.getModColor()).bJ(true) : new zt())).bT("cosmetics-store-menu-element-header-color"),
                        new Ah(var1.getName()).bT("cosmetics-store-menu-element-header-title"),
                        new zt().bT("cosmetics-store-menu-element-header-btn")
                     }
                  ),
               new Bx(var1).bT("cosmetics-store-menu-element-preview"),
               new zt()
                  .bT("cosmetics-store-menu-element-footer")
                  .d(
                     new zu[]{
                        ((Ay)new Ay().bT("cosmetics-store-menu-element-footer-button"))
                           .f(() -> this.b(var1, var2))
                           .d(
                              new zu[]{
                                 var1.brC() != 0
                                    ? new Ah("§m$" + String.format(Locale.ROOT, "%.2f", var1.brC() / 100.0))
                                       .bT("cosmetics-store-menu-element-footer-discount-price")
                                    : null,
                                 new Ah("$" + String.format(Locale.ROOT, "%.2f", var1.brB() / 100.0)).bT("cosmetics-store-menu-element-footer-price")
                              }
                           )
                     }
                  )
            }
         );
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      yk.za().ifPresent(ye::yN);
   }

   private void b(aCU var1, boolean var2) {
      try {
         db.minecraft.dI(XR.a("https://store.badlion.net/product/" + var1.brA(), "store", "minecraft", var2 ? "whatshot" : "featured"));
      } catch (URISyntaxException var4) {
         db.minecraft.dI("https://store.badlion.net/product/" + var1.brA());
      }
   }
}
