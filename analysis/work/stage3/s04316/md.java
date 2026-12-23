package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import net.badlion.clientcommon.emotes.emotes.Emote;

public class md extends yM {
   private final Fc EQ;
   private final List<Ay<?>> ER = new ArrayList<>();
   private Ay<?> ES;
   private boolean cx = false;

   public md(yM var1, List<Integer> var2) {
      this.aO(false);
      this.g((Class<? extends yM>)var1.getClass());
      this.aV(true);
      boolean var3 = db.getInstance().getWrapper().getPermissions().contains("insider");
      gm var4 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().iR();
      String var5 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getDisplayName(2, 2, Locale.ENGLISH);
      String var6 = WY.GOLD + db.minecraft.lT().getUsername() + WY.RESET;
      String var7 = var3
         ? LC.b("Hey {0}! You have unlocked a new set of emotes!", var6)
         : LC.b("Hey {0}! for {1} you can earn a set of 5 emotes every month!", var6, "$3.99");
      String var8 = var3
         ? LC.b("Use them in-game via the emote menu (press {0} in-game to open)", WY.GOLD + var4.getName() + WY.RESET)
         : LC.b("Purchase our Premium rank to earn these rewards and much more!");
      String var9 = var3 ? LC.b("CLAIM ALL") : LC.b("BUY NOW");
      Emote var10 = db.getInstance().fk().Z((Integer)var2.get(0));
      this.EQ = new Fc(var10);
      this.ER.addAll(this.i(var2));
      aCN var11 = new aCN(-16777216);
      aCN var12 = new aCN(0);
      At.a var13 = () -> {
         if (var3) {
            this.close(true);
         } else {
            try {
               db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "monthly-emote-upsell"));
            } catch (URISyntaxException var3x) {
               db.minecraft.dI("https://store.badlion.net/category/premium");
            }
         }
      };
      zu var14 = ((Ab)((Ab)new Ab().a(var11)).bT("full-screen-menu-container"))
         .d(
            new zu[]{
               new Ab()
                  .a(JM.anm)
                  .bT("insider-full-screen-menu-container")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("insider-emote-menu-main-container"))
                           .d(
                              new zu[]{
                                 new EZ(gP.zJ, var11, var12, var11, var12)
                                    .bT("insider-emote-menu-main-container-text-content")
                                    .d(
                                       new zu[]{
                                          ((Ab)new Ab().bT("insider-emote-menu-main-container-text-content-icon"))
                                             .d(
                                                new zu[]{
                                                   new Ah(var5).bT("insider-emote-menu-title-container-month"),
                                                   new zD(gP.zK.nz()).bT("insider-emote-menu-title-container-subtitle-prem"),
                                                   new zt()
                                                      .bT("insider-emote-menu-text-container")
                                                      .d(new zu[]{((Ah)new Ah(var7).N(true)).bT("insider-emote-menu-text-content")}),
                                                   new zt()
                                                      .bT("insider-emote-menu-text-container")
                                                      .d(new zu[]{((Ah)new Ah(var8).N(true)).bT("insider-emote-menu-text-content")}),
                                                   new zt()
                                                      .bT("insider-emote-menu-text-container")
                                                      .d(
                                                         new zu[]{
                                                            ((AO)((AO)new AO(var9).a(new Jc().a(Jd.INFINITE))).bT("insider-emote-menu-text-button")).f(var13)
                                                         }
                                                      )
                                                }
                                             )
                                       }
                                    ),
                                 this.EQ.o(0.33F, 1.0F),
                                 ((Ab)new Ab().bT("insider-emote-menu-bottom-container"))
                                    .d(
                                       new zu[]{
                                          new zt()
                                             .bT("insider-emote-menu-exit-btn-container")
                                             .d(new zu[]{((AC)new AC("premium-menu-pause-play", gP.xh).f(() -> {
                                                this.cx = !this.cx;
                                                JM.anm.cT(this.cx);
                                             })).i(() -> !this.cx ? gP.xh : gP.xg), new AB("premium-menu-search").f(() -> this.close(true))}),
                                          var3
                                             ? new zt()
                                                .c(new String[]{"insider-emote-menu-thank-you-container", "thank-you-padding-emote"})
                                                .d(new zu[]{((Ah)new Ah(LC.b("THANK YOU!")).c(new yZ(1000L, 300L))).bT("insider-emote-menu-thank-you-text")})
                                             : null
                                       }
                                    )
                              }
                           ),
                        ((Ab)new Ab().bT("insider-emote-menu-stripes"))
                           .d(
                              new zu[]{
                                 (zu)((Ab)((Ab)new Ab().L(1.0F)).K(0.15F)).a(new aCN(-14826497)),
                                 (zu)((Ab)((Ab)new Ab().L(1.0F)).K(0.26F)).a(aCN.afV),
                                 (zu)((Ab)((Ab)new Ab().L(1.0F)).K(0.59F)).a(new aCN(-741078))
                              }
                           ),
                        ((Ab)((Ab)new Ab().K(1.0F)).b(new Kg()))
                           .a(JM.ann)
                           .d(new zu[]{((Ab)((Ab)new Ab().a(new aCN(1711276032))).bT("insider-emote-menu-emote-selection-container")).l(this.ER)})
                     }
                  )
            }
         );
      this.a(new yX(zc.CENTER, 400L));
      this.p(var14);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   protected void open() {
      super.open();

      for (Ay var2 : this.ER) {
         var2.AY();
      }
   }

   private void a(Emote var1, Ay<?> var2) {
      this.EQ.e(var1);
      if (this.ES != null) {
         this.ES.bU("insider-emote-menu-emote-selected");
      }

      this.ES = var2;
      if (this.ES != null) {
         this.ES.bT("insider-emote-menu-emote-selected");
      }
   }

   private List<Ay<?>> i(List<Integer> var1) {
      ArrayList var2 = new ArrayList();
      net.badlion.a.ek var3 = db.getInstance().fk();
      dI var4 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
      long var5 = 250L;
      long var7 = 500L;
      Emote var9 = var3.Z((Integer)var1.get(0));

      for (int var11 : var1) {
         Emote var12 = var3.Z(var11);
         if (var12 != null) {
            net.badlion.clientcommon.emotes.emotes.a var13 = var4.U(var12.getKey());
            Ay var14 = (Ay)((Ay)((Ay)new Ay().bE(true).c(new yZ(var5, var7))).bT("insider-emote-menu-icon-btn-container"))
               .d(new zu[]{new Ae(var13.kr()).bT("insider-emote-menu-icon-btn-icon"), new Ah(var12.getTitle()).bT("insider-emote-menu-icon-btn-text")});
            var14.f(() -> this.a(var12, var14));
            var2.add(var14);
         }
      }

      this.ES = var2.isEmpty() ? null : (Ay)var2.get(0);
      this.a(var9, this.ES);
      return var2;
   }

   @Override
   public void close(boolean var1) {
      JM.anm.cT(false);
      super.close(var1);
   }
}
