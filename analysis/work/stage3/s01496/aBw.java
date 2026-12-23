package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBw extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBw.class);
   private final BlockingQueue<UUID> crF = new LinkedBlockingDeque<>();

   public aBw() {
      super("CosmeticLookupThread");
   }

   public void addPlayer(UUID var1) {
      if (var1.equals(db.minecraft.lT().getPlayerUUID())) {
         List var2 = db.getInstance().eY().bsd();
         if (var2 != null) {
            aDo var3 = new aDo(var2);
            db.getInstance().eY().bsa().put(var1, var3);
            db.getInstance().eY().a(var1, var2);
            db.getInstance().eY().a(var3);
         } else if (!this.crF.contains(var1)) {
            this.crF.add(var1);
         }
      } else if (!this.crF.contains(var1)) {
         this.crF.add(var1);
      }
   }

   @Override
   public void run() {
      int var1 = -1;

      while (true) {
         while (true) {
            if (!this.crF.isEmpty() && var1 == -1) {
               var1 = 5;
            }

            if (this.crF.isEmpty() || var1 != 0) {
               break;
            }

            ArrayList var2 = new ArrayList();
            this.crF.drainTo(var2);

            try {
               LOGGER.debug("Checking players: [{}]", StringUtils.join(var2, ", "));
               String var3 = db.iR.toJson(new aBw.a(var2));
               LOGGER.debug("Checking Players Req: '{}'", var3);
               String var4 = db.getInstance().getWrapper().checkCosmeticsBulk(var3);
               LOGGER.debug("Checking Players Res: '{}'", var4);
               if (!var4.contains("error")) {
                  List var5 = ((aBw.b)db.iR.fromJson(var4, aBw.b.class)).bpR();
                  int var6 = 0;

                  for (UUID var8 : var2) {
                     if (var5.get(var6) != null) {
                        List var9 = ((net.badlion.clientcommon.type.cosmetics.response.c)var5.get(var6)).bwT();
                        Iterator var10 = var9.iterator();

                        while (var10.hasNext()) {
                           aCU var11 = (aCU)var10.next();
                           if (var11.brv() == null) {
                              var10.remove();
                           } else {
                              this.L(var11);
                           }
                        }

                        db.getInstance().eY().bsa().put(var8, new aDo(var9));
                        db.getInstance().eY().a(var8, var9);
                     }

                     var6++;
                  }

                  var1 = -1;
                  break;
               }

               this.crF.addAll(var2);
               LOGGER.info("Error checking players.");
               var1 = -1;
            } catch (UnsatisfiedLinkError var13) {
               LOGGER.error("Error checking capes: ", var13);
               break;
            }
         }

         try {
            if (var1 > 0) {
               var1--;
            }

            Thread.sleep(1000L);
         } catch (InterruptedException var12) {
            LOGGER.catching(var12);
         }
      }
   }

   public void L(aCU var1) {
      if (var1.bry() != null) {
         switch (var1.brv()) {
            case CAPE:
               try {
                  var1.a((aDi)db.iR.fromJson(var1.bry(), aDi.class));
               } catch (Exception var3) {
                  LOGGER.info("Failed to load users cloak data: " + var3.getMessage());
                  LOGGER.catching(var3);
               }
         }
      }
   }

   @aBN
   public class a {
      private List<UUID> uuids;

      public a(List<UUID> var2) {
         this.uuids = var2;
      }
   }

   @aBN
   public class b {
      private List<net.badlion.clientcommon.type.cosmetics.response.c> d;

      public List<net.badlion.clientcommon.type.cosmetics.response.c> bpR() {
         return this.d;
      }
   }
}
