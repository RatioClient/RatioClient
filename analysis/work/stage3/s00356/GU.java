package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class GU extends Ab<GU> {
   private static final Logger LOGGER = LogManager.getLogger(GU.class);
   private static final ExecutorService aiC = Executors.newSingleThreadExecutor(new GV());
   private static final DateFormat aiD = new SimpleDateFormat("MM/dd/yyyy");
   private final yM Hv;
   private final YB Mi;
   private final Ae<?> aiE;
   private final String abq;
   private boolean aiF = false;
   private boolean aiG = false;
   private final Ah<?> Dh;
   private boolean aiH = false;
   private Future<BufferedImage> aiI;

   public GU(yM var1, YB var2, boolean var3) {
      this.Mi = var2;
      this.abq = "mod-profile-" + this.Mi.randomUUID();
      this.Hv = var1;
      if (var2.kr() == null) {
         var2.fb(gP.wE.nz());
      }

      this.bT("profile-search-modal-profile")
         .d(
            new zu[]{
               this.aiE = new Ae<Ae<?>>(var2.kr()).bT("profile-search-modal-profile-icon"),
               new zt()
                  .bT("profile-search-modal-profile-line")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Name: ")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(var2.getName()).bT("profile-search-modal-profile-small-text")
                              }
                           ),
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Author: ")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(this.cy(var2.amY())).bT("profile-search-modal-profile-small-text")
                              }
                           ),
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Badlion Version:")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(" " + this.cy(var2.anL())).bT("profile-search-modal-profile-small-text")
                              }
                           )
                     }
                  ),
               new zt()
                  .bT("profile-search-modal-profile-line")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Description: ")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(this.cy(var2.getDescription())).bT("profile-search-modal-profile-text")
                              }
                           ),
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Client Version:")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(" " + (var2.anK() == null ? "N/A" : var2.anK().toFormattedString())).bT("profile-search-modal-profile-text")
                              }
                           ),
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Upload Date:")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(" " + (var2.anS() == null ? "N/A" : aiD.format(new Date(var2.anS())))).bT("profile-search-modal-profile-text")
                              }
                           )
                     }
                  ),
               new zt()
                  .bT("profile-search-modal-profile-line")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Tags: ")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(this.cy(var2.anG())).bT("profile-search-modal-profile-small-text")
                              }
                           ),
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Downloads: ")).bT("profile-search-modal-profile-text-info"),
                                 this.Dh = new Ah<Ah<?>>(String.valueOf(var2.anN())).bT("profile-search-modal-profile-small-text")
                              }
                           ),
                        new zt()
                           .bT("profile-search-modal-profile-subline")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Gui Scale:")).bT("profile-search-modal-profile-text-info"),
                                 new Ah(" " + this.cy(var2.anT())).bT("profile-search-modal-profile-small-text")
                              }
                           )
                     }
                  )
            }
         );
      if (!var3) {
         this.y(
            new zt()
               .bT("profile-search-modal-profile-button-line")
               .d(new zu[]{((AO)new AO(LC.b("Download")).f(new GW(this))).bT("profile-search-modal-profile-button")})
         );
      } else {
         this.y(
            new zt()
               .bT("profile-search-modal-profile-button-line")
               .d(
                  new zu[]{
                     ((AO)new AO(LC.b("Update")).f(new GX(this))).bT("profile-search-modal-profile-button"),
                     ((AO)new AO(LC.b("Delete")).f(new GY(this))).bT("profile-search-modal-profile-button")
                  }
               )
         );
      }

      String var4 = var2.anR();
      if (var4 != null && !var4.isEmpty() && !"test".equals(var4)) {
         this.aiE.d(new GZ(this, var4));
      }
   }

   @Override
   public void nQ() {
      super.nQ();
      if (!this.aiH && db.getInstance().getModProfileManager().wa().stream().noneMatch(var1 -> var1.randomUUID().equals(this.Mi.randomUUID()))) {
         db.jl.mg(this.abq);
      }
   }

   private void update() {
      db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile Upload")).lN(LC.b("Updating mod profile...")).a(aHH.a.INFO).byS());
      db.getInstance().fU().q(this.Mi);
   }

   private void delete() {
      qk var1 = new qk(
         LC.b("Delete Mod Profile"), LC.b("Are you sure you want to delete {0}", this.Mi.getName()), LC.b("Delete"), LC.b("Cancel"), qk.a.DELETE, new Hb(this)
      );
      db.getInstance().fI().a(var1, true);
   }

   private void Fo() {
      if (!this.aiG) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile")).lN(LC.b("Downloading mod profile...")).a(aHH.a.INFO).byS());
         this.aiG = true;
         db.getInstance().fU().a(this.Mi, this::g);
      }
   }

   private void g(Yl var1) {
      if (var1 == null) {
         this.aiG = false;
         db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles")).lN(LC.b("Failed to download mod profile")).a(aHH.a.ERROR).byS());
      } else {
         db.minecraft.q(() -> this.h(var1));
      }
   }

   private void h(Yl var1) {
      try {
         YB var2 = var1.getModProfileInfo();
         var2.fb(this.Mi.kr());
         var2.fa(this.Mi.anR());
         this.aiH = true;
         db.getInstance().getWrapper().getModProfileManager().a(var2, var1);
         this.Mi.anO();
         this.Dh.ca(String.valueOf(this.Mi.anN()));
         yQ var3 = db.getInstance().fI();
         yM var4 = var3.r(qW.rb());
         if (var4 != null) {
            var4 = var3.j(qW.rb());
            var3.a(var4, this.Hv);
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profile")).lN(LC.b("Downloaded mod profile")).a(aHH.a.SUCCESS).byS());
      } catch (Exception var8) {
         LOGGER.catching(var8);
         db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles")).lN(LC.b("Failed to download mod profile")).a(aHH.a.ERROR).byS());
      } finally {
         this.aiG = false;
         db.getInstance().fU().M(this.Mi.anH());
      }
   }

   private String cy(String var1) {
      if (var1 == null) {
         return "N/A";
      } else {
         String var2 = var1.trim().toLowerCase(Locale.ROOT);
         return !var2.isEmpty() && !"unknown".equals(var2) ? var1 : "N/A";
      }
   }
}
