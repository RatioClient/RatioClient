package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.Arrays;
import java.util.Collection;

public class ys extends wO {
   @Override
   protected Collection<zu<?>> xJ() {
      Ws var1 = db.jd.abP().u(yQ.Aj());
      return Arrays.asList(
         new IH("side-settings-tab", gP.uL, "Replays").f(() -> {
            db.getInstance().fI().l(sg.class);
            db.getInstance().fI().o(yQ.Aj());
         }),
         new IH("side-settings-tab", gP.uM, "Skin Changer").f(() -> {
            db.getInstance().fI().l(wZ.class);
            db.getInstance().fI().o(yQ.Aj());
         }),
         new IH("side-settings-tab", gP.LANGUAGE, "Language").f(() -> {
            db.getInstance().fI().zW();
            db.minecraft.k(db.jd.abP().l(var1));
         }),
         new IH("side-settings-tab", gP.vO, "News").f(() -> db.getInstance().fI().l(yQ.Al())),
         new IH("side-settings-tab", gP.uK, "Patch Notes").f(() -> {
            if (!db.getInstance().fI().p(yr.class) && db.getInstance().fv().bpS() != null) {
               db.getInstance().fI().d(new yr(this));
            }
         }),
         new IH("side-settings-tab", gP.yC, "Badlion Chat").f(() -> {
            yM var0 = db.getInstance().fI().l(iE.class);
            if (var0 != null) {
               var0.g(yQ.Aj());
            }

            db.getInstance().fI().o(yQ.Aj());
         }),
         new IH("side-settings-tab", gP.uO, "Themes").f(() -> {
            db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Themes").Qr());
            db.getInstance().fI().zW();
            new xG().yl();
            db.getInstance().fI().o(yQ.Aj());
         }),
         new IH("side-settings-tab", gP.wf, "Voice").f(() -> {
            if (net.badlion.a.aza.bnA().bng()) {
               this.close(false);
            }
         }),
         new IH("side-settings-tab", gP.vv, "Optimize FPS").f(() -> db.getInstance().fI().f(new yq(this))),
         new IH("side-settings-tab", gP.vt, "Servers").f(() -> {
            if (!MG.dh("ShowPixelhostButton") && net.badlion.clientcommon.cef.b.gE()) {
               db.getInstance().fn().a(No.POCKETHOST_SERVERMOD, new JsonObject());
               db.getInstance().fI().c(new ayV(null, "https://badlion.pockethost.app/"), true);
            } else {
               db.getInstance().fn().a(No.POCKETHOST_BROWSER, new JsonObject());
               db.minecraft.dI("https://badlion.pockethost.app/");
            }
         }),
         !aNF.isAvailable() ? null : new IH("side-settings-tab", gP.vw, "Join Hosted World").f(aNF.bHw()::bHr)
      );
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      Class<yf> var2 = db.eX() ? yf.class : yc.class;
      yc var3 = db.getInstance().fI().r(var2);
      if (var3 != null) {
         var3.X(false);
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Advanced Settings").Qr());
   }
}
