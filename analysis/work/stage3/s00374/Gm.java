package net.badlion.a;
import mc.*;

import java.util.Locale;

public class Gm extends Gj {
   public Gm(pJ var1, pH var2, VJ var3) {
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
                              this.ahJ = new zt()
                                 .bT("multiplayer-menu-server-listing-bac-server-info-players")
                                 .d(
                                    new zu[]{
                                       this.ahC = new Gn("", "").bT("multiplayer-menu-server-listing-bac-server-description"),
                                       new Ah("Region: " + var2.getRegion().toUpperCase(Locale.ROOT))
                                          .bT("multiplayer-menu-server-listing-bac-server-info-bac-count")
                                    }
                                 ),
                              this.ahD = new Ah<Ah<?>>("").bT("multiplayer-menu-server-listing-bac-server-description")
                           }
                        )
                  }
               )
         }
      );
      if (this.Kl.adf() == null) {
         this.ahB.a(gP.ze);
      }
   }

   @Override
   protected boolean isFavorite() {
      return db.getInstance().fu().I(this.Kl.getServerName());
   }

   @Override
   protected At.a ES() {
      return () -> {
         db.getInstance().fu().J(this.Kl.getServerName());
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
         if (!this.ahD.getText().equals(this.Kl.adc())) {
            this.ahD.ca(this.Kl.adc());
            this.ahD.d(this.Kl.add());
            gM var4 = this.ahD.nv();
            this.ahD.a(var4.om(), var4.oD(), 0.0F);
         }

         this.ahI = true;
         this.ahH = true;
      }
   }
}
