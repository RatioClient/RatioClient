package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.text.DecimalFormat;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class sZ extends qH {
   private static final Logger LOGGER = LogManager.getLogger(sZ.class);
   private final int NN;
   private final Executor NO = Executors.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Replay Popup Thread").build());
   private final Dz<aic.a> NP;
   private final DJ<?> NQ;
   private final EI<?> NR;
   private final EI<?> NS;
   private final EI<?> NT;
   private final Hr NU;
   private final EI<?> NV;
   private String NX;

   public sZ() {
      this.NN = GL11.glGetInteger(3379);
      this.aM(true);
      Ab var1 = (Ab)((Ab)new Ab().bT("replay-video-menu-container"))
         .d(
            new zu[]{
               new zt()
                  .bT("replay-video-menu-main-container")
                  .d(
                     new zu[]{
                        new Aa().BU(),
                        ((Ab)new Ab().bT("replay-video-menu-center-container"))
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Encoding Presets")).bT("replay-video-menu-entry-text"),
                                          this.NP = new Dz<>(this.wD().azB(), aic.a.values(), new ta(this), new th(this)).bT("replay-video-menu-entry-element")
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Video Resolution")).bT("replay-video-menu-entry-text"),
                                          new zt()
                                             .bT("replay-video-menu-entry-partial-container")
                                             .d(
                                                new zu[]{
                                                   this.NR = new EI<EI<?>>(LC.b("Width"), String.valueOf(this.wD().azD().getValue()), new ti(this))
                                                      .bT("replay-video-menu-entry-partial"),
                                                   new Ah("x").bT("replay-video-menu-font"),
                                                   this.NS = new EI<EI<?>>(LC.b("Height"), String.valueOf(this.wD().azC().getValue()), new tj(this))
                                                      .bT("replay-video-menu-entry-partial")
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Video Bitrate (kbps)")).bT("replay-video-menu-entry-text"),
                                          this.NT = new EI<EI<?>>("", String.valueOf(this.wD().azE().getValue()), new tk(this))
                                             .bT("replay-video-menu-entry-element")
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Video Framerate")).bT("replay-video-menu-entry-text"),
                                          this.NU = new Hr(LC.b("Framerate"), new tl(this))
                                             .a(new DecimalFormat("0"))
                                             .D(10.0F, 120.0F)
                                             .aN(this.wD().azF().getValue().floatValue())
                                             .aM(1.0F)
                                             .bT("replay-video-menu-entry-element")
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Show Nametags")).bT("replay-video-menu-entry-text"),
                                          new zt()
                                             .bT("replay-video-menu-entry-element")
                                             .d(
                                                new zu[]{
                                                   new Ar(new tm(this), db.getInstance().getActiveModProfile().getReplay().azx().getValue())
                                                      .bT("replay-video-menu-entry-checkbox")
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Output File")).bT("replay-video-menu-entry-text"),
                                          new EI(LC.b("File name"), new tn(this)).bT("replay-video-menu-entry-element")
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Directory")).bT("replay-video-menu-entry-text"),
                                          new zt()
                                             .bT("replay-video-menu-entry-partial-container")
                                             .d(new zu[]{this.NQ = new DJ<DJ<?>>(LC.b("Directory"), new to(this)).bT("replay-video-menu-entry-full")})
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Force Chunk Loading")).bT("replay-video-menu-entry-text"),
                                          new zt()
                                             .bT("replay-video-menu-entry-element")
                                             .d(
                                                new zu[]{
                                                   new II(
                                                         LC.b(
                                                            "Try to force load all pending chunks before rendering each frame to avoid popup.{0}Might substantially increase rendering time.",
                                                            "\n"
                                                         )
                                                      )
                                                      .a(IJ.a.MOUSE_RIGHT),
                                                   new Ar(new tb(this), db.getInstance().getActiveModProfile().getReplay().azz().booleanValue())
                                                      .bT("replay-video-menu-entry-checkbox")
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Use Command")).bT("replay-video-menu-entry-text"),
                                          new zt()
                                             .bT("replay-video-menu-entry-element")
                                             .d(
                                                new zu[]{
                                                   new Ar(new tc(this), db.getInstance().getActiveModProfile().getReplay().azy().booleanValue())
                                                      .bT("replay-video-menu-entry-checkbox")
                                                }
                                             )
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-video-menu-entry")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Custom Command")).bT("replay-video-menu-entry-text"),
                                          this.NV = new EI<EI<?>>(LC.b("FFMPEG Command"), new td(this)).bT("replay-video-menu-entry-element")
                                       }
                                    )
                              }
                           ),
                        ((Ab)new Ab().bT("replay-video-menu-bottom-container"))
                           .d(
                              new zu[]{
                                 ((AO)new AO(LC.b("Reset")).f(new te(this))).bT("replay-video-menu-button"),
                                 ((AO)new AO(LC.b("Render")).f(new tf(this))).bT("replay-video-menu-button")
                              }
                           )
                     }
                  )
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.NQ.DD().ck(this.wD().azG());
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().getModProfileManager().aoe();
      db.minecraft.k(null);
   }

   private void reset() {
      agf var2 = this.wD();
      var2.azp();
      this.NP.i(var2.azB());
      this.NR.ck(String.valueOf(var2.azD()));
      this.NS.ck(String.valueOf(var2.azC()));
      this.NT.ck(String.valueOf(var2.azE()));
      this.NU.aN(var2.azF().floatValue());
      this.NQ.DD().ck(var2.azG());
      this.NV.ck(String.valueOf(var2.azA()));
   }

   private void wC() {
      agf var1 = db.getInstance().getActiveModProfile().getReplay();

      try {
         int var3 = this.wD().azF().getValue();
         int var4 = this.wD().azD().getValue();
         int var5 = this.wD().azC().getValue();
         int var6 = this.wD().azE().getValue() * 1024;
         String var7 = this.NX;
         sZ.a var8 = this.a(var4, var5, var6, var7);
         aCX var9 = db.getInstance().eY();

         for (UI var11 : db.minecraft.kA().getEntities()) {
            if (var11 instanceof UP) {
               UP var12 = (UP)var11;
               List var13 = var9.H(var12.WI());
               aCZ var14 = var12.Zr();
               if (var13 != null) {
                  for (aCU var16 : var13) {
                     if (var16 == null) {
                        LOGGER.error("Cosmetic info is null it shouldn't be? {} {}", var16, var12.WI());
                     }

                     if (var16 != null && var16.brv() == aNH.CAPE && db.getInstance().eY().S(var16)) {
                        aDL.c var17 = var9.bsu().f(var16.brK());
                        if (var17 != null) {
                           aDf var18 = var14.c(var17);
                           aHs var19 = var18.btV();
                           if (var19 != null) {
                              aHp var20 = (aHp)var19.byE();
                              if (var20 != null) {
                                 var20.byb();
                              }
                           }
                        }
                     }
                  }
               }
            }
         }

         if (var8 != sZ.a.OK) {
            qk var24 = new qk(LC.b("Can not render video"), this.a(var8), LC.b("Ok"), null, null);
            db.getInstance().fI().a(var24, true);
            return;
         }

         var7 = var1.azn().azo().gm(var7);
         aic.a var23 = this.wD().azB();
         String var25 = this.wD().azy().isTrue() ? this.wD().azA() : "";
         var1.azn().a(new aic(var23, var4, var5, var3, var6, var7, var25));
         db.getInstance().fI().o(sZ.class);
      } catch (Exception var21) {
         LOGGER.warn("Something went wrong trying to render a replay: ", var21);
         db.getInstance()
            .fJ()
            .a(
               new aHI()
                  .lM(LC.b("Rendering failed!"))
                  .lN(var21.getMessage() == null ? LC.b("Unknown error, submit your logs.") : var21.getMessage())
                  .a(aHH.a.ERROR)
                  .byS()
            );
      }
   }

   private String a(sZ.a var1) {
      if (var1 == sZ.a.ODD_RESOLUTION) {
         return LC.b("Width and height of the video must be even!");
      } else if (var1 == sZ.a.ILLEGAL_RESOLUTION) {
         return LC.b("Width and height of the video must be above 0{0} and below {1} pixels!", "\n", this.NN);
      } else if (var1 == sZ.a.ILLEGAL_BITRATE) {
         return LC.b("Bitrate must be above 0 kbps!");
      } else if (var1 == sZ.a.EMPTY_NAME) {
         return LC.b("Output file name must be not empty!");
      } else {
         return var1 == sZ.a.ILLEGAL_RESOLUTION_AA
            ? LC.b("Width and height of the video must be less than or equal to the screen width when rendering with AntiAliasing")
            : LC.b("Everything is OK.");
      }
   }

   private sZ.a a(int var1, int var2, int var3, String var4) {
      if (var1 % 2 == 1 || var2 % 2 == 1) {
         return sZ.a.ODD_RESOLUTION;
      } else if (var1 <= 0 || var2 <= 0 || var1 > this.NN || var2 > this.NN) {
         return sZ.a.ILLEGAL_RESOLUTION;
      } else if (var3 <= 0) {
         return sZ.a.ILLEGAL_BITRATE;
      } else if (var4.isEmpty()) {
         return sZ.a.EMPTY_NAME;
      } else {
         return (var1 > db.minecraft.UH() || var2 >= db.minecraft.UI()) && WF.aie() ? sZ.a.ILLEGAL_RESOLUTION_AA : sZ.a.OK;
      }
   }

   private agf wD() {
      return db.getInstance().getActiveModProfile().getReplay();
   }

   public static enum a {
      OK,
      ODD_RESOLUTION,
      ILLEGAL_RESOLUTION,
      ILLEGAL_BITRATE,
      EMPTY_NAME,
      ILLEGAL_RESOLUTION_AA;
   }
}
