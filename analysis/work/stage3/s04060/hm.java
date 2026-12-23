package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class hm extends yM {
   private final afR jC;
   private II Aj;
   private boolean confirmDisconnect;
   private final AO<?> Ak;
   private AC<?> Al;
   private II Am;
   private AO<?> An;
   private Ef<?> Ao;

   public hm() {
      this.aM(true);
      this.jC = db.getInstance().fC();
      agf var1 = db.getInstance().getWrapper().getActiveModProfile().getReplay();
      boolean var2 = db.getInstance().fr().is1_16AndUp() && db.minecraft.Vt();
      String var3 = "esc-menu-button";
      String var4 = "esc-menu-large-button";
      if (db.eX()) {
         var3 = "lite-" + var3;
         var4 = "lite-" + var4;
      }

      this.c(
         new zu[]{
            new zt()
               .bT("full-screen-anchor-corners")
               .d(
                  new zu[]{
                     new zt()
                        .bT("full-screen-left-anchor")
                        .y(
                           new zt()
                              .bT("full-screen-left-anchor-top")
                              .d(new zu[]{new zt().bT("full-screen-left-top-container").l(db.eX() ? this.oU() : this.a(var2, var1))})
                        )
                        .y(
                           new zt()
                              .bT("full-screen-left-bottom-anchor")
                              .d(
                                 new zu[]{
                                    this.An = new AO<AO<?>>(db.eX() ? "lite-esc-menu-reload-resources" : "esc-menu-reload-resources", LC.b("Reload Resources"))
                                       .f(new hn(this))
                                 }
                              )
                        ),
                     new zt()
                        .bT("full-screen-right-anchor-full")
                        .d(new zu[]{this.Ao = !net.badlion.clientcommon.util.bf.hP ? null : new Ef<Ef<?>>().bT("escape-menu-search-field")})
                  }
               ),
            new zt()
               .bT("full-screen-anchor-center-top")
               .d(
                  new zu[]{
                     new zt()
                        .bT("esc-menu-container")
                        .d(
                           new zu[]{
                              new zt().bT("esc-menu-header").d(new zu[]{new Fl("esc-menu")}),
                              new zt()
                                 .bT("esc-menu-buttons-container")
                                 .d(
                                    new zu[]{
                                       new AO(var4, LC.b("Back to Game")).f(new hF(this)),
                                       new AO(var3, LC.b("Emotes")).f(new hG(this)),
                                       ((AO)new AO(var3, LC.b("Cosmetics")).a(db.getInstance().eY().bsP() ? new Jc() : null)).f(new hy(this)),
                                       new AO(var4, LC.b("Mods")).f(new hH(this)),
                                       new AO(var3, LC.b("Server List")).f(new hI(this)),
                                       this.at(var3),
                                       new AO(var3, LC.b("MC Options")).f(new hJ(this)),
                                       new AO(var3, LC.b("BLC Options")).f(new hK(this)),
                                       this.Ak = new AO<AO<?>>(var4, db.minecraft.Vt() ? LC.b("Save and Quit") : LC.b("Disconnect")).f(new hE(this)),
                                       var1.isEnabled() && (var1.isPaused() || this.jC.isRecording())
                                          ? new AO(this.jC.isRecording() ? var3 : var4, var1.isPaused() ? LC.b("Resume Recording") : LC.b("Pause Recording"))
                                             .f(new ho(this, var1))
                                          : null,
                                       var1.isEnabled() && !var1.isPaused()
                                          ? new AO(
                                                this.jC.isRecording() ? var3 : var4, this.jC.isRecording() ? LC.b("Stop Recording") : LC.b("Start Recording")
                                             )
                                             .f(new hp(this))
                                          : null
                                    }
                                 )
                           }
                        )
                  }
               )
         }
      );
      this.bQ("escape-menu");
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      if (ThreadLocalRandom.current().nextFloat() < 0.1F && Calendar.getInstance().get(5) == 1 && Calendar.getInstance().get(2) == 3) {
         db.minecraft.a(net.badlion.clientcommon.util.ck.CREEPER_PRIMED, 0.5F);
      }
   }

   @Override
   public void tick() {
      super.tick();
      if (this.Aj != null) {
         String var1;
         if (this.jC.isRecording()) {
            var1 = LC.b("Stop Recording");
         } else {
            var1 = LC.b("Start Recording");
         }

         this.Aj.cA(var1);
      }
   }

   @Override
   protected void oT() {
      List var1 = db.getInstance().getWrapper().getPermissions();
      if (!var1.contains("insider") && !var1.contains("premiumplus")) {
         db.getInstance().fI().a(hP.class, false);
      }
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.getInstance().fI().o(hP.class);
   }

   private Collection<zu<?>> oU() {
      return Collections.singletonList(
         this.Al = new AC<AC<AC<AC<?>>>>("lite-top-left-icon", gP.vA)
            .f(new hq(this))
            .b(Ae.a.BOTH)
            .d(new zu[]{this.Am = new II(LC.b("Extra Settings")).a(IJ.a.LEFT)})
      );
   }

   private Collection<zu<?>> a(boolean var1, agf var2) {
      return Arrays.asList(
         ((AC)new AC("top-left-icon", gP.yv).f(new net.badlion.a.hr(this))).b(Ae.a.BOTH).y(new II(LC.b("Achievements")).a(IJ.a.LEFT)),
         ((AC)new AC("top-left-icon", gP.yt).f(new hs(this))).b(Ae.a.BOTH).y(new II(LC.b("Statistics")).a(IJ.a.LEFT)),
         db.minecraft.Vt() ? ((AC)new AC("top-left-icon", gP.yu).f(new ht(this))).b(Ae.a.BOTH).y(new II(LC.b("Open to LAN")).a(IJ.a.LEFT)) : null,
         ((AC)new AC("top-left-icon", gP.ww).f(new hu(this))).b(Ae.a.BOTH).y(new II(LC.b("Friends")).a(IJ.a.LEFT)),
         ((AC)new AC("top-left-icon", gP.yB).f(new hv(this))).b(Ae.a.BOTH).y(new II(LC.b("Party Menu")).a(IJ.a.LEFT)),
         ((AC)((AC)new AC("top-left-icon", gP.yC).f(new hx(this))).b(Ae.a.BOTH).c(new hw(this))).y(new II(LC.b("Private Messages")).a(IJ.a.LEFT)),
         var1 ? ((AC)new AC("top-left-icon", gP.wc).f(new hz(this))).b(Ae.a.BOTH).y(new II(LC.b("Data Pack Editor")).a(IJ.a.LEFT)) : null,
         var2.isEnabled()
            ? ((AC)new AC("top-left-icon", this.jC.isRecording() ? gP.xh : gP.xg).f(new hB(this)))
               .i(new hA(this))
               .b(Ae.a.BOTH)
               .y(this.Aj = new II(this.jC.isRecording() ? LC.b("Stop Recording") : LC.b("Start Recording")).a(IJ.a.LEFT))
            : null,
         ((AC)new AC("top-left-icon", gP.uM).f(new hC(this))).b(Ae.a.BOTH).y(new II(xa.RK).a(IJ.a.LEFT)),
         ((AC)new AC("top-left-icon", gP.uN).f(new hD(this))).b(Ae.a.BOTH).y(new II(LC.b("Sprays")).a(IJ.a.LEFT))
      );
   }

   private Ay<?> at(String var1) {
      String var2 = "premiumEscMenuBttn";
      Jc var3 = new Jc().a(Jd.NEW_USER);
      MutableBoolean var4 = db.getInstance().fu().iv();
      boolean var5 = var4 != null && var4.isTrue();
      boolean var6 = var5 && MG.dh("premium_glowing_1sttime_opened");
      if (var6) {
         var2 = "premiumEscMenuBttnNewlySubbed";
         var3.h(0.2F, 0.4F, 0.8F);
      } else if (var5) {
         var2 = "premiumEscMenuBttnNewlySubbedB";
         var3 = null;
      }

      return ((AO)((AO)new AO(var1, LC.b("Premium")).bV(var2)).a(var3)).f(() -> {
         this.close();
         db.getInstance().fI().k(lV.rb());
         if (var5) {
            var4.setValue(false);
            JsonObject var4x = new JsonObject();
            var4x.addProperty("glow_shown", var6);
            db.getInstance().fn().a(No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, var4x);
         }
      });
   }

   public void X(boolean var1) {
      this.Al.f(var1, true);
      this.An.f(var1, true);
      if (!var1) {
         this.Am.cD(true);
      }
   }

   private void oV() {
      db.jg.cT();
   }

   public Ef<?> oW() {
      return this.Ao;
   }
}
