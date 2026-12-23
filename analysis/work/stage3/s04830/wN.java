package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collection;

public class wN extends wO {
   @Override
   protected Collection<zu<?>> xJ() {
      boolean var1 = db.getInstance().fr().is1_16AndUp() && db.minecraft.Vt();
      return Arrays.asList(
         ((IH)new IH("side-settings-tab", gP.yv, LC.b("Achievements")).f(() -> {
            this.xK();
            db.jg.cO();
         })).c(Ae.a.BOTH),
         ((IH)new IH("side-settings-tab", gP.yt, LC.b("Statistics")).f(() -> {
            this.xK();
            db.jg.cN();
         })).c(Ae.a.BOTH),
         db.minecraft.Vt()
            ? ((IH)new IH("side-settings-tab", gP.yu, LC.b("Open to LAN"))
                  .f(
                     () -> {
                        if (!db.minecraft.Vt()) {
                           db.getInstance()
                              .fI()
                              .a(
                                 new qk(
                                    LC.b("LAN Server Unavailable"), LC.b("You must be in single player to open to LAN."), LC.b("OK"), null, qk.a.CONFIRM, null
                                 ),
                                 true
                              );
                        } else if (db.minecraft.Vu()) {
                           db.getInstance()
                              .fI()
                              .a(new qk(LC.b("LAN Server"), LC.b("This world is already open to LAN."), LC.b("OK"), null, qk.a.CONFIRM, null), true);
                        } else if (aNF.isAvailable() && !aNF.bHw().bHv()) {
                           db.getInstance()
                              .fI()
                              .a(
                                 new qk(LC.b("LAN Server"), LC.b("Can't open to LAN while world hosting is active!"), LC.b("OK"), null, qk.a.CONFIRM, null),
                                 true
                              );
                        } else {
                           this.xK();
                           db.jg.cP();
                        }
                     }
                  ))
               .c(Ae.a.BOTH)
            : null,
         ((IH)new IH("side-settings-tab", gP.ww, LC.b("Friends")).f(() -> db.jg.abB())).c(Ae.a.BOTH),
         ((IH)new IH("side-settings-tab", gP.yB, LC.b("Party Menu")).f(() -> db.jg.abC())).c(Ae.a.BOTH),
         ((IH)new IH("side-settings-tab", gP.yC, LC.b("BLC Messages")).f(() -> db.jg.abD())).c(Ae.a.BOTH).c(() -> db.jF.ML()),
         var1 ? ((IH)new IH("side-settings-tab", gP.wc, LC.b("Data Packs")).f(() -> db.jg.abE())).c(Ae.a.BOTH) : null,
         ((IH)new IH("side-settings-tab", gP.uM, xa.RK).f(() -> db.jg.abF())).c(Ae.a.BOTH),
         ((IH)new IH("side-settings-tab", gP.uN, LC.b("Sprays")).f(() -> db.jg.abG())).c(Ae.a.BOTH),
         new IH("side-settings-tab", gP.wf, "Voice").f(() -> {
            db.minecraft.k(null);
            if (net.badlion.a.aza.bnA().bng()) {
               this.close(false);
            }
         }),
         !aNF.isAvailable() ? null : ((IH)new IH("side-settings-tab", gP.vz, "Host World").f(aNF.bHw()::bHq)).y(new II(aNF.bHw().bHs())),
         !aNF.isAvailable() ? null : new IH("side-settings-tab", gP.vw, "Join Hosted World").f(aNF.bHw()::bHr)
      );
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      hm var2 = db.getInstance().fI().r(hm.class);
      if (var2 != null) {
         var2.X(false);
      }

      hL var3 = db.getInstance().fI().r(hL.class);
      if (var3 != null) {
         var3.X(false);
      }
   }

   public void xK() {
      this.close();
      db.getInstance().fI().o(yQ.Am());
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Extra Settings").Qr());
   }
}
