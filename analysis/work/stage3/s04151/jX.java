package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class jX extends yM {
   private aNG BL = aNG.OTHER;
   private final zN<aCU> BJ;
   private final EN<?> BI;
   private final BW BZ;
   private aCU BN;

   public jX(Class<? extends yM> var1) {
      OP.aEk = true;
      this.BJ = new zN<>(50, 4, this.pU(), var1x -> new BK(var1x).f(() -> this.BN = var1x))
         .b((var0, var1x) -> var0.getName().toLowerCase(Locale.ROOT).contains(var1x.toLowerCase(Locale.ROOT)));
      this.BI = new EN(this.BJ::aK);
      this.BZ = new BW(-0.4F, true).bT("cosmetics-menu-player-preview");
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
                                          new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Store"))
                                             .f(() -> db.getInstance().fI().d(new jJ(var1), true)),
                                          new IH("cosmetics-store-menu-header-center", (String)null, LC.b("Your Cosmetics")).s(() -> true)
                                       }
                                    ),
                                 new zt()
                                    .bT("cosmetics-store-menu-header-right")
                                    .d(
                                       new zu[]{
                                          this.BI.bT("cosmetics-store-menu-header-right-search"),
                                          new AB("cosmetics-store-menu-header-right").f(() -> this.close(true))
                                       }
                                    )
                              }
                           ),
                        ((Ab)new Ab().bT("cosmetics-store-menu-content-container"))
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("new-cosmetics-menu-left-container")).l(this.qs()),
                                 ((Ab)new Ab().bT("new-cosmetics-menu-middle-container")).d(new zu[]{this.BJ.bT("new-cosmetics-menu-cosmetics-container")}),
                                 ((Ab)new Ab().bT("new-cosmetics-menu-right-container")).d(new zu[]{this.BZ})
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

   @Override
   protected void open() {
      super.open();
      qt();
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      OP.aEk = false;
      db.getInstance().eY().bsg();
   }

   @Override
   public void render() {
      super.render();
      db.getInstance().eY().bsh().G(8.0F, 3.0F);
   }

   private void pS() {
      this.BJ.m(this.pU());
      this.BI.Eg().cf("");
      this.BN = null;
   }

   private List<aCU> pU() {
      aCX var1 = db.getInstance().eY();
      net.badlion.clientcommon.type.cosmetics.response.a var2 = var1.bsc();
      if (var2 == null) {
         return Collections.emptyList();
      } else {
         List var3 = var2.buK();
         if (var3 == null) {
            return Collections.emptyList();
         } else {
            ArrayList var4 = new ArrayList(var3);
            if (this.BL == aNG.PREMIUM) {
               var4.removeIf(
                  var0 -> {
                     aDa var1x = var0.brR();
                     return var0.getName() == null
                        || var1x != aDa.PREMIUM && var1x != aDa.PREMIUM_PLUS && var1x != aDa.COSMETIC_ROTATION
                        || var0.isLocked() && var0.brQ();
                  }
               );
            } else {
               var4.removeIf(
                  var1x -> var1x.getName() == null
                     || var1x.isLocked() && var1x.brQ()
                     || var1x.brv().getCategory() == aNG.OTHER
                     || this.BL != aNG.OTHER && var1x.brv().getCategory() != this.BL
               );
            }

            var4.sort((var0, var1x) -> Boolean.compare(var1x.isActive(), var0.isActive()));
            return var4;
         }
      }
   }

   private List<zu<?>> qs() {
      ArrayList var1 = new ArrayList();

      for (aNG var5 : aNG.values()) {
         IH var6 = ((IH)new IH("new-cosmetics-menu-category-tab", this.c(var5), aDc.i(var5)).f(() -> {
            if (this.BL != var5) {
               this.BL = var5;
               this.pS();
            }
         })).s(() -> this.BL == var5);
         if (var5 == aNG.OTHER) {
            var6.bT("new-cosmetics-menu-category-tab-centered");
         }

         var1.add(var6);
      }

      return var1;
   }

   private String c(aNG var1) {
      if (var1 == aNG.OTHER) {
         return null;
      } else {
         String var2 = var1.getIconName();
         String var3 = "cosmetics-category-icon-" + var2;
         if (!db.jl.md(var3)) {
            db.jl.ad(var3, "blc/textures/slideout/cosmetics/" + var1.getIconName() + ".png");
         }

         return var3;
      }
   }

   private static void qt() {
      Lt var0 = db.getInstance().fn();
      var0.a(No.CLIENT_COSMETIC_MENU_OPEN, new JsonObject());
   }
}
