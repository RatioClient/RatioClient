package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class oD extends yM {
   private static final Logger LOGGER = LogManager.getLogger(oD.class);
   @NotNull
   private final List<afL> HX;
   private final Ab<?> HY;
   private final Ah<?> HZ;

   public oD(@NotNull List<afL> var1) {
      this.aM(true);
      this.HX = var1;
      zt var2 = new zt()
         .bT("quickplay-game-party-anchor")
         .y(this.HY = new Ab<Ab<Ab<?>>>().bT("quickplay-game-party-banner").d(new zu[]{this.HZ = new Ah<Ah<?>>("").bT("quickplay-game-party-banner-txt")}));
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
      this.tu();
   }

   private void tu() {
      long var1 = System.currentTimeMillis();
      db.jp
         .l(
            () -> {
               try {
                  double var3 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay().axV().doubleValue();
                  double var5 = 4.0;
                  double var7 = 0.5;
                  ThreadLocalRandom var9 = ThreadLocalRandom.current();
                  List var10 = this.HX;
                  afL var11 = null;
                  if (var3 > 0.0) {
                     while (var1 > System.currentTimeMillis() - var3 * 1000.0) {
                        if (!db.getInstance().fI().p(oD.class)) {
                           return;
                        }

                        int var17 = var9.nextInt(var10.size());
                        var11 = (afL)var10.get(var17);
                        this.ba(var11.ayd() + " - " + var11.getName());
                        db.minecraft.q(() -> db.minecraft.a(net.badlion.clientcommon.util.ck.LAVADROP, 1.0F));
                        long var13 = (long)(0.2 * (System.currentTimeMillis() - var1));
                        if (var13 < 30L) {
                           var13 = 30L;
                        }

                        if (var13 > 1000L) {
                           var13 = 1000L;
                        }

                        Thread.sleep(var13);
                     }
                  } else {
                     int var12 = var9.nextInt(var10.size());
                     var11 = (afL)var10.get(var12);
                     this.ba(var11.ayd() + " - " + var11.getName());
                  }

                  db.minecraft.q(() -> db.minecraft.a(net.badlion.clientcommon.util.ck.LVLUP, 1.0F));

                  for (String var18 = var11.ayd() + " - " + var11.getName();
                     var1 > System.currentTimeMillis() - (var3 + var5) * 1000.0;
                     Thread.sleep((long)(var7 * 1000.0))
                  ) {
                     if (!db.getInstance().fI().p(oD.class)) {
                        return;
                     }

                     if (this.HZ.getText().equals(var18)) {
                        this.ba("");
                     } else {
                        this.ba(var18);
                     }
                  }

                  if (db.getInstance().fI().p(oD.class)) {
                     afL var19 = var11;
                     db.minecraft.q(() -> {
                        db.minecraft.UP().dP(var19.ayc());
                        db.getInstance().fI().zW();
                     });
                  }
               } catch (InterruptedException var15) {
                  Thread.currentThread().interrupt();
               } catch (Exception var16) {
                  LOGGER.error("Error while spinning party mode spinner", var16);
               }
            }
         );
   }

   private void ba(String var1) {
      db.minecraft.q(() -> {
         this.HZ.ca(var1);
         this.HY.Bl();
      });
   }
}
