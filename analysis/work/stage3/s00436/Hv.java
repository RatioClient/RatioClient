package net.badlion.a;
import mc.*;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Hv extends Ab<Hv> {
   private final Fj<?> ajn;
   private final aIM ajo;

   public Hv(aIM var1, String var2, String var3, String var4, String var5, Date var6, int var7, int var8, int var9) {
      this.ajo = var1;
      SimpleDateFormat var10 = new SimpleDateFormat("dd/MM/yyyy");
      String var11 = var10.format(var6);
      zt var12;
      this.bT("resource-pack-search-menu-pack-search-element-container")
         .d(
            new zu[]{
               new zt()
                  .bT("resource-pack-search-menu-pack-search-element-top-section")
                  .d(
                     new zu[]{
                        new Ae(var1.thumbnailKey).bT("resource-pack-search-menu-pack-search-element-icon"),
                        new zt()
                           .bT("resource-pack-search-menu-pack-search-element-text-section")
                           .d(
                              new zu[]{
                                 var12 = new zt()
                                    .bT("resource-pack-search-menu-pack-search-element-text-section-header")
                                    .d(new zu[]{new Ah(var2).bT("resource-pack-search-menu-pack-search-element-text-section-header-text")}),
                                 new Ah(var4).bT("resource-pack-search-menu-pack-search-element-text-section-description-text"),
                                 new Ah(LC.b("Size: {0}kb", var7)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text"),
                                 new Ah(LC.b("Tags: {0}", var5)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text"),
                                 new Ah(LC.b("Created: {0}", var11)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text"),
                                 new Ah(LC.b("Downloads: {0}", var8)).bT("resource-pack-search-menu-pack-search-element-text-section-description-text")
                              }
                           )
                     }
                  ),
               new zt()
                  .bT("resource-pack-search-menu-pack-search-element-button-container")
                  .d(
                     new zu[]{
                        ((AO)((AO)new AO(LC.b("Preview")).f(new Hw(this))).bT("resource-pack-search-menu-pack-search-element-button"))
                           .bj(var1.screenshots.size() == 0),
                        ((AO)new AO(LC.b("Download")).f(new Hx(this))).bT("resource-pack-search-menu-pack-search-element-button")
                     }
                  ),
               this.ajn = new Fj<Fj<?>>().bT("resource-pack-search-menu-pack-search-element-bar")
            }
         );
      Ae[] var13 = new Ae[5];

      for (int var14 = 0; var14 < 5; var14++) {
         var13[var14] = (Ae)new Ae(gP.vx).bT("resource-pack-search-menu-pack-search-element-star");
         if (var14 < var9) {
            var13[var14].a(new aCN(-80570));
         }
      }

      var12.d(var13);
      this.c(Kc.TICK);
   }

   @Override
   public void tick() {
      super.tick();
      this.ajn.bj(!this.ajo.downloading);
      this.ajn.aG(this.ajo.downloadProgress / 100.0F);
      if (this.ajo.downloadProgress == 100) {
         this.ajn.bT("resource-pack-search-menu-pack-search-element-bar-done");
         this.ajn.nx();
      }
   }
}
