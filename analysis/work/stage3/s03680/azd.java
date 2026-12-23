package net.badlion.a;
import mc.*;

import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azd extends azf {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.azd.class);

   public azd(azi var1) {
      super(var1);
   }

   public static boolean atA() {
      return db.iS.atA();
   }

   @Override
   protected void update() {
      if (this.bnK()) {
         this.coM = null;
         this.bnP();
      } else {
         aKv.b var1 = db.iS.bEb();
         if (var1 != null && var1.getServer() != null && !"limbo".equals(var1.getServer())) {
            String var2 = var1.getServer();
            if ("SMP".equals(var2)) {
               UUID var3 = db.iS.bEg();
               if (var3 == null) {
                  this.bnP();
                  return;
               }

               var2 = "smp-" + var3;
            }

            if (!this.coJ) {
               if (!Objects.equals(this.coK, var2)) {
                  this.lj("leaveProximity");
                  this.bnP();
                  this.li(this.coK = var2);
               } else {
                  if (this.coI != -1L) {
                     this.bnQ();
                     this.coB.bof().UpdateProximityData(this.coM.slice());
                     float var6 = this.bnR();
                     float var4 = this.bnS();
                     float var5 = this.bnT();
                     if (var6 != this.coN || var4 != this.coO || var5 != this.coP) {
                        this.coN = var6;
                        this.coO = var4;
                        this.coP = var5;
                        net.badlion.a.aza.cox.execute(() -> {
                           long var4x = this.coI;
                           if (this.coB.boa() && var4x != -1L) {
                              this.coB.bof().UpdatePosition(var4x, var6, var4, var5);
                           }
                        });
                     }
                  }
               }
            }
         } else {
            this.bnP();
         }
      }
   }

   private void li(String var1) {
      this.lj("joinProximityPre");
      if (this.coJ) {
         LOGGER.warn("Tried to join another public proximity room while awaiting response!");
      } else {
         this.coJ = true;
         AtomicBoolean var2 = new AtomicBoolean(false);
         db.jp.b(() -> {
            if (this.coJ && Objects.equals(var1, this.coK) && !var2.getAndSet(true)) {
               this.coJ = false;
               this.coK = null;
               LOGGER.warn("ProximityTokenRequest timed out! {}", var1);
            }
         }, TimeUnit.SECONDS.toMillis(10L));
         net.badlion.a.aza.bnz().a(new azG("proximity:" + var1), azz.class, var3 -> db.jp.m(() -> {
            if (!var2.getAndSet(true)) {
               if (this.coJ) {
                  this.coJ = false;
                  if (!var3.isSuccess()) {
                     LOGGER.error("ProximityTokenRequest ERROR: {}", var3.getError());
                  } else if (!this.bnK() && this.coB.boa() && Objects.equals(var1, this.coK)) {
                     long var4 = this.coB.bof().JoinRoom(var3.bow(), 0.0F, 0.0F, 0.0F, true, true);
                     this.lj("joinProximityPost -> " + var4);
                     if (var4 == -1L) {
                        LOGGER.error("Odin JoinRoom returned -1 for public proximity room!");
                     }

                     this.coI = var4;
                  }
               }
            }
         }));
      }
   }

   @Override
   public boolean bnK() {
      return !atA() ? true : !net.badlion.a.aza.bnA().bnw().isTrue();
   }
}
