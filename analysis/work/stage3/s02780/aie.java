package net.badlion.a;
import mc.*;

import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aie implements Runnable {
   private static final Logger LOGGER = LogManager.getLogger(aie.class);
   private final afR jC;
   private final AtomicBoolean bgG = new AtomicBoolean(false);
   private final AtomicBoolean bgH = new AtomicBoolean(false);
   private final AtomicBoolean bgI = new AtomicBoolean(false);
   private final CountDownLatch bgJ = new CountDownLatch(1);

   public aie(afR var1) {
      this.jC = var1;
   }

   public void aym() {
      if (this.bgG.get()) {
         this.bgG.set(false);
         this.jC.wr().dQ();
         this.bgJ.countDown();
      }

      if (this.bgJ.getCount() == 0L && this.bgH.get()) {
         this.jC.ayp();
         this.bgH.set(false);
         db.getInstance()
            .fJ()
            .a(new aHI().lM(LC.b("Replay Mod")).lN(LC.b("There was an issue loading your Replay File, It may be corrupt!")).a(aHH.a.ERROR).byS());
      }
   }

   @Override
   public void run() {
      this.bgI.set(false);
      LOGGER.info("Started replay playback thread - loading replay file.");

      try {
         this.jC.ayt().cP(1.0F);
         this.jC.ayl();
      } catch (Exception var4) {
         LOGGER.error("Unable to load replay file {}", this.jC.bcp, var4);
         this.bgH.set(true);
         return;
      }

      LOGGER.info("Finished loading replay file. Loading replay world.");
      this.bgG.set(true);

      try {
         this.bgJ.await();
      } catch (InterruptedException var3) {
         LOGGER.debug("Interrupted while waiting for world to load, terminating.");
         return;
      }

      for (UUID var2 : this.jC.bcp.aAE().aAO()) {
         this.jC.wr().a(var2, true);
      }

      LOGGER.info("Finished loading replay world. Starting playback.");
      this.jC.ayt().a(aig.PLAY);
      this.jC.cP(1.0F);
      this.aCe();
      LOGGER.info("Replay playback thread ended.");
   }

   private void aCe() {
      this.bgI.set(true);
      aga var1 = this.jC.ayt();

      while (this.jC.ayu() == aij.PLAYBACK) {
         while (var1.isPaused() || var1.ayU()) {
            try {
               synchronized (this) {
                  this.wait();
               }
            } catch (InterruptedException var12) {
               LOGGER.info("Playback thread killed, replay is over: {}", var12.getMessage());
               return;
            }
         }

         var1.bcJ.lock();

         try {
            aih var2 = var1.ayP();
            aii var3 = var1.ayQ();
            if (var2 != null) {
               ahV var4 = this.jC.wr();
               var4.b(var2.aCj());
               if (var1.ayW()) {
                  db.minecraft.q(() -> {
                     boolean var0 = db.minecraft.Vs();
                     db.minecraft.cT(false);
                     db.minecraft.tick();
                     db.minecraft.cT(var0);
                  });
               }

               if (var2.aCj().dB()) {
                  afX.ayB();
                  afX.ayC();
               }

               if (var3 != null) {
                  db.minecraft.q(() -> db.getInstance().fH().LR().b(var3.aCk()));
               }
            } else {
               LOGGER.info("No packet found for playback, replay is over");
               if (this.jC.ayu() == aij.PLAYBACK) {
                  LOGGER.info("Finished replay playback, pausing replay...");
                  var1.a(aig.END);
               } else {
                  LOGGER.info("Replay ENDED");
               }
            }
         } catch (InterruptedException var13) {
            LOGGER.info("Playback thread killed, replay is over: {}", var13.getMessage());
         } catch (Exception var14) {
            LOGGER.info("Error reading packet for replay, Ending Replay: {}", var14.getMessage());
            LOGGER.catching(var14);
            this.bgH.set(true);
            break;
         } finally {
            var1.bcJ.unlock();
         }
      }
   }

   public AtomicBoolean aCf() {
      return this.bgI;
   }
}
