package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aBy extends Thread {
   private static final Logger LOGGER = LogManager.getLogger(aBy.class);
   private volatile long crG = -1L;
   private int crH = 0;

   public aBy() {
      super("HypixelLookupThread");
   }

   public void biu() {
      this.crG = System.currentTimeMillis() + 1000L;
   }

   @Override
   public void run() {
      while (true) {
         if (db.iS.atA() && !db.iS.bEa() && this.crG != -1L && System.currentTimeMillis() >= this.crG) {
            this.crG = -1L;
            boolean var1 = false;

            try {
               UP var2 = db.minecraft.UP();
               UUID var3 = var2.WI();
               String var4 = var2.getName();
               aBy.a var5 = new aBy.a(null);
               var5.uuid = var3;
               String var6 = db.getInstance().getWrapper().getHypixelData(db.iR.toJson(var5));
               aBy.b var7 = (aBy.b)db.iR.fromJson(var6, aBy.b.class);
               var1 = true;
               if (var7.success) {
                  LOGGER.info("Guild Lookup Success: {} members", var7.data.guildMembers.size());
                  db.jp.m(new aBz(this, var7, var3, var4));
               } else {
                  LOGGER.info("Guild Lookup Failed (not in a guild?)");
               }
            } catch (Exception var14) {
               LOGGER.info("Lookup Error: " + var14.getMessage());
            } finally {
               if (!var1) {
                  LOGGER.info("Lookup attempt {} failed", this.crH + 1);
                  if (++this.crH == 3) {
                     this.crH = 0;
                  } else {
                     this.crG = System.currentTimeMillis();
                  }
               } else {
                  this.crH = 0;
               }
            }

            try {
               Thread.sleep(1000L);
            } catch (InterruptedException var13) {
               var13.printStackTrace();
               return;
            }
         } else {
            try {
               Thread.sleep(500L);
            } catch (InterruptedException var15) {
            }
         }
      }
   }

   @aBN
   private static class a {
      public UUID uuid;
      public String type = "GUILD_DATA";

      private a() {
      }
   }

   @aBN
   private static class b {
      public boolean success;
      public aBy.b.a data = new aBy.b.a();

      @aBN
      public static class a {
         public List<UUID> guildMembers = new ArrayList<>();
      }
   }
}
