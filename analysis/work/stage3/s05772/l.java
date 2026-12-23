package net.badlion.clientcommon.util;
import mc.*;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.UnknownHostException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.LC;
import net.badlion.a.XP;
import net.badlion.a.Yq;
import net.badlion.a.aGE;
import net.badlion.a.aGH;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;
import net.badlion.a.dh;
import org.apache.commons.lang3.StringUtils;

public abstract class l implements Runnable {
   private static final AtomicInteger cCR = new AtomicInteger(0);
   protected String ip;
   protected int port;
   protected String cCS;
   protected int cCT;
   protected boolean error;
   protected boolean cCU;

   protected abstract void t(String var1);

   protected abstract void d(String var1, boolean var2);

   private String a(aGH var1) {
      int var2 = var1.bxL();
      String var3;
      switch (var2) {
         case -34:
            var3 = LC.b(
               "Please unload or update the following device driver ({0}) and reboot your PC to play with BAC. You can update outdated drivers via the Windows Update functionality. Contact Badlion support if you require further assistance.",
               var1.bxO()
            );
            break;
         case -33:
            var3 = LC.b("BAC is still shutting down from the previous session. Please try rejoining again in a couple of minutes.");
            break;
         case -32:
         case -27:
         case -17:
         case -16:
         case -15:
         case -14:
         case -13:
         case -12:
         case -11:
         case -10:
         case -8:
         case -7:
         case -6:
         case -5:
         case -4:
         case -3:
         default:
            var3 = LC.b("Badlion Client Error {0}", var2);
            break;
         case -31:
            var3 = LC.b("No BAC license can be found. This means that the server does you are trying to join does not have BAC properly setup.");
            break;
         case -30:
            var3 = LC.b("This BAC Server is currently full.");
            break;
         case -29:
            var3 = LC.b("Cannot connect to BAC servers, check your internet connection.");
            break;
         case -28:
            var3 = LC.b("The Badlion Client has detected active macros on your machine. Please disable them completely before using BAC.");
            break;
         case -26:
            var3 = LC.b("You cannot join BAC servers when the Badlion Client Launcher is no longer open");
            break;
         case -25:
            var3 = LC.b("Error connecting to Badlion Servers. Check your internet.");
            break;
         case -24:
            var3 = LC.b("Badlion Anticheat (BAC) could not contact the anticheat servers at the moment. Maybe they are offline? Please try again later.");
            break;
         case -23:
            var3 = LC.b("You have been banned via BAC.");
            if (var1.ban_data != null && var1.ban_data.czD) {
               var3 = var3
                  + "\n"
                  + LC.b("You will be unbanned on {0}", SimpleDateFormat.getDateTimeInstance(1, 2, Locale.US).format(new Date(var1.ban_data.czE)));
            }
            break;
         case -22:
            var3 = LC.b("BAC is not running, try again later.");
            break;
         case -21:
            var3 = LC.b("BAC has encountered an error. Try restarting Minecraft.");
            break;
         case -20:
            var3 = LC.b("BAC wasn't ready due to an update. Please restart your computer.");
            break;
         case -19:
            var3 = LC.b("BAC was unable to start. Try restarting Minecraft.");
            break;
         case -18:
            var3 = LC.b("The Minecraft Client needs an update. Re-Launch your client.");
            break;
         case -9:
            var3 = LC.b("[BAC] Please wait before reconnecting!");
            break;
         case -2:
            int var4 = this.port + 3001;
            var3 = LC.b("Cannot contact BAC servers. Contact the server owner and verify they have port {0} open.", var4);
            break;
         case -1:
            var3 = LC.b("There is a Badlion Client launcher update available. Restart the Badlion Client launcher.");
      }

      return var3;
   }

