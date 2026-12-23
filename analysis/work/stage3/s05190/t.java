package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import net.badlion.a.aBu;
import net.badlion.a.aiB;
import net.badlion.a.aiC;
import net.badlion.a.ais;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class t {
   private static final Logger LOGGER = LogManager.getLogger(t.class);
   private static final ExecutorService blS = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("SkyblockAPIThread").build());

   public void gR(String var1) {
      if (var1 != null) {
         blS.submit(() -> {
            UUID var2 = db.minecraft.UP().WI();
            this.b(var1, var2);
         });
      }
   }

   public void b(String var1, UUID var2) {
      try {
         String var3 = db.iR.toJson(new aiB(var2));
         LOGGER.info("Sending skyblock api request: " + var3);
         String var4 = db.getInstance().getWrapper().getLevelHeadBulk(var3);
         LOGGER.info("Got skyblock api response: " + var4);
         aiC var5 = (aiC)db.iR.fromJson(var4, aiC.class);
         if (var5.success) {
            aiC.b var6 = var5.data.get(var1);
            if (var6 != null) {
               if (var6.petMilestoneOresMined != 0.0) {
                  ais.bhq.aFe().oresMined = (int)var6.petMilestoneOresMined;
               }

               if (var6.petMilestoneSeaCreaturesKilled != 0.0) {
                  ais.bhq.aFe().seaCreaturesKilled = (int)var6.petMilestoneSeaCreaturesKilled;
               }

               aiC.a var7 = var6.skillProgress;
               if (var7 != null) {
                  ais.bhf.a(var7);
               }

               ais.bhq.save();
            }
         }
      } catch (Throwable var8) {
         LOGGER.error("An error occurred during a skyblock api request", var8);
      }
   }
}
