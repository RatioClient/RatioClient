package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public abstract class lW extends yM {
   private BW BO;
   private aCU EG;

   public Ab<?> rd() {
      boolean var1 = db.getInstance().fh().bxS();
      boolean var2 = this instanceof ma;
      gN var3;
      if (var1) {
         var3 = var2 ? gP.zP : gP.zQ;
      } else {
         var3 = var2 ? gP.zN : gP.zO;
      }

      String var4 = var2 ? "lite-" : "";
      At.a var5 = () -> {
         try {
            db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "prem-menu-ad-normal"));
         } catch (URISyntaxException var1x) {
            db.minecraft.dI("https://store.badlion.net/category/premium");
         }
      };
      At.a var6 = () -> {
         try {
            db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", "prem-menu-ad-premplus"));
         } catch (URISyntaxException var1x) {
            db.minecraft.dI("https://store.badlion.net/category/premium");
         }
      };
      return new Ab<Ab<Ab<?>>>()
         .bT("preview-insider-menu-container-search")
         .d(
            new zu[]{
               new zD(var3.nz())
                  .aH(1)
                  .bT("preview-insider-player-wrapper")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("insider-button-container"))
                           .d(
                              new zu[]{
                                 new zt().bT(var4 + "preview-insider-anchor"), ((AO)new AO(LC.b("GET PREMIUM")).f(var5)).bT(var4 + "preview-insider-buy-btn")
                              }
                           ),
                        ((Ab)new Ab().bT("insider-button-container"))
                           .d(
                              new zu[]{
                                 new zt().bT(var4 + "preview-insider-anchor"), ((AO)new AO(LC.b("GET PREMIUM+")).f(var6)).bT(var4 + "preview-insider-buy-btn")
                              }
                           )
                     }
                  )
            }
         );
   }

   private List<zu<?>> re() {
      List var1 = db.getInstance().eY().bsc().buK();
      ArrayList var2 = new ArrayList();

      for (aCU var4 : var1) {
         if (var4.brv() != aNH.EMOTE && var4.brM()) {
            var2.add(var4);
         }
      }

      ArrayList var6 = new ArrayList();

      for (aCU var5 : var2) {
         var6.add(
            ((AM)((AM)((AM)new AM().f(() -> {
                  this.BO.o(Collections.singletonList(var5));
                  this.EG = var5;
               })).j(() -> var5.equals(this.EG)).aH(2)).bT("preview-insider-cosmetic-preview-container"))
               .d(
                  new zu[]{
                     ((Ab)new Ab().bT("preview-insider-cosmetic-preview-header"))
                        .d(
                           new zu[]{
                              ((Ae)new Ae(gP.zL).bT("preview-insider-cosmetic-preview-header-icon"))
                                 .d(new zu[]{new II(LC.b("Included with Premium+")).a(IJ.a.MOUSE_BOTTOM)})
                           }
                        ),
                     new Bx(var5).bT("preview-insider-cosmetic-preview"),
                     new zz()
                        .bT("preview-insider-cosmetic-preview-text-container")
                        .aH(1)
                        .d(new zu[]{((Ah)new Ah(var5.getName()).bT("preview-insider-cosmetic-preview-text")).aH(2)})
                  }
               )
         );
      }

      return var6;
   }

   protected Es<?> rf() {
      return new EA();
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Premium Preview").Qr());
   }
}
