package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public abstract class kj extends yM {
   private dP Cy;

   // package-private synthetic accessors (present in jar; Vineflower dropped them)
   static void a(kj var0, int var1) {
      var0.al(var1);
   }

   static void a(kj var0, String var1) {
      var0.aF(var1);
   }

   static dP b(kj var0) {
      return var0.Cy;
   }

   static zV a(kj var0) {
      return var0.BX;
   }
   private zV BX;
   private final List<Cj> Cz = new ArrayList<>();
   private int CA;
   private String CB;
   private Fg<?> CC;
   private Fg<?> CD;
   private EN<?> CE;
   private Ae<?> CF;
   private Ah<?> CG;
   private Ck CI;
   private final Set<String> BQ;
   private final aNH type;
   private zt CJ;

   public kj(aNH var1) {
      this.aM(true);
      this.BQ = db.getInstance().fu().hi();
      this.type = var1;
      String var2;
      switch (var1) {
         case EMOTE:
            this.CB = LC.b("Emote");
            var2 = LC.b("Emotes");
            this.Cy = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
            break;
         case SPRAY:
            this.CB = LC.b("Spray");
            var2 = LC.b("Sprays");
            this.Cy = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
            break;
         default:
            return;
      }

      this.Cy.validate();
      String var3 = this.Cy.U(this.CA);
      String var4 = this.Cy.T(var3);
      String var5 = this.aH(var3);
      this.aI(var3);
      Ay var6 = null;
      Ab var7 = (Ab)((Ab)new Ab().bT("abstract-cosmetic-menu-container"))
         .d(
            new zu[]{
               new Aa(),
               new zt()
                  .bT("abstract-cosmetic-menu-main-container")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("abstract-cosmetic-menu-left-container"))
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("abstract-cosmetic-menu-left-title-container")
                                    .d(new zu[]{new Ah(LC.b("Current {0}", this.CB)).bT("abstract-cosmetic-menu-left-title")}),
                                 new CX().bT("abstract-cosmetic-menu-divider"),
                                 new zt()
                                    .bT("abstract-cosmetic-menu-left-icon-keybinds")
                                    .d(
                                       new zu[]{
                                          new zt()
                                             .bT("abstract-cosmetic-menu-current-cosmetic-container")
                                             .d(
                                                new zu[]{
                                                   new zt()
                                                      .bT("abstract-cosmetic-menu-current-cosmetic-icon-container")
                                                      .d(
                                                         new zu[]{
                                                            this.CF = new Ae<Ae<Ae<?>>>(var5).bT("abstract-cosmetic-menu-current-cosmetic-icon").bx(true)
                                                         }
                                                      ),
                                                   this.CG = new Ah<Ah<?>>(var4 != null ? var4 : "").bT("abstract-cosmetic-menu-current-cosmetic-name")
                                                }
                                             ),
                                          this.CJ = new zt()
                                             .bT("abstract-cosmetic-menu-current-cosmetic-manage-container")
                                             .d(
                                                new zu[]{
                                                   ((AO)new AO(LC.b("Remove")).bT("abstract-cosmetic-menu-current-cosmetic-remove-btn")).f(new kk(this)),
                                                   this.CC = new Fg<Fg<?>>(
                                                         "abstract-cosmetic-menu-current-cosmetic-keybind",
                                                         LC.b("{0} Keybind", this.CB),
                                                         this.Cy.R(this.CA),
                                                         this.CB
                                                      )
                                                      .bT("abstract-cosmetic-menu-current-cosmetic-keybind-element"),
                                                   this.Cy.S(this.CA) != null
                                                      ? (
                                                         this.CD = new Fg<Fg<?>>(
                                                               "abstract-cosmetic-menu-current-auto-cosmetic-keybind",
                                                               LC.b("Auto Keybind", this.CB),
                                                               this.Cy.S(this.CA),
                                                               this.CB
                                                            )
                                                            .bT("abstract-cosmetic-menu-current-auto-cosmetic-keybind")
                                                      )
                                                      : null
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("abstract-cosmetic-menu-wheel-container")
                                    .d(new zu[]{this.CI = (Ck)new Ck(false, this.Cy, 3, new kl(this)).bT("abstract-cosmetic-menu-wheel")}),
                                 new zt()
                                    .bT("abstract-cosmetic-menu-buy-container")
                                    .d(
                                       new zu[]{
                                          new AI("abstract-cosmetic-menu-buy", gP.uD, LC.b("Buy {0}", var2)).f(new km(this)),
                                          this.type == aNH.EMOTE
                                             ? (var6 = new AI("abstract-cosmetic-menu-buy", gP.vv, LC.b("Settings")).f(new kn(this)))
                                             : null
                                       }
                                    )
                              }
                           ),
                        new zt()
                           .bT("abstract-cosmetic-menu-right-container")
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("abstract-cosmetic-menu-right-header-container")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Available {0}", var2)).bT("abstract-cosmetic-menu-right-header-title"),
                                          this.CE = new EN<EN<?>>(new ko(this)).bT("abstract-cosmetic-menu-right-header-search")
                                       }
                                    ),
                                 new CX().bT("abstract-cosmetic-menu-divider"),
                                 ((Ab)new Ab().bT("abstract-cosmetic-menu-right-elements-container"))
                                    .y(this.BX = new zV().bT("abstract-cosmetic-menu-right-elements-search-container").n(this.qy())),
                                 new zt()
                                    .bT("abstract-cosmetic-menu-right-footer-container")
                                    .d(
                                       new zu[]{
                                          new Fg("abstract-cosmetic-menu-right-wheel-keybind", LC.b("Wheel Keybind"), this.Cy.iQ(), this.CB)
                                             .bT("abstract-cosmetic-menu-right-wheel-keybind"),
                                          new Fg("abstract-cosmetic-menu-right-emote-menu-keybind", LC.b("{0} Menu Keybind", this.CB), this.Cy.iR(), this.CB)
                                             .bT("abstract-cosmetic-menu-right-emote-menu-keybind")
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
      this.CI
         .CQ()
         .a(net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.VISIBLE, net.badlion.a.zw.d.VISIBLE)
         .y(this.CI.CO().bT("abstract-cosmetic-menu-wheel-navigation"));
      this.CI.m(new kp(this));
      if (this.type == aNH.EMOTE) {
         this.bQ("emote-menu");
         this.a(1, new JW(LC.b("New Emote Settings"), LC.b("We added new options for emotes for you to use"), var6));
      }

      this.p(var7);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.al(this.CA);
      this.a(new yX(zc.CENTER, 100L));
   }

   @Override
   protected void open() {
      super.open();
      if (this.Cy != null) {
         this.Cy.validate();
      }
   }

   private Collection<zV.a> qy() {
      this.Cz.clear();
      List var1 = db.getInstance().eY().bsc().i(this.type);
      ArrayList var2 = new ArrayList();

      for (String var4 : this.Cy.iU()) {
         if (this.aG(var4)) {
            String var5 = this.Cy.T(var4);
            String var6 = this.aH(var4);
            boolean var7 = false;
            if (this.type == aNH.EMOTE) {
               int var8 = db.getInstance().fk().ac(var4);
               Optional var9 = var1.stream().filter(var1x -> ((net.badlion.a.aCU)var1x).bru() == var8).findFirst();
               if (!var9.isPresent()) {
                  continue;
               }

               aCU var10 = (aCU)var9.get();
               var7 = var10.isLocked();
            }

            Cj var13 = new Cj(this.type, var4, var5, var6, this.BQ.contains(var4), () -> this.aF(var4), var2x -> this.aI(var4), var7);
            var13.l(var2x -> {
               if (Boolean.TRUE.equals(var2x)) {
                  this.BQ.add(var4);
               } else {
                  this.BQ.remove(var4);
               }

               this.BX.BN();
               this.BX.n(this.qy());
               this.BX.aK(this.CE.Eg().DU());
               db.getInstance().fB();
            });
            this.Cz.add(var13);
         }
      }

      this.Cz.sort((var0, var1x) -> {
         if (var0.isFavorite() && var1x.isFavorite()) {
            return 0;
         } else if (var0.isFavorite()) {
            return -1;
         } else {
            return var1x.isFavorite() ? 1 : 0;
         }
      });

      for (Cj var12 : this.Cz) {
         var2.add(new zV.a(var12.getName(), var12));
      }

      return var2;
   }

   private void al(int var1) {
      this.CA = var1;
      int var2 = 0;

      for (Ci var4 : this.CI.CP()) {
         var4.setSelected(var2 == var1 % 6);
         var2++;
      }

      String var6 = this.Cy.U(var1);
      String var7 = this.Cy.T(var6);
      String var5 = this.aH(var6);
      this.CG.ca(var7 != null ? var7 : "");
      this.CF.cb(var5);
      this.CC.Ex().e(this.Cy.R(var1));
      this.b(this.Cy.S(var1));
   }

   private void aF(String var1) {
      String var2 = this.Cy.T(var1);
      this.CG.ca(var2);

      for (Cj var4 : this.Cz) {
         var4.setSelected(var4.CM().equals(var1));
      }

      this.Cy.c(this.CA, var1);
      this.b(this.Cy.S(this.CA));
      String var5 = this.aH(var1);
      this.CF.cb(var5);
      Ci var6 = this.CI.CP().get(this.CA % 6);
      var6.Ca().cb(var5);
      var6.Ce().ca(var2);
   }

   public abstract boolean aG(String var1);

   public abstract String aH(String var1);

   public abstract void aI(String var1);

   public abstract String qz();

   private void b(gm var1) {
      if (var1 != null) {
         if (this.CD == null) {
            this.CD = new Fg<Fg<?>>("abstract-cosmetic-menu-current-auto-cosmetic-keybind", LC.b("Auto Keybind", this.CB), this.Cy.S(this.CA), this.CB)
               .bT("abstract-cosmetic-menu-current-auto-cosmetic-keybind");
         }

         if (!this.CJ.getChildren().contains(this.CD)) {
            this.CJ.y(this.CD);
            this.CD.k(this);
            this.CJ.Bl();
         }

         this.CD.Ex().e(var1);
      } else if (this.CD != null) {
         this.CD.rE();
         this.CJ.x(this.CD);
         this.CJ.Bl();
      }
   }
}