   private aGH D(String var1, int var2) {
      aGH var3 = (aGH)db.iR.fromJson(db.getInstance().getWrapper().sendInitialHeartbeat(var1, var2, db.minecraft.lT().adu()), aGH.class);
      if (var3.aoi() != null && !var3.aoi().isEmpty()) {
         db.getInstance().getModProfileManager().i(var3.aoi());
         ArrayList var4 = new ArrayList();

         for (Entry var6 : db.getInstance().getModProfileManager().aoi().entrySet()) {
            for (Yq var8 : db.getInstance().getActiveModProfile().getAllMods()) {
               if (var8.getName().equals(var6.getKey())) {
                  var8.handleDisallowedMods((aGE)var6.getValue());
                  if (var6.getValue() != null && ((aGE)var6.getValue()).Tw()) {
                     var4.add(var8.getDisplayName());
                  }
               }
            }
         }

         if (var4.size() > 0) {
            try {
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .lM(LC.b("Disabled Mods"))
                        .lN(LC.b("The following mods are disabled on this server: {0}", StringUtils.join(var4, ", ")))
                        .a(aHH.a.INFO)
                        .byS()
                  );
            } catch (Exception var9) {
            }
         }
      } else {
         db.getInstance().getModProfileManager().i(null);
      }

      if (var3.bxM() != null) {
         this.ip = var3.bxM();
         this.port = var3.bxN();
         this.cCS = var3.bxM();
         this.cCT = var3.bxN();
      } else {
         this.ip = var1;
         this.port = var2;
      }

      return var3;
   }

   @Override
   public void run() {
      Thread.currentThread().setName("Connect Worker Thread" + cCR.incrementAndGet());

      while (this.ip == null) {
         try {
            Thread.sleep(10L);
         } catch (InterruptedException var10) {
            return;
         }
      }

      dh var1 = db.getInstance().getWrapper();
      var1.setPremium(false);
      var1.setCurrentPremiumConnection(null);
      var1.setCurrentIp(null);
      var1.setConnectingHostname(this.ip);
      this.t("Contacting client");
      if (db.getInstance().fr().is1_17AndUp()) {
         InetSocketAddress var2 = db.minecraft.j(this.ip, this.port);
         if (var2 == null) {
            this.d("Unknown host", true);
            this.error = true;
            return;
         }

         this.ip = var2.getHostName();
         this.port = var2.getPort();
      }

      String var11;
      try {
         InetAddress var3 = InetAddress.getByName(this.ip);
         var11 = var3.getHostAddress();
      } catch (UnknownHostException var9) {
         this.d("Unknown host", true);
         this.error = true;
         return;
      }

      this.t("Checking server");
      XP.a var12 = XP.eQ(this.ip + ":" + this.port);
      if (var12.isEnabled()) {
         var1.setPremium(true);
         var1.setCurrentPremiumConnection(var11 + ":" + this.port);
      } else {
         var1.setPremium(false);
         var1.setCurrentPremiumConnection(null);
      }

      if (var1.isPremium()) {
         this.t("Enabling Badlion Anticheat (BAC)");
         if (var11 == null) {
            this.d("Error with BAC connection", false);
            this.error = true;
            var1.setCurrentPremiumConnection(null);
            var1.setPremium(false);
            return;
         }

         var1.setCurrentIp(var11 + ":" + this.port);
         int var4 = 0;
         int var5 = 1337;
         aGH var6 = null;

         while (var5 == 1337) {
            var6 = this.D(var12.akj() ? this.ip : var11, this.port);
            var5 = var6 == null ? 1337 : var6.bxL();

            try {
               Thread.sleep(100L);
            } catch (Exception var8) {
               var8.printStackTrace();
            }

            if (var4++ > 100) {
               break;
            }
         }

         if (var5 != 0) {
            String var7 = this.a(var6);
            this.d(var7, true);
            this.error = true;
            var1.setCurrentPremiumConnection(null);
            var1.setPremium(false);
            return;
         }
      } else {
         var1.setCurrentPremiumConnection(null);
         var1.setPremium(false);
      }

      this.t(null);
      this.cCU = true;
   }

   public boolean isDone() {
      return this.cCU;
   }

   public String vf() {
      return this.ip;
   }

   public int getPort() {
      return this.port;
   }

   public String bAg() {
      return this.cCS;
   }

   public int bAh() {
      return this.cCT;
   }
}
