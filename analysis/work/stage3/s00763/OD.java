package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OD {
   private static final Logger LOGGER = LogManager.getLogger(OD.class);
   private static final String aDz = "PLAYER_INVITE";
   private static final String aDA = "PLAYER_KICK";
   private static final String aDB = "PARTY_LEAVE";
   private static final String aDC = "PARTY_DISBAND";
   private static final String aDD = "ROLE_CHANGE";
   private static final String aDE = "INVITE_RESPONSE";
   private static final String aDF = "TEAM_CHANGE";
   private static final String aDG = "DATA_SYNC";
   private static final String aDH = "OPTIONS_LOAD";
   private static final String aDI = "OPTIONS_UPDATE";
   private static final String aDJ = "REQUEST_PARTY";
   private static final String aDK = "SERVER_CONNECT";
   private static final String aDL = "SERVER_DISCONNECT";
   private final OG kq;
   private final Map<String, Long> aDM = new HashMap<>();

   public OD(OG var1) {
      this.kq = var1;
   }

   private void a(aJd var1) {
      aJb var2 = new aJb(db.minecraft.lT().getPlayerUUID(), "partyservice", db.iR.toJsonTree(var1).getAsJsonObject());
      String var3 = db.iR.toJson(var2);
      LOGGER.debug("Sending request to party: " + var3);
      db.jp.l(new OE(this, var3));
   }

   public void l(UUID var1) {
      if (!this.g("PLAYER_INVITE", 5)) {
         for (aHU var3 : this.kq.Rt()) {
            if (var3.bzf() != null && var3.bzf().equals(var1)) {
               return;
            }
         }

         aIi var4 = new aIi(var1);
         this.a(new aJd("PLAYER_INVITE", db.iR.toJsonTree(var4).getAsJsonObject()));
      }
   }

   public void i(String var1, boolean var2) {
      if (!this.g("PLAYER_INVITE", 5)) {
         if (var2) {
            db.getInstance().fn().a(No.CLIENT_PARTY_MENU_ADD_PLAYER_CLICK, new Np().Qr());
         }

         for (aHU var4 : this.kq.Rt()) {
            if (var4.bzf() != null && var4.bzg().equalsIgnoreCase(var1)) {
               return;
            }
         }

         aIi var5 = new aIi(var1);
         this.a(new aJd("PLAYER_INVITE", db.iR.toJsonTree(var5).getAsJsonObject()));
      }
   }

   public void m(UUID var1) {
      if (!this.g("PLAYER_KICK", 5)) {
         aIj var2 = new aIj(var1);
         this.a(new aJd("PLAYER_KICK", db.iR.toJsonTree(var2).getAsJsonObject()));
      }
   }

   public void Ri() {
      if (!this.g("PARTY_LEAVE", 10)) {
         this.a(new aJd("PARTY_LEAVE", new JsonObject()));
      }
   }

   public void Rj() {
      if (!this.g("PARTY_DISBAND", 10)) {
         this.a(new aJd("PARTY_DISBAND", new JsonObject()));
      }
   }

   public void a(UUID var1, aHX var2) {
      aIl var3 = new aIl(var1, var2);
      this.a(new aJd("ROLE_CHANGE", db.iR.toJsonTree(var3).getAsJsonObject()));
   }

   public void a(aHU var1, boolean var2) {
      if (!this.g("INVITE_RESPONSE", 5)) {
         aIk var3 = new aIk(var1.bzc(), var2);
         this.a(new aJd("INVITE_RESPONSE", db.iR.toJsonTree(var3).getAsJsonObject()));
      }
   }

   public void dm(String var1) {
      if (db.getInstance().fl().Ru() != null) {
         aIn var2 = new aIn(var1);
         this.a(new aJd("TEAM_CHANGE", db.iR.toJsonTree(var2).getAsJsonObject()));
      }

      this.kq.dm(var1);
   }

   public void Rk() {
      if (db.getInstance().fl().Ru() != null) {
         aIn var1 = new aIn("");
         this.a(new aJd("TEAM_CHANGE", db.iR.toJsonTree(var1).getAsJsonObject()));
      }

      this.kq.dm(null);
   }

   public void a(String var1, aHY var2) {
      aIo var3 = new aIo(var1, var2);
      this.a(new aJd("DATA_SYNC", db.iR.toJsonTree(var3).getAsJsonObject()));
   }

   public void Rl() {
      this.a(new aJd("OPTIONS_LOAD", new JsonObject()));
   }

   public boolean Rm() {
      if (this.g("OPTIONS_UPDATE", 2)) {
         return false;
      } else {
         aIm var1 = new aIm(db.getInstance().getWrapper().getActiveModProfile().getRemotePartySettings());
         this.a(new aJd("OPTIONS_UPDATE", db.iR.toJsonTree(var1).getAsJsonObject()));
         return true;
      }
   }

   public void Rn() {
      this.a(new aJd("REQUEST_PARTY", new JsonObject()));
   }

   public void Ro() {
      this.a(new aJd("SERVER_CONNECT", new JsonObject()));
   }

   public void Rp() {
      this.a(new aJd("SERVER_DISCONNECT", new JsonObject()));
   }

   private boolean g(String var1, int var2) {
      Long var3 = this.aDM.get(var1);
      if (var3 != null) {
         if (var3 + var2 * 1000L > System.currentTimeMillis()) {
            db.getInstance().fJ().a(new aHI().lM(LC.b("Parties")).lN(LC.b("Please wait a bit before sending this request again...")).a(aHH.a.ERROR).byS());
            return true;
         }

         this.aDM.remove(var1);
      }

      this.aDM.put(var1, System.currentTimeMillis());
      return false;
   }
}
