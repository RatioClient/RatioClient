package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

public class Gi extends Gj {
   private final Ah<?> ahx;

   public Gi(pJ var1, aBK var2, VJ var3) {
      super(var1, var2, var3);
      this.d(
         new zu[]{
            new zt()
               .bT("multiplayer-menu-server-listing-bac-server-info")
               .d(
                  new zu[]{
                     this.ahB = new Ae<Ae<?>>(this.Kl.adf()).bT("multiplayer-menu-server-listing-bac-server-icon"),
                     new zt()
                        .bT("multiplayer-menu-server-listing-bac-server-info-side")
                        .d(
                           new zu[]{
                              new zt()
                                 .bT("multiplayer-menu-server-listing-bac-server-info-players")
                                 .d(
                                    new zu[]{
                                       this.ahC = new Gn("", "").bT("multiplayer-menu-server-listing-bac-server-info-count"),
                                       this.ahx = new Ah<Ah<?>>(String.valueOf(this.Kl.adl())).bT("multiplayer-menu-server-listing-bac-server-info-bac-count"),
                                       ((Ae)new Ae(gP.wQ).bT("multiplayer-menu-server-listing-bac-server-info-bac-icon"))
                                          .bx(true)
                                          .d(new zu[]{new II("Badlion Anti-Cheat").a(IJ.a.DOWN)})
                                    }
                                 ),
                              this.ahD = new Ah<Ah<?>>("").bT("multiplayer-menu-server-listing-bac-server-description")
                           }
                        )
                  }
               )
         }
      );
   }

   @Override
   protected boolean isFavorite() {
      return db.getInstance().fu().K(this.Kl.getServerName());
   }

   @Override
   protected At.a ES() {
      return () -> {
         db.getInstance().fu().L(this.Kl.getServerName());
         db.getInstance().fB();
         this.ahy.vs();
      };
   }

   @Override
   public void tick() {
      if (!this.ahH && !this.Kl.adi() && this.Kl.adj() != -3L) {
         this.ahA.a(this.Kl.adj(), this.Kl.getVersion());
         String var1;
         if (this.Kl.getVersion() == db.minecraft.getProtocolVersion()) {
            var1 = "§2";
            if (this.Kl.adg() != null) {
               if (this.Kl.adg().contains("/")) {
                  var1 = var1 + this.Kl.adg().split("/")[0];
               } else {
                  var1 = var1 + this.Kl.adg();
               }

               var1 = var1 + " §f" + LC.b("Players Online");
            }
         } else {
            var1 = "§4" + LC.b("Requires Version {0}", this.Kl.ade());
         }

         if (!this.ahC.BL().startsWith(var1)) {
            this.ahC.bw(var1.length() > this.ahC.BM());
            this.ahC.bX(var1);
            this.ahC.BK();
            if (this.ahy != null) {
               gM var2 = this.ahC.nv();
               this.ahC.a(var2.om(), var2.oD(), 0.0F);
            }
         }

         this.ahC.cr(this.Kl.adh());
         this.ahx.ca(String.valueOf(this.ahz.vg()));
         if (!this.ahD.getText().equals(this.Kl.adc())) {
            this.ahD.ca(this.Kl.adc());
            this.ahD.d(this.Kl.add());
            gM var5 = this.ahD.nv();
            this.ahD.a(var5.om(), var5.oD(), 0.0F);
         }

         this.ahI = true;
         this.ahH = true;
      }

      BufferedImage var4 = this.Kl.adf();
      if (this.ahG == null || !this.ahG.equals(var4)) {
         this.ahB.d(var4);
         this.ahG = var4;
      }
   }
}
