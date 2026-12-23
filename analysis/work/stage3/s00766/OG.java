package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class OG {
   private static final Logger LOGGER = LogManager.getLogger(OG.class);
   private final OA aDQ;
   private final OD aDR;
   private final OF aDS;
   private final List<aHU> aDT = new ArrayList<>();
   private aHT aDU = null;
   private String aDV = null;
   private boolean loadedSettings = false;
   private long aDW = 0L;

   public OG() {
      this.aDQ = new OA(this);
      this.aDR = new OD(this);
      this.aDS = new OF(this);
   }

   public void a(aJa var1) {
      aJd var2 = (aJd)db.iR.fromJson(var1.bqI(), aJd.class);
      String var3 = var2.getType();
      switch (var3) {
         case "INVITE_RESPONSE":
            this.aDQ.a((aIp)db.iR.fromJson(var2.bqI(), aIp.class));
            break;
         case "INVITE_RECEIVE":
            this.aDQ.a((aIc)db.iR.fromJson(var2.bqI(), aIc.class));
            break;
         case "INVITE_EXPIRE":
            this.aDQ.a((aIb)db.iR.fromJson(var2.bqI(), aIb.class));
            break;
         case "INVITE_RESPONSE_SENDER":
            this.aDQ.a((aIe)db.iR.fromJson(var2.bqI(), aIe.class));
            break;
         case "INVITE_RESPONSE_SUCCESS":
            this.aDQ.a((aIq)db.iR.fromJson(var2.bqI(), aIq.class));
            break;
         case "DISCONNECT":
            this.aDQ.a((aIa)db.iR.fromJson(var2.bqI(), aIa.class));
            break;
         case "PLAYER_KICK_RESPONSE":
            this.aDQ.a((aIs)db.iR.fromJson(var2.bqI(), aIs.class));
            break;
         case "PARTY_LEAVE_RESPONSE":
            this.aDQ.c((aBY)db.iR.fromJson(var2.bqI(), aBY.class));
            break;
         case "PARTY_DISBAND_RESPONSE":
            this.aDQ.d((aBY)db.iR.fromJson(var2.bqI(), aBY.class));
            break;
         case "SYNC":
            this.aDQ.a((aIg)db.iR.fromJson(var2.bqI(), aIg.class));
            break;
         case "ROLE_CHANGE":
            this.aDQ.a((aIf)db.iR.fromJson(var2.bqI(), aIf.class));
            break;
         case "JOIN":
            this.aDQ.a((aId)db.iR.fromJson(var2.bqI(), aId.class));
            break;
         case "PARTY_DISBAND":
            this.aDQ.a((aHZ)db.iR.fromJson(var2.bqI(), aHZ.class));
            break;
         case "ROLE_CHANGE_RESPONSE":
            this.aDQ.b((aIs)db.iR.fromJson(var2.bqI(), aIs.class));
            break;
         case "TEAM_CHANGE_RESPONSE":
            this.aDQ.e((aBY)db.iR.fromJson(var2.bqI(), aBY.class));
            break;
         case "DATA_SYNC_RESPONSE":
            this.aDQ.f((aBY)db.iR.fromJson(var2.bqI(), aBY.class));
            break;
         case "DATA_SYNC":
            this.aDQ.a((aIh)db.iR.fromJson(var2.bqI(), aIh.class));
            break;
         case "OPTIONS_LOAD_RESPONSE":
            this.aDQ.a((aIr)db.iR.fromJson(var2.bqI(), aIr.class));
            break;
         case "OPTIONS_UPDATE_RESPONSE":
            this.aDQ.g((aBY)db.iR.fromJson(var2.bqI(), aBY.class));
            break;
         default:
            LOGGER.warn("Invalid party message type \"" + var2.getType() + "\" received from service.");
      }
   }

   public void load() {
      db.jp.l(new OH(this));
   }

   public void tick() {
      if (this.aDU != null && this.aDW + 3000L < System.currentTimeMillis()) {
         abP.asd();
         this.aDW = System.currentTimeMillis();
      }
   }

   public void dq(boolean var1) {
      this.loadedSettings = var1;
   }

   public boolean Rs() {
      return this.loadedSettings;
   }

   public aHU n(UUID var1) {
      aHU var2 = null;

      for (aHU var4 : this.aDT) {
         if (var4.bzc().equals(var1)) {
            var2 = var4;
            break;
         }
      }

      return var2;
   }

   public List<aHU> Rt() {
      return this.aDT;
   }

   public aHT Ru() {
      return this.aDU;
   }

   public void a(aHT var1) {
      this.aDU = var1;
      if (this.aDU != null && this.aDV != null) {
         this.Rx().dm(this.aDV);
      }
   }

   public String Rv() {
      return this.aDV;
   }

   public void dm(String var1) {
      this.aDV = var1;
   }

   public OA Rw() {
      return this.aDQ;
   }

   public OD Rx() {
      return this.aDR;
   }

   public OF Ry() {
      return this.aDS;
   }

   public void Rz() {
      if (!db.minecraft.isMainThread()) {
         db.minecraft.q(new OI(this));
      } else {
         if (db.getInstance().fI().r(pL.class) != null) {
            db.getInstance().fI().j(pL.class);
         }
      }
   }
}
