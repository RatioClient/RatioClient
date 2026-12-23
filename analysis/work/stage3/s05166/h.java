package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import net.badlion.a.aCE;
import net.badlion.a.aJa;
import net.badlion.a.aJb;
import net.badlion.a.aJd;
import net.badlion.a.ais;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class h {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven.f.class);

   public static void b(aJa var0) {
      aJd var1 = (aJd)db.iR.fromJson(var0.bqI(), aJd.class);
      String var2 = var1.getType();
      ais var3 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      switch (var2) {
         case "CH_SET_WAYPOINT":
         case "CH_SET_WAYPOINTS":
            var3.aDg().c(var2, var1.bqI());
            break;
         case "BETTERMAP_BROADCAST_DATA_CLIENTBOUND":
            aCE var6 = (aCE)db.iR.fromJson(var1.bqI(), aCE.class);
            ais.bhD.aJA().ifPresent(var1x -> var1x.aLe().a(var6));
      }
   }

   public static void g(String var0, Object var1) {
      db.jp.l(() -> {
         try {
            aJd var2 = new aJd(var0, db.iR.toJsonTree(var1).getAsJsonObject());
            aJb var3 = new aJb(db.minecraft.lT().getPlayerUUID(), "client-sync-service", db.iR.toJsonTree(var2).getAsJsonObject());
            String var4 = db.iR.toJson(var3);
            LOGGER.debug("Sending request to client sync service: {}", var4);
            db.getInstance().getWrapper().sendStreamsMessage(var4);
         } catch (Exception var5) {
            LOGGER.catching(var5);
         }
      });
   }
}
