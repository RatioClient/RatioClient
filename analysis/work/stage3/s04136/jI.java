package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class jI extends yM {
   private aNG category = aNG.OTHER;
   private zV BX;
   private EN<?> BY;
   private BW BZ;
   private aCU BN;

   public jI(Class<? extends yM> var1) {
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
                                    .d(new zu[]{this.BY = ((EN)new EN().bT("cosmetics-store-menu-header-right-search")).B(var1x -> {
                                       if (this.BX != null) {
                                          this.BX.aK(var1x);
                                       }
                                    }), new AB("cosmetics-store-menu-header-right").f(() -> this.close(true))})
                              }
                           ),
                        ((Ab)new Ab().bT("cosmetics-store-menu-sub-header"))
                           .d(
                              new zu[]{
                                 new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Featured")).f(() -> {
                                    this.close();
                                    db.getInstance().fI().f(new jJ(this.zI()));
                                 }),
                                 new IH("cosmetics-store-menu-sub-header", (String)null, LC.b("Cosmetics")).s(() -> true),
                                 new IH("cosmetics-store-menu-sub-header-premium", (String)null, LC.b("Premium")).f(() -> {
                                    this.close();
                                    db.getInstance().fI().f(new jK(this.zI()));
                                 })
                              }
                           ),
                        ((Ab)new Ab().bT("cosmetics-store-menu-content-container"))
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("cosmetics-store-menu-content-container-cosmetic-selector")).l(this.qg()),
                                 this.BX = new zV().bT("cosmetics-store-menu-content-container-cosmetic-search").n(this.qh()),
                                 ((Ab)new Ab().bT("cosmetics-store-menu-content-container-player-viewer-container"))
                                    .d(new zu[]{this.BZ = new BW().bT("cosmetics-store-menu-content-container-player-viewer")})
                              }
                           )
                     }
                  )
            }
         );
      this.p(var2);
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

   @Override
   public void tick() {
      super.tick();
      ArrayList var1 = new ArrayList();
      if (this.BN != null) {
         var1.add(this.BN);
      }

      net.badlion.clientcommon.type.cosmetics.response.a var2 = db.getInstance().eY().bsc();
      if (var2 != null) {
         for (aCU var4 : var2.bwP().buE()) {
            if (this.BN == null || this.BN.brv() != var4.brv()) {
               var1.add(var4);
            }
         }
      }

      this.BZ.o(var1);
   }

   private List<zu<?>> qg() {
      Set var1 = db.getInstance().eY().bsi().buK().stream().map(var0 -> var0.brv().getCategory()).collect(Collectors.toSet());
      ArrayList var2 = new ArrayList();

      for (aNG var6 : aNG.values()) {
         if (var6 == aNG.OTHER || var1.contains(var6)) {
            IH var7 = new IH("new-cosmetics-menu-category-tab", this.c(var6), aDc.i(var6));
            var2.add(var7.s(() -> this.category.equals(var6)).f(() -> {
               this.category = var6;
               this.BX.BN();
               this.BX.n(this.qh());
               this.BX.aK(this.BY.Eg().DU());
            }));
            if (var6 == aNG.OTHER) {
               var7.bT("new-cosmetics-menu-category-tab-centered");
            }
         }
      }

      return var2;
   }

   private List<zV.a> qh() {
      List var1 = db.getInstance().eY().bsi().buK();
      if (Objects.requireNonNull(this.category) == aNG.OTHER) {
         ArrayList var2 = new ArrayList();

         for (aNG var6 : aNG.values()) {
            if (var6 != aNG.OTHER && var6 != aNG.NAMETAG_ICONS) {
               List var7 = var1.stream().filter(var1x -> var1x.brv().getCategory().equals(var6)).collect(Collectors.toList());
               if (!var7.isEmpty()) {
                  var2.add(this.d(var6));
                  var7.stream().map(this::e).forEach(var2::add);
               }
            }
         }

         return var2;
      } else {
         return var1.stream().filter(var1x -> var1x.brv().getCategory().equals(this.category)).map(this::e).collect(Collectors.toList());
      }
   }

   private zV.a d(aNG var1) {
      zu var2 = new zt()
         .bT("cosmetics-store-menu-category-separator")
         .d(
            new zu[]{
               new Ab().bT("cosmetics-store-menu-category-separator-line"),
               new Ah(aDc.i(var1)).bT("cosmetics-store-menu-category-separator-text"),
               new Ab().bT("cosmetics-store-menu-category-separator-line")
            }
         );
      return new zV.a("", var2, var1.name(), true);
   }

   private zV.a e(aCU var1) {
      return new zV.a(var1.getName(), this.f(var1), var1.brv().getCategory().name());
   }

   private zu<?> f(aCU var1) {
      boolean var2 = net.badlion.clientcommon.cef.b.gE() && MG.dh("in-game-purchase");
      return ((AM)((AM)new AM().j(() -> Objects.equals(this.BN, var1)).f(() -> this.BN = var1)).bT("cosmetics-store-menu-element-cosmetics"))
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
                  .bT("cosmetics-store-menu-element-footer" + (var2 ? "-large" : ""))
                  .y(
                     var2
                        ? ((Ay)new Ay().bT("cosmetics-store-menu-element-footer-button"))
                           .f(() -> db.getInstance().fI().a(new jd(var1.brA()), true))
                           .d(new zu[]{new Ah(LC.b("Buy Now")).bT("cosmetics-store-menu-element-footer-price")})
                        : null
                  )
                  .d(
                     new zu[]{
                        ((Ay)new Ay().bT("cosmetics-store-menu-element-footer-button"))
                           .f(() -> this.g(var1))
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

   private String c(aNG var1) {
      if (var1 == aNG.OTHER) {
         return null;
      } else {
         String var2 = "cosmetics-category-icon-" + var1.getIconName();
         if (!db.jl.md(var2)) {
            db.jl.ad(var2, "blc/textures/slideout/cosmetics/" + var1.getIconName() + ".png");
         }

         return var2;
      }
   }

   private void g(aCU var1) {
      try {
         db.minecraft.dI(XR.a("https://store.badlion.net/product/" + var1.brA(), "store", "minecraft", "cosmetics"));
      } catch (URISyntaxException var3) {
         db.minecraft.dI("https://store.badlion.net/product/" + var1.brA());
      }
   }
}
