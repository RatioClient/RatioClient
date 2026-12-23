package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.apache.commons.lang3.StringUtils;

public class acK {
   private final acB aVZ;
   private final acQ aWt;
   private final Queue<acm.a> aWu = new ConcurrentLinkedQueue<>();
   private acj aWv;
   private acf sessionKey = null;
   private boolean aWw = false;
   private boolean aWx = false;
   private long aWy;
   private long aWz;

   public acK() {
      this.aVZ = aaN.aTz;
      this.aWt = aaN.aTA;
   }

   public acf aty() {
      return this.sessionKey;
   }

   public boolean atz() {
      return this.sessionKey != null;
   }

   public boolean atA() {
      return this.aWw;
   }

   public void eM(boolean var1) {
      this.aWw = var1;
   }

   public boolean isLoggedIn() {
      return this.aWx;
   }

   public long atB() {
      return this.aWy;
   }

   public long atC() {
      return this.aWz;
   }

   public void login() {
      VL var1 = db.minecraft.lT();
      String var2 = var1.adu();
      String var3 = adP.fF(var2 + adP.aut());
      int var4 = this.e(var1.getToken(), var2, var3);
      if (var4 / 100 != 2) {
         this.aVZ.n("&cError {} during authentication: Session servers down?", var4);
      } else {
         adG var5 = aaN.aTB.atJ();
         acr var6 = acr.a(var1.getUsername(), var1.getPlayerUUID(), var3, var5.atX());
         long var7 = aaN.aTD.atM();
         long var9 = var7 + 5000L - System.currentTimeMillis();
         var9 /= 1000L;
         this.aWv = this.aWt.a(new acL(this, var6), var9 < 1L ? 1L : var9);
         if (this.aWv != null && this.aWv.isSuccess()) {
            this.sessionKey = this.aWv.asF();
            this.aWx = true;
            long var11 = this.aWv.asG();
            long var13 = this.aWv.asH();
            this.aWt.a(acQ.a.KEEP_ALIVE, new acM(this), var11, var11);
            this.aWt.a(acQ.a.TIP_WAVE, new acN(this), 0L, var13);
         } else {
            this.aVZ.n("&cError during login: {}", this.aWv == null ? "null" : this.aWv.getCause());
         }
      }
   }

   public void logout() {
      this.ej(-1);
   }

   public void ej(int var1) {
      if (this.aWx) {
         ack var2 = acs.a(this.sessionKey, var1).asT();
         if (!var2.isSuccess()) {
            aaN.LOGGER.warn("Error during logout: {}", var2.getCause());
         }

         this.aWx = false;
         this.sessionKey = null;
         this.aWt.a(acQ.a.KEEP_ALIVE);
         this.aWu.clear();
      }
   }

   private void atD() {
      if (this.atA() && this.aWx) {
         ach var1 = acp.a(this.sessionKey).asQ();
         if (!var1.isSuccess()) {
            aaN.LOGGER.warn("KeepAliveRequest failed: {}", var1.getCause());
         }
      } else {
         this.aWt.a(acQ.a.KEEP_ALIVE);
      }
   }

   private void atE() {
      if (this.atA() && this.aWx) {
         this.aWy = System.currentTimeMillis();
         this.aWz = System.currentTimeMillis() + this.aWv.asH() * 1000L;
         acm var1 = acu.c(this.sessionKey).asW();
         if (var1.isSuccess()) {
            this.aWu.addAll(var1.asL());
            aaN.LOGGER.info("Current tip queue: {}", StringUtils.join(this.aWu.iterator(), ", "));
         } else {
            this.aWu.addAll(acm.asK().asL());
            aaN.LOGGER.info("Failed to fetch tip queue, tipping 'all' instead.");
         }

         long var2 = this.aWv.asI();
         this.aWt.a(acQ.a.TIP_CYCLE, new acO(this), 0L, var2);
      } else {
         this.aWt.a(acQ.a.TIP_WAVE);
      }
   }

   private void atF() {
      if (!this.aWu.isEmpty() && this.atA()) {
         acm.a var1 = this.aWu.poll();
         if (var1 != null) {
            aaN.LOGGER.info("Attempting to tip: {}", var1.toString());
            this.aVZ.fw(var1.asN());
         }
      } else {
         this.aWt.a(acQ.a.TIP_CYCLE);
      }
   }

   private int e(String var1, String var2, String var3) {
      try {
         URL var4 = new URL("https://sessionserver.mojang.com/session/minecraft/join");
         HttpURLConnection var5 = (HttpURLConnection)var4.openConnection();
         var5.setRequestMethod("POST");
         var5.setDoOutput(true);
         JsonObject var6 = new JsonObject();
         var6.addProperty("accessToken", var1);
         var6.addProperty("selectedProfile", var2);
         var6.addProperty("serverId", var3);
         byte[] var7 = var6.toString().getBytes(StandardCharsets.UTF_8);
         var5.setFixedLengthStreamingMode(var7.length);
         var5.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
         var5.connect();

         try (OutputStream var8 = var5.getOutputStream()) {
            var8.write(var7);
         }

         return var5.getResponseCode();
      } catch (IOException var21) {
         return 400;
      }
   }
}
