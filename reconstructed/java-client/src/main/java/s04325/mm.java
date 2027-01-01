package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.main.Launch;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mm extends mk {
   private static final Logger LOGGER = LogManager.getLogger(mk.class);
   private static int Fq = 0;
   private final Gw<?> Fr;
   private final zt Fs;
   private final List<String> Ft = new ArrayList<>();
   private boolean loaded = false;

   public mm(String var1, ml var2) {
      super(var1, true, null, false, var2);
      this.EY.bT("quicklaunch-loading-menu-main");
      this.Fr = new Gw<Gw<Gw<Gw<?>>>>();
      this.EY
         .a(
            1,
            new zt()
               .bT("quicklaunch-loading-advert-container-container")
               .d(
                  new zu[]{
                     new zt()
                        .bT("quicklaunch-loading-advert-container")
                        .d(
                           new zu[]{
                              this.Fr.bT("quicklaunch-loading-advert-image-container").cp(true).j(() -> {
                                 try {
                                    int var1x = this.Fr.getIndex();
                                    String var2x = this.Ft.get(var1x);
                                    if (var2x != null && !var2x.isEmpty()) {
                                       db.minecraft.dI(var2x);
                                    }
                                 } catch (Exception var3) {
                                    LOGGER.catching(var3);
                                 }
                              }),
                              this.Fs = new zt().bT("quicklaunch-loading-advert-image-list-container")
                           }
                        )
                  }
               )
         );
      this.rD();
      this.Fr.setIndex(Fq);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      this.rD();
   }

   private zu<?>[] rC() {
      ArrayList<zu> var1 = new ArrayList<>();
      int var2 = 0;

      for (ye var4 : yk.imagePanels.mainImagePanels) {
         if (!var4.yR()) {
            int var5 = var2;
            var1.add(
               new zt()
                  .bT("quicklaunch-loading-advert-image-list-container-elm-wrapper")
                  .d(
                     new zu[]{
                        ((AM)((AM)new AM("lite-advertisement-popup").bT("quicklaunch-loading-advert-image-list-container-elm"))
                              .j(() -> var5 == this.Fr.getIndex())
                              .f(() -> {
                                 this.Fr.setIndex(var5);
                                 Fq = var5;
                              }))
                           .d(new zu[]{new Ae(var4.getTextureKey().nz()).bT("lite-advertisement-popup-image-sub-image-icon")})
                     }
                  )
            );
            var2++;
         }
      }

      while (var2 < 4) {
         var1.add(new zt().bT("quicklaunch-loading-advert-image-list-container-elm-wrapper"));
         var2++;
      }

      return var1.toArray(new zu[0]);
   }

   private void rD() {
      if (!this.loaded && yk.imagePanels != null) {
         this.loaded = true;
         yc.ym();

         try {
            int var1 = 0;

            for (ye var3 : yk.imagePanels.mainImagePanels) {
               if (!var3.yR() && var1++ < 4) {
                  var3.aB(false);
                  if (var3.getTextureKey() != null) {
                     this.Fr.cx(var3.getTextureKey().nz());
                     this.Ft.add(var3.bC("quicklaunchloadingmenu"));
                  }
               }
            }
         } catch (Exception var4) {
            LOGGER.warn(var4);
         }

         this.Fs.d(this.rC());
         this.EY.Bl();
      }
   }

   @Override
   public void finish() {
      super.finish();
      if (this.Fp == ml.MULTIPLAYER_JOIN || this.Fp == ml.SINGLEPLAYER_JOIN) {
         Launch.showQuicklaunchLoadingScreen = false;
         yk var1 = yk.imagePanels;
         if (var1 == null) {
            return;
         }

         for (ye var3 : var1.mainImagePanels) {
            if (!var3.yR()) {
               var3.yN();
            }
         }
      }
   }

}
