package net.badlion.a;
import mc.*;

public class yq extends qH {
   private final Ae SX;
   private final Ah SY;
   private final Ah SZ;
   private final Fj Ta;
   private boolean Tb = false;

   public yq(yM var1) {
      super(false);
      this.b(var1);
      this.aM(true);
      zu var2 = new zt()
         .bT("blc4-optimise-fps-popup-container")
         .d(
            new zu[]{
               new zt()
                  .bT("blc4-optimise-fps-popup-image-wrapper")
                  .d(
                     new zu[]{
                        this.SX = (Ae)((Ae)new Ae(gP.uP).bx(true).a(Ae.a.VERTICAL).bT("blc4-optimise-fps-popup-image"))
                           .d(
                              new zu[]{
                                 new Ae(gP.uA).bx(true).a(Ae.a.VERTICAL).bT("blc4-optimise-fps-popup-blc-icon"),
                                 this.SY = (Ah)new Ah(LC.b("Awesome, we are now making the")).bT("blc4-optimise-fps-popup-text"),
                                 this.SZ = (Ah)new Ah(LC.b("required update to your settings")).bT("blc4-optimise-fps-popup-text"),
                                 this.Ta = (Fj)new Fj().bT("blc4-optimise-fps-popup-loading-bar")
                              }
                           )
                     }
                  )
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.zc();
   }

   private void zc() {
      dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      long var2 = 1000L;
      db.jp.b(() -> {
         if (db.iV.isPresent()) {
            db.iV.get().Wi();
         }

         var1.getFpsBoost().setValue(true);
         var1.getWorldOptimization().setValue(true);
         var1.getTileEntityBatching().setValue(true);
         var1.getAdvancedFpsBoost().setValue(true);
         var1.getGpuFencingThreshold().setValue(1.0);
         var1.getOptimizedEntityMovement().setValue(true);
         var1.getSmoothLightning().setValue(true);
         var1.setOcclusionCulling(dF.f.PERFORMANCE);
         var1.setChunkLoadingSpeed(dF.b.PERFORMANCE);
         this.Ta.aG(0.33F);
      }, var2);
      var2 += 2000L;
      db.jp.b(() -> {
         var1.getDisablePortalTextures().setValue(true);
         this.Ta.aG(0.67F);
      }, var2);
      var2 += 1200L;
      db.jp.b(() -> {
         this.Ta.aG(1.0F);
         this.SY.ca(LC.b("All done! Enjoy your optimized"));
         this.SY.oA();
         this.SZ.ca(LC.b("gaming experience."));
         this.SZ.oA();
         this.SX.Bl();
      }, var2);
      var2 += 2000L;
      db.jp.b(() -> {
         this.Tb = true;
         this.close(true);
      }, var2);
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
   }
}
