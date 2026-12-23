package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonObject;
import java.util.UUID;
import java.util.concurrent.Executor;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ej {
   private static final Logger LOGGER = LogManager.getLogger(ej.class);
   private static final Executor oL = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Emote Message Thread").build());
   private static int oM;
   private static long oN = -1L;

   private ej() {
   }

   public static boolean V(String var0) {
      if ("default".equals(var0)) {
         return true;
      } else if (!"AFK_start".equals(var0) && !"AFK_idle".equals(var0)) {
         net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
         if (var1 == null) {
            return false;
         } else {
            for (aCU var4 : var1.i(aNH.EMOTE)) {
               Emote var5 = db.getInstance().fk().Z(var4.bru());
               if (var5 == null) {
                  LOGGER.debug("Unknown emote found: {}", var4.bru());
               } else if (var5.id.equals(var0)) {
                  return true;
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   public static boolean X(int var0) {
      if (var0 == 11) {
         return true;
      } else {
         net.badlion.clientcommon.type.cosmetics.response.a var1 = db.getInstance().eY().bsc();
         if (var1 == null) {
            return false;
         } else {
            for (aCU var4 : var1.i(aNH.EMOTE)) {
               if (var4.bru() == var0) {
                  return true;
               }
            }

            return false;
         }
      }
   }

   public static int aa(String var0) {
      return db.getInstance().fk().ac(var0);
   }

   public static String Y(int var0) {
      Emote var1 = db.getInstance().fk().Z(var0);
      return var1.id;
   }

   public static void d(int var0, boolean var1) {
      a(var0, var1, 0);
   }

   public static void a(int var0, boolean var1, int var2) {
      LOGGER.info("Send Emote Called: {}", var0);
      if (var0 == -1) {
         net.badlion.clientcommon.type.cosmetics.request.e var8 = new net.badlion.clientcommon.type.cosmetics.request.e(aNH.EMOTE, var0, new JsonObject());
         db.getInstance().eY().a(var8);
      } else if (!X(var0)) {
         LOGGER.info("User does not own emote: {}", var0);
      } else {
         LOGGER.info("Sending emote id: {}", var0);
         if (var0 > 0) {
            JsonObject var3 = new JsonObject();
            var3.addProperty("infinite", var1);
            var3.addProperty("running", db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAllowRunningInEmotes().booleanValue());
            var3.addProperty("keepAlive", var2);
            net.badlion.clientcommon.type.cosmetics.request.e var4 = new net.badlion.clientcommon.type.cosmetics.request.e(aNH.EMOTE, var0, var3);
            db.getInstance().eY().a(var4);
            LOGGER.info("Sent emote to server: {}, infinite: {}, keepAlive: {}", var0, var1, var2);
            if (var2 == 2) {
               if (oN == -1L) {
                  oN = System.currentTimeMillis();
               }

               oM++;
            } else if (var2 == 1) {
               long var5 = System.currentTimeMillis() - oN;
               JsonObject var7 = new JsonObject();
               var7.addProperty("mc_version", db.minecraft.getVersionName());
               var7.addProperty("emote_id", var0);
               var7.addProperty("infinite_emote", var1);
               var7.addProperty("times_played", oM);
               var7.addProperty("time_emoted", var5);
               db.getInstance().fn().a(No.CLIENT_EMOTE_PLAYED, var7);
               oM = 0;
               oN = -1L;
            }
         }
      }
   }

   public static void a(UUID var0, int var1, net.badlion.clientcommon.type.cosmetics.response.g var2) {
      if (db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
         LOGGER.info("Play Emote Called: {} emoteId: {}  infinite: {}", var0, var1, var2.isInfinite());
         if (db.minecraft.kA() != null) {
            LOGGER.debug("World is not null");
            UP var3 = db.minecraft.kA().q(var0);
            if (var3 == null) {
               LOGGER.info("Received emote request for unknown player!");
               return;
            }

            if (var2.bwZ() == 1) {
               var3.YZ();
               return;
            }

            if (var2.bwZ() == 2) {
               var3.cC();
               return;
            }

            Emote var4 = db.getInstance().fk().Z(var1);
            if (var4 != null) {
               if (var2.isInfinite()) {
                  var4.setInfinite();
               } else {
                  var4.resetLoops();
               }

               var4.supportsRunning = var2.isRunning();
               var3.a(var4, var2.bwY());
            }
         }
      }
   }

   public static Executor jU() {
      return oL;
   }
}
