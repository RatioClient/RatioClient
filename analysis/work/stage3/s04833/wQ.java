package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class wQ extends yM {
   private static final Logger LOGGER = LogManager.getLogger(wQ.class);
   @aBV
   public static final String Rz = LC.b("HD Skins");
   @aBV
   public static final String RA = LC.b("Preview Skin");
   private static final String EL = "https://support.badlion.net/hc/en-us/articles/360013991319-HD-Skins";
   private final Executor NO = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("HD Skin Menu Thread").build());
   private final EI<?> RB;
   private final DJ<?> NQ;
   private final BW BO;
   private final zu<?> RC;
   private HT RD;
   private final List<HT> RE = new ArrayList<>();

   public wQ() {
      this.aM(true);
      this.aO(false);
      Ab var1 = (Ab)((Ab)new Ab().bT("hd-skin-menu-container"))
         .d(
            new zu[]{
               new Aa(Rz, new AC("hd-skin-menu-help", gP.vD).f(new wR(this))).BU(),
               new zt()
                  .bT("hd-skin-menu-main-container")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("hd-skin-menu-left-container"))
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("hd-skin-menu-inputs-anchor")
                                    .d(
                                       new zu[]{
                                          new zt()
                                             .bT("hd-skin-menu-input-line")
                                             .d(
                                                new zu[]{
                                                   new Ah(LC.b("Name:")).bT("hd-skin-menu-name-label"),
                                                   this.RB = new EI<EI<?>>(LC.b("Type something"), EO.aff).bT("hd-skin-menu-name-input")
                                                }
                                             ),
                                          new zt()
                                             .bT("hd-skin-menu-input-line")
                                             .d(
                                                new zu[]{
                                                   new Ah(LC.b("File:")).bT("hd-skin-menu-name-label"),
                                                   this.NQ = new DJ<DJ<?>>(LC.b("Max Res 1024x1024"), new wS(this)).bT("hd-skin-menu-name-input")
                                                }
                                             ),
                                          new zt()
                                             .bT("hd-skin-menu-input-line")
                                             .d(
                                                new zu[]{
                                                   new zt()
                                                      .bT("hd-skin-menu-name-input")
                                                      .d(
                                                         new zu[]{
                                                            ((AO)new AO(RA).bT("hd-skin-menu-name-button")).f(new wU(this)),
                                                            ((AO)((AO)new AO(LC.b("Upload Skin")).bT("hd-skin-menu-name-button"))
                                                                  .bT("hd-skin-menu-name-upload-button"))
                                                               .f(new wX(this))
                                                         }
                                                      )
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("hd-skin-menu-available-skins-label-row")
                                    .d(new zu[]{new Ah(LC.b("Skins Available:")).bT("hd-skin-menu-available-skins-label")}),
                                 this.RC = new zt().bT("hd-skin-menu-available-skins-container")
                              }
                           ),
                        new zt()
                           .bT("hd-skin-menu-right-container")
                           .d(
                              new zu[]{
                                 ((Ab)new Ab().bT("hd-skin-menu-player-preview-header")).y(new Ah(LC.b("Skin Preview")).bT("hd-skin-menu-player-preview-text")),
                                 this.BO = new BW().bT("hd-skin-menu-player-preview-element")
                              }
                           )
                     }
                  )
            }
         );
      this.xW();
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      if (this.RD != null) {
         this.e(db.getInstance().fa().hz(this.RD.Gg().getId()));
      }
   }

   @Override
   public boolean p(int var1, int var2, int var3) {
      boolean var4 = super.p(var1, var2, var3);
      if (!var4) {
         this.a(null);
         this.e(null);
      }

      return var4;
   }

   public void xW() {
      this.RE.clear();
      int var1 = -1;
      List var2 = db.getInstance().eY().a(aNH.HD_SKIN);
      if (var2 != null && var2.size() > 0) {
         var1 = ((aCU)var2.get(0)).bru();
      }

      try {
         String var3 = db.getInstance().getWrapper().getSkins("");
         net.badlion.clientcommon.type.cosmetics.response.d var4 = (net.badlion.clientcommon.type.cosmetics.response.d)db.iR
            .fromJson(var3, net.badlion.clientcommon.type.cosmetics.response.d.class);
         ArrayList var5 = new ArrayList();

         for (net.badlion.clientcommon.type.cosmetics.response.d.a var7 : var4.Fe()) {
            String var8 = var7.getName();
            Date var9 = new Date(var7.bwU());
            String var10 = var7.getUrl();
            aAi.a var11 = aAi.a.valueOf(var7.getState().equalsIgnoreCase("WAITING") ? "PENDING" : var7.getState());
            int var12 = var7.getId();
            aAi var13 = new aAi(var8, var9, var10, var11, var12);
            db.getInstance().fa().i(var13.getId(), var13.boW());
            HT var14 = new HT(this, var13);
            var5.add(var14);
            if (var1 == var12) {
               var14.cx(true);
            }
         }

         for (zu var17 : this.RC.getChildren()) {
            var17.rE();
         }

         this.RC.getChildren().clear();
         db.minecraft.q(new wY(this, var5));
         LOGGER.debug("Finished updating skin list.");
      } catch (Throwable var15) {
         LOGGER.warn("Something went wrong while updating the skin list!" + var15.getMessage(), var15);
      }
   }

   public void e(WJ var1) {
      this.BO.h(var1);
   }

   public void a(HT var1) {
      if (var1 != null) {
         var1.setSelected(true);
      }

      if (this.RD != null) {
         this.RD.setSelected(false);
      }

      this.RD = var1;
   }

   public void b(HT var1) {
      for (HT var3 : this.RE) {
         var3.cx(var1 == var3);
      }
   }
}
