package net.badlion.a;
import mc.*;

import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBE extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBE.class);
   private Queue<net.badlion.clientcommon.type.cosmetics.response.g> crN = new ConcurrentLinkedQueue<>();

   public aBE() {
      super("PlayerUpdateThread");
   }

   @Override
   public void run() {
      while (true) {
         try {
            LOGGER.info("Waiting for player pending update...");
            String var1 = db.getInstance().getWrapper().getPendingPlayerUpdate();
            if (db.getInstance().getWrapper().getBlcVersion().contains("TEST")) {
               LOGGER.info("Got Track Response!");
               LOGGER.info(var1);
            }

            net.badlion.clientcommon.type.cosmetics.response.g var2 = (net.badlion.clientcommon.type.cosmetics.response.g)db.iR
               .fromJson(var1, net.badlion.clientcommon.type.cosmetics.response.g.class);
            this.b(var2);
            LOGGER.info("Got pending update : '" + var1 + "'");
         } catch (Exception var3) {
            LOGGER.info("Error in tracker thread: " + var3.getMessage());
            LOGGER.catching(var3);
         }
      }
   }

   public void b(net.badlion.clientcommon.type.cosmetics.response.g var1) {
      if (var1 != null) {
         if (var1.bwV() != null && var1.bwV()) {
            db.getInstance().getPlayerVisManager().LX();
         } else if (var1.getUuid() != null && var1.brv() != null) {
            if (var1.brv().equals(aNH.EMOTE)) {
               if (db.getInstance().fC().isRecording()) {
                  db.getInstance().fC().ayk().a(var1);
               }

               LOGGER.info(
                  "Got message to play emote cosmetic for "
                     + var1.getUuid()
                     + " type: "
                     + var1.brv().toString()
                     + " cosmetic: "
                     + var1.bwW()
                     + " infinite: "
                     + var1.isInfinite()
                     + " keepAlive: "
                     + var1.bwZ()
               );
               this.crN.add(var1);
            } else if (var1.brv().equals(aNH.SPRAY)) {
               LOGGER.debug("Got message to play spray cosmetic for {} type: {} cosmetic: {}  t{}", var1.getUuid(), var1.brv(), var1.bwW(), var1.bwY());
               aFK var2 = (aFK)db.iR.fromJson(var1.bwX(), aFK.class);
               if (var2.isComplete()) {
                  if (db.getInstance().fC().isRecording()) {
                     db.getInstance().fC().ayk().a(var1);
                  }

                  if (var1.bwY() != null) {
                     var2.az((long)(200.0F - var1.bwY()));
                  } else {
                     var2.az(200L);
                  }

                  db.getInstance().eY().bsE().b(var2);
               } else {
                  LOGGER.warn("Got incomplete spray data.");
               }
            } else if (var1.brv().equals(aNH.CAPE) && var1.bwW() == -1) {
               db.getInstance().fH().LP().addPlayer(var1.getUuid());
            }
         }
      }
   }

   public void bpT() {
      while (!this.crN.isEmpty()) {
         net.badlion.clientcommon.type.cosmetics.response.g var1 = this.crN.poll();
         ej.a(var1.getUuid(), var1.bwW(), var1);
      }
   }
}
