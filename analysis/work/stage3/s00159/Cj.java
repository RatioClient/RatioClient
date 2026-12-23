package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.emotes.emotes.Emote;

public class Cj extends Ay<Cj> {
   private final String aao;
   private final String name;
   private boolean favorite;
   private net.badlion.clientcommon.util.cx<Boolean> aap;
   private AJ<?> aaq;
   private final dI emoteSettings;

   public Cj(aNH var1, String var2, String var3, String var4, boolean var5, At.a var6, adM<Void> var7, boolean var8) {
      this.aao = var2;
      this.name = var3;
      this.favorite = var5;
      this.emoteSettings = db.getInstance().getActiveModProfile().getEmoteSettings();
      Emote var9 = null;
      if (var1 == aNH.EMOTE) {
         var9 = db.getInstance().fk().ad(var2);
      }

      Emote var10 = var9;
      this.bT("abstract-cosmetic-menu-emote-list-element-container")
         .f(var6)
         .d(
            new zu[]{
               new zt()
                  .bT("abstract-cosmetic-menu-emote-list-element-header-container")
                  .d(
                     new zu[]{
                        ((AJ)new AJ(gP.vy, gP.vx, this.favorite, () -> {
                           this.favorite = !this.favorite;
                           if (this.aap != null) {
                              this.aap.update(this.favorite);
                           }
                        }).bT("abstract-cosmetic-menu-emote-list-element-favorite")).bx(true),
                        var1 == aNH.EMOTE && var10 != null ? (this.aaq = new AJ<AJ<AJ<AJ<?>>>>(gP.vF, gP.vF, this.emoteSettings.W(var10.id), () -> {
                           if (this.emoteSettings.W(var10.id)) {
                              this.emoteSettings.Y(var10.id);
                              this.aaq.bU("tab-active");
                           } else {
                              this.emoteSettings.X(var10.id);
                              this.aaq.bT("tab-active");
                           }

                           II var2x = (II)this.aaq.getChildren().get(0);
                           var2x.cA(this.c(var10));
                           db.getInstance().getModProfileManager().aoe();
                        }).bT("abstract-cosmetic-menu-emote-list-element-repeat").bx(true).y(new II(this.c(var10)).a(IJ.a.DOWN))) : null,
                        var1 == aNH.EMOTE && var10 != null && var8
                           ? ((Ae)new Ae(gP.zF).bT("abstract-cosmetic-menu-emote-list-element-locked"))
                              .bx(true)
                              .y(new II(LC.b("Locked to Premium Users")).a(IJ.a.DOWN))
                           : null
                     }
                  ),
               new zt()
                  .bT("abstract-cosmetic-menu-emote-list-element-image-container")
                  .d(new zu[]{((Ae)new Ae(var4).bT("abstract-cosmetic-menu-emote-list-element-image")).d(var7)}),
               new zt().bT("abstract-cosmetic-menu-emote-list-footer-container").d(new zu[]{new Ah(var3).bT("abstract-cosmetic-menu-emote-list-element-name")})
            }
         );
      if (var10 != null && this.emoteSettings.W(var10.id)) {
         this.aaq.bT("tab-active");
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3 && this.aaq != null) {
         this.Yl = this.aaq.H(var1, var2);
         return false;
      } else {
         return super.d(var1, var2, false);
      }
   }

   public String c(Emote var1) {
      return this.emoteSettings.W(var1.id) ? LC.b("Disable Infinite Emote", var1.title) : LC.b("Enable Infinite Emote", var1.title);
   }

   public String CM() {
      return this.aao;
   }

   public String getName() {
      return this.name;
   }

   public boolean isFavorite() {
      return this.favorite;
   }

   public void setSelected(boolean var1) {
      if (var1) {
         this.bT("transparent-select-button-selected");
      } else {
         this.bU("transparent-select-button-selected");
      }
   }

   public void l(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.aap = var1;
   }
}
