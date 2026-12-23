package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;
import java.util.stream.Collectors;
import net.badlion.clientcommon.main.Launch;
import org.jetbrains.annotations.NotNull;

public class mc extends yM {
   private final boolean EM;
   private boolean cx = false;
   private final Ay<?> EN;
   private EY EO;
   private final List<aCU> EP;

   public mc(yM var1, List<aCU> var2) {
      this.aO(false);
      this.g((Class<? extends yM>)var1.getClass());
      this.aV(true);
      this.aW(true);
      this.EP = var2;
      this.EM = db.getInstance().getWrapper().getPermissions().contains("premiumplus");
      String var3 = this.EM ? LC.b("CLAIM") : LC.b("BUY NOW");
      this.EN = (Ay<?>)new AO(var3).bT("insider-emote-menu-text-button");
      if (this.EM) {
         this.EN.bj(true);
      }

      List var4 = var2.stream()
         .map(var0 -> new EY(var0).bT("premium-cloak-selection-element"))
         .map(var1x -> var1x.f(() -> this.a(var1x)))
         .collect(Collectors.toList());
      String var5 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getDisplayName(2, 2, Locale.ENGLISH);
      String var6 = WY.GOLD + Launch.BADLION_USERNAME + WY.RESET;
      String var7 = "$7.99";
      String var8 = this.EM
         ? LC.b(
            "Hey {0}! Thanks for being awesome and continuing your Premium+ subscription. It means a lot to our team that you are enjoying the product.", var6
         )
         : LC.b("Hey {0}! This cloak is awarded to Premium+ members for subscribing during the month of {1}.", var6, var5);
      String var9 = this.EM
         ? LC.b("You can access this new cloak now directly in the cosmetics menu either on the main menu, or in game.") + "\n" + LC.b("Have an awesome day!")
         : LC.b("Purchase our Premium+ membership for as little as {0}, to unlock this cloak and much more!", var7);
      aCN var10 = new aCN(-16777216);
      aCN var11 = new aCN(0);
      zu var12 = ((Ab)((Ab)new Ab().a(var10)).bT("full-screen-menu-container"))
         .d(
            new zu[]{
               new Ab()
                  .a(JM.anm)
                  .bT("insider-full-screen-menu-container")
                  .d(
                     new zu[]{
                        new EZ(gP.zL, var10, var11, var10, var11)
                           .bT("insider-emote-menu-main-container-text-content")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("insider-emote-menu-main-container-text-content-icon"))
                                    .d(
                                       new zu[]{
                                          new Ah(var5).bT("insider-emote-menu-title-container-month"),
                                          new zD(gP.zM.nz()).bT("insider-emote-menu-title-container-subtitle"),
                                          new zt()
                                             .bT("insider-emote-menu-text-container")
                                             .d(new zu[]{((Ah)new Ah(var8).N(true)).bT("insider-emote-menu-text-content")}),
                                          new zt()
                                             .bT("insider-emote-menu-text-container")
                                             .d(new zu[]{((Ah)new Ah(var9).N(true)).bT("insider-emote-menu-text-content")}),
                                          new zt()
                                             .bT("insider-emote-menu-text-container")
                                             .d(
                                                new zu[]{
                                                   ((Ah)new Ah(
                                                            LC.b(
                                                               "{0}This cosmetic will only be usable if you have an active Premium+ rank.",
                                                               WY.GOLD.toString() + WY.BOLD
                                                            )
                                                         )
                                                         .N(true))
                                                      .bT("insider-emote-menu-text-content")
                                                }
                                             ),
                                          new zt().bT("insider-emote-menu-text-container").d(new zu[]{this.EN.a(new Jc().a(Jd.INFINITE)).f(() -> {
                                             if (this.EM) {
                                                if (this.EO != null) {
                                                   this.b(this.EO);
                                                }
                                             } else {
                                                try {
                                                   db.minecraft
                                                      .dI(
                                                         XR.a(
                                                            "https://store.badlion.net/category/premium",
                                                            "premium-sales",
                                                            "minecraft-client",
                                                            "monthly-cloak-upsell"
                                                         )
                                                      );
                                                } catch (URISyntaxException var2x) {
                                                   db.minecraft.dI("https://store.badlion.net/category/premium");
                                                }
                                             }
                                          })})
                                       }
                                    )
                              }
                           ),
                        new zt()
                           .bT("premium-cloak-menu-right-side")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("premium-cloak-menu-top-buttons"))
                                    .d(
                                       new zu[]{
                                          new zt()
                                             .bT("insider-emote-menu-exit-btn-container")
                                             .d(new zu[]{((AC)new AC("premium-menu-pause-play", gP.xh).f(() -> {
                                                this.cx = !this.cx;
                                                JM.anm.cT(this.cx);
                                             })).i(() -> !this.cx ? gP.xh : gP.xg), new AB("premium-menu-search").f(() -> this.close(true))})
                                       }
                                    ),
                                 new zt()
                                    .bT("insider-cloak-menu-player-preview-container")
                                    .d(
                                       new zu[]{
                                          !this.EM
                                             ? new Ah(LC.b("{0}PURCHASE{1} PREMIUM AND GET ONE OF THESE CLOAKS", WY.GOLD, WY.RESET))
                                                .bT("premium-cloak-menu-upsell-text")
                                             : null
                                       }
                                    )
                                    .l(var4)
                              }
                           )
                     }
                  )
            }
         );
      this.p(var12);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void a(@NotNull EY var1) {
      if (this.EO != null) {
         this.EO.Es();
      }

      if (!var1.equals(this.EO)) {
         var1.Er();
         this.EO = var1;
         this.EN.bj(false);
      } else {
         this.b(var1);
      }
   }

   private void b(@NotNull EY var1) {
      aCU var2 = var1.Eq();
      if (this.EM) {
         db.getInstance()
            .fI()
            .a(
               new qI(
                  var2,
                  var2.getName(),
                  LC.b("Are you sure? You can only claim 1 of the 3 cloaks."),
                  LC.b("No, not sure"),
                  LC.b("Yes, claim cloak"),
                  () -> {
                     this.EO.Es();
                     this.EO = null;
                     this.EN.bj(true);
                  },
                  () -> {
                     db.getInstance().fh().aw(var2);
                     List var2x = this.EP.stream().filter(var1xx -> !Objects.equals(var1xx, var2)).map(var0 -> var0.getName()).collect(Collectors.toList());
                     if (var2x.size() >= 2) {
                        db.getInstance()
                           .fI()
                           .a(
                              new qJ(
                                 LC.b("Exclusive Offer"),
                                 LC.b(
                                    "The other two cloaks ({0} & {1}) are available to you at a Big Discount!{2}Head on over to the store to check the prices.",
                                    var2x.get(0),
                                    var2x.get(1),
                                    "\n"
                                 ),
                                 LC.b("No thanks"),
                                 LC.b("Yes, take me there"),
                                 () -> this.close(true),
                                 () -> {
                                    this.close(false);
                                    db.getInstance().fI().d(new jJ(this.zI()));
                                 }
                              ),
                              true
                           );
                     } else {
                        this.close(true);
                     }
                  }
               ),
               true
            );
      }
   }

   @Override
   public void close(boolean var1) {
      JM.anm.cT(false);
      super.close(var1);
   }
}
