package net.badlion.a;
import mc.*;

import java.io.ByteArrayInputStream;
import java.io.InputStreamReader;
import java.util.Optional;
import java.util.UUID;
import net.badlion.odin.OdinEventCallback;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class azj extends OdinEventCallback {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.azj.class);
   private static final UUID cpl = new UUID(0L, 0L);
   private final azi coB;

   public azj(azi var1) {
      this.coB = var1;
   }

   private net.badlion.a.azc au(long var1) {
      net.badlion.a.azc var3 = this.coB.bnW();
      if (var3 == null) {
         return null;
      } else {
         return var1 != var3.getHandle() ? null : var3;
      }
   }

   @Nullable
   private net.badlion.a.aze g(byte[] var1) {
      if (var1 != null && var1.length != 0) {
         try (InputStreamReader var2 = new InputStreamReader(new ByteArrayInputStream(var1))) {
            net.badlion.a.aze var4 = (net.badlion.a.aze)db.iR.fromJson(var2, net.badlion.a.aze.class);
            net.badlion.a.aze.a var5 = (net.badlion.a.aze.a)db.iR.fromJson(var4.bnO(), net.badlion.a.aze.a.class);
            if (var5 != null) {
               var4.a(var5);
               return var4;
            }

            LOGGER.error("Error loading peer data, extra data is null! {}", var4.bnO());
         } catch (Exception var19) {
            LOGGER.error("Error loading peer data", var19);
         }

         return null;
      } else {
         LOGGER.warn("Received empty peerUserData");
         return null;
      }
   }

   private boolean e(net.badlion.a.azc var1) {
      yE var2 = db.getInstance().fI().r(yE.class);
      if (var2 != null) {
         var2.b(var1);
         return true;
      } else {
         return false;
      }
   }

   protected void handleLog(String var1) {
      ayZ var2 = new ayZ("eventCallback", "handleLog");
      var2.j("logMessage", var1);
      var2.execute();
   }

   protected void handleRoomLog(long var1, String var3) {
      ayZ var4 = new ayZ("eventCallback", "handleRoomLog");
      var4.j("roomHandle", var1);
      var4.j("logMessage", var3);
      var4.execute();
   }

   protected void handleJoined(long var1, String var3, byte[] var4, String var5, long var6, String var8) {
      db.jp.m(() -> {
         net.badlion.a.azc var8x = this.au(var1);
         ayZ var9 = new ayZ("eventCallback", "handleJoined");
         var9.j("roomHandle", var1);
         var9.j("roomId", var3);
         var9.j("customer", var5);
         var9.j("ownPeerId/handle", var6);
         var9.j("ownUserId", var8);
         var9.j("activeRoom", ayZ.d(var8x));
         var9.execute();
         if (var8x != null) {
            net.badlion.a.azb var10 = new net.badlion.a.azb(var6, db.minecraft.lT().getPlayerUUID());
            var10.a(new net.badlion.a.aze(this.coB.boe()));
            var8x.bnI().add(var10);
            this.f(var8x);
            yQ var11 = db.getInstance().fI();
            var11.o(yC.class);
            if (!this.e(var8x)) {
               var11.a(new yE(var11.Ac(), var8x), true);
            }
         }
      });
   }

   protected void handlePeerJoined(long var1, long var3, byte[] var5, String var6) {
      UUID var7;
      try {
         var7 = UUID.fromString(var6);
      } catch (Exception var9) {
         LOGGER.error("Error parsing userId {} {} {}", var1, var3, var6, var9);
         return;
      }

      if (!cpl.equals(var7)) {
         if (!this.coB.b(var1, var7, var3)) {
            net.badlion.a.aze var8 = this.g(var5);
            db.jp.m(() -> {
               net.badlion.a.azc var8x = this.au(var1);
               ayZ var9x = new ayZ("eventCallback", "handlePeerJoined");
               var9x.j("roomHandle", var1);
               var9x.j("peerId/handle", var3);
               var9x.j("userId", var6);
               var9x.j("activeRoom", ayZ.d(var8x));
               if (var8x == null) {
                  var9x.execute();
               } else {
                  net.badlion.a.azb var10 = new net.badlion.a.azb(var3, var7);
                  if (var8 != null) {
                     var10.a(var8);
                     var9x.j("peerData", ayZ.d(var10));
                  } else {
                     LOGGER.warn("Null loaded peer data {} {} {}", var1, var3, var6);
                  }

                  var8x.bnI().add(var10);
                  this.f(var8x);
                  this.e(var8x);
                  if (var8x.bnJ()) {
                     net.badlion.a.aza.bnA().a(var8x.bnH(), var8x.bnI().size());
                  }

                  var9x.execute();
               }
            });
         }
      }
   }

   protected void handlePeerUserDataChanged(long var1, long var3, byte[] var5) {
      net.badlion.a.aze var6 = this.g(var5);
      db.jp.m(() -> {
         net.badlion.a.azc var6x = this.au(var1);
         ayZ var7 = new ayZ("eventCallback", "handlePeerUserDataChanged");
         var7.j("roomHandle", var1);
         var7.j("peerId/handle", var3);
         var7.j("activeRoom", ayZ.d(var6x));
         if (var6x == null) {
            var7.execute();
         } else {
            if (var6 == null) {
               LOGGER.error("Null peer data in handlePeerUserDataChanged {} {}", var1, var3);
               var7.j("peerData", "Loaded peer data is null!");
            } else {
               Optional var8 = var6x.as(var3);
               if (var8.isPresent()) {
                  net.badlion.a.azb var9 = (net.badlion.a.azb)var8.get();
                  var9.a(var6);
                  var7.j("peerData", ayZ.d(var9));
               } else {
                  new ayZ("eventCallback", "noPeerByHandle/handlePeerUserDataChanged").j("roomHandle", var1).j("peerId/handle", var3).execute();
               }
            }

            var7.execute();
         }
      });
   }

   protected void handlePeerLeft(long var1, long var3) {
      if (!this.coB.g(var1, var3)) {
         db.jp.m(() -> {
            net.badlion.a.azc var5 = this.au(var1);
            ayZ var6 = new ayZ("eventCallback", "handlePeerLeft");
            var6.j("roomHandle", var1);
            var6.j("peerId/handle", var3);
            var6.j("activeRoom", ayZ.d(var5));
            var6.execute();
            if (var5 != null) {
               if (var5.bnI().removeIf(var2 -> var2.getHandle() == var3)) {
                  this.f(var5);
                  this.e(var5);
               }
            }
         });
      }
   }

   protected void handleMediaActiveStateChanged(long var1, long var3, long var5, boolean var7) {
      db.jp.m(() -> {
         net.badlion.a.azc var8 = this.au(var1);
         ayZ var9 = new ayZ("eventCallback", "handleMediaActiveStateChanged");
         var9.j("roomHandle", var1);
         var9.j("peerId/handle", var3);
         var9.j("mediaHandle", var5);
         var9.j("active", var7);
         var9.j("activeRoom", ayZ.d(var8));
         var9.execute();
         if (var8 != null) {
            var8.as(var3).ifPresent(var1xx -> var1xx.gU(var7));
         }
      });
   }

   private void f(net.badlion.a.azc var1) {
      this.coB.at(var1.bnI().size() == 1 ? System.currentTimeMillis() : -1L);
   }
}
