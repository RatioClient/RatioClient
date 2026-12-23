package net.badlion.a;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;
import net.badlion.clientcommon.main.Launch;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LJ {
   private static final Logger LOGGER = LogManager.getLogger(LJ.class);
   private final Map<aBZ, Queue<aCd>> atn = new ConcurrentHashMap<>();
   private final Map<UUID, String> blockedUsers = new HashMap<>();
   private final Cache<UUID, Byte> ato = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
   private aBZ atp = aBZ.BLC;
   private boolean initialized = false;

   public LJ() {
      for (aBZ var4 : aBZ.values()) {
         this.atn.put(var4, new ConcurrentLinkedQueue<>());
      }

      for (aCb var12 : aCb.values()) {
         this.a(var12);
      }

      for (aBZ var13 : aBZ.values()) {
         ArrayList var5 = new ArrayList<>(this.atn.get(var13));
         if (var5.size() > 0) {
            var13.setSelectedChat((aCd)var5.get(0));
         }
      }
   }

   public void MH() {
      db.jp.l(new LK(this));
   }

   public void w(List<String> var1) {
      aCp var2 = new aCp(-1L, var1);
      this.a(new LR("FETCH_MESSAGES", db.iR.toJsonTree(var2).getAsJsonObject()));
   }

   public void d(String var1, long var2) {
      aCp var4 = new aCp(var2, Collections.singletonList(var1));
      this.a(new LR("FETCH_MESSAGES", db.iR.toJsonTree(var4).getAsJsonObject()));
   }

   public boolean a(aCd var1, String var2, MessageAttachment[] var3) {
      String var4 = var2.trim();
      if (var4.isEmpty()) {
         return true;
      } else if (var4.startsWith("/")) {
         return true;
      } else if (var3 != null && var1.bpZ() != aBZ.BLC_DM) {
         throw new IllegalStateException("Sending an attachment in not allowed category!");
      } else {
         ArrayList var5 = new ArrayList();
         if (var3 != null) {
            for (MessageAttachment var9 : var3) {
               var5.add(new net.badlion.clientcommon.type.chat.message.attachments.a(var9.bqo(), var9.toJson()));
            }
         }

         aCu var10 = new aCu(Base64.getEncoder().encodeToString(var4.getBytes(StandardCharsets.UTF_8)), true, var1.getChannel(), var5);
         this.a(new LR("SEND_MESSAGE", db.iR.toJsonTree(var10).getAsJsonObject()));
         return true;
      }
   }

   public void c(aCl var1) {
      aCo var2 = new aCo("~_~", var1.getMessageId(), false);
      this.a(new LR("EDIT_MESSAGE", db.iR.toJsonTree(var2).getAsJsonObject()));
   }

   public void a(aCd var1) {
      String var2 = var1.bqg();
      if (var2 != null) {
         aCs var3 = new aCs(var1.getChannel(), var2);
         this.a(new LR("READ_MESSAGE", db.iR.toJsonTree(var3).getAsJsonObject()));
      }
   }

   public void b(aCd var1) {
      this.a(var1, !var1.isHidden());
   }

   public void a(aCd var1, boolean var2) {
      aCt var3 = new aCt(var1.getChannel(), var2);
      this.a(new LR("SELECT_CHANNEL", db.iR.toJsonTree(var3).getAsJsonObject()));
   }

   public void a(UUID var1, boolean var2, String var3) {
      aCr var4 = new aCr(var1, var2, "Muted via BLC", 86400000L, var3);
      this.a(new LR("MUTE_USER", db.iR.toJsonTree(var4).getAsJsonObject()));
   }

   public void h(UUID var1) {
      aCn var2 = new aCn(var1, !this.j(var1));
      this.a(new LR("BLOCK_USER", db.iR.toJsonTree(var2).getAsJsonObject()));
   }

   private void a(LR var1) {
      aJb var2 = new aJb(db.minecraft.lT().getPlayerUUID(), "chatservice", db.iR.toJsonTree(var1).getAsJsonObject());
      this.ato.put(var2.bzE(), (byte)0);
      String var3 = db.iR.toJson(var2);
      LOGGER.info("Sending request to chat service: " + var3);
      db.jp.l(new LL(this, var3));
   }

   public void a(aJa var1) {
      LR var2 = (LR)db.iR.fromJson(var1.bqI(), LR.class);
      if (var2.MO() == null || this.ato.getIfPresent(var2.MO()) != null) {
         String var3 = var2.getType();
         switch (var3) {
            case "SEND_MESSAGE_RESPONSE":
               aBY var5 = (aBY)db.iR.fromJson(var2.bqI(), aBY.class);
               this.b(var5);
               break;
            case "EDIT_MESSAGE_RESPONSE":
               aCw var6 = (aCw)db.iR.fromJson(var2.bqI(), aCw.class);
               this.a(var6);
               break;
            case "FETCH_CHANNELS_RESPONSE":
               aCy var7 = (aCy)db.iR.fromJson(var2.bqI(), aCy.class);
               this.a(var7);
               break;
            case "FETCH_BLOCKED_USERS":
               aCx var8 = (aCx)db.iR.fromJson(var2.bqI(), aCx.class);
               this.a(var8);
               break;
            case "FETCH_MESSAGES_RESPONSE":
               aCz var9 = (aCz)db.iR.fromJson(var2.bqI(), aCz.class);
               this.a(var9);
               break;
            case "SELECT_CHANNEL_RESPONSE":
               aCC var10 = (aCC)db.iR.fromJson(var2.bqI(), aCC.class);
               this.a(var10);
               break;
            case "MUTE_USER_RESPONSE":
               aCB var11 = (aCB)db.iR.fromJson(var2.bqI(), aCB.class);
               this.a(var11);
               break;
            case "MESSAGE_RECEIVE":
               aCm var12 = (aCm)db.iR.fromJson(var2.bqI(), aCm.class);
               this.a(var12, false);
               break;
            case "BLOCK_USER_RESPONSE":
               aCv var13 = (aCv)db.iR.fromJson(var2.bqI(), aCv.class);
               this.a(var13);
         }
      }
   }

   private void b(aBY var1) {
      if (!var1.isSuccess()) {
         boolean var2 = this.cY(var1.getErrorMessage());
         if (!var2) {
            String var4 = var1.getErrorMessage();
            String var3;
            switch (var4) {
               case "SPAM":
                  var3 = LC.b("Please do not spam the channel!");
                  break;
               case "SPAM_REPEAT":
                  var3 = LC.b("Please do not repeat the same message!");
                  break;
               case "INVALID_CHANNEL":
                  var3 = LC.b("That channel does not exists!");
                  break;
               case "UNKNOWN":
                  var3 = LC.b("Failed to send message: unknown error");
                  break;
               case "INVALID_ATTACHMENT":
                  var3 = LC.b("One or more of the attachments is not allowed or invalid!");
                  break;
               default:
                  return;
            }

            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat")).lN(var3).byS());
         }
      }
   }

   private void a(aCw var1) {
      if (var1.isSuccess() && !var1.bqx()) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Chat")).lN(LC.b("You've deleted the message")).a(aHH.a.SUCCESS).byS());
      } else {
         String var3 = var1.getErrorMessage();
         String var2;
         switch (var3) {
            case "NOT_FOUND":
               var2 = LC.b("Message not found");
               break;
            case "NOT_ALLOWED":
               var2 = LC.b("You are not allowed to do this");
               break;
            case "UNKNOWN":
               var2 = LC.b("Unknown error");
               break;
            case "INVALID_ATTACHMENT":
               var2 = LC.b("One or more of the attachments is not allowed or invalid");
               break;
            default:
               return;
         }

         db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat")).lN(LC.b("Failed to delete message: {0}", var2)).byS());
      }
   }

   private void a(aCy var1) {
      if (!this.initialized) {
         if (var1.isSuccess()) {
            for (aCd var3 : this.atn.get(aBZ.BLC)) {
               var3.setHidden(!var1.pC().contains(var3.getChannel()));
               if (aBZ.BLC.getSelectedChat() == null) {
                  aBZ.BLC.setSelectedChat(var3);
               }
            }

            this.initialized = true;
            this.w(var1.pC());
         }
      }
   }

   private void a(aCx var1) {
      if (var1.MN() != null) {
         this.blockedUsers.putAll(var1.MN());
      }
   }

   private void a(aCz var1) {
      aCd var2 = this.cZ(var1.getChannel());
      if (var2 != null) {
         boolean var3 = var2.atq().size() > 0;
         yM var4 = db.getInstance().fI().r(iE.class);
         if (var1.atq() == null) {
            var2.hb(true);
            if (var4 != null) {
               ((iE)var4).pH();
            }
         } else {
            for (aCm var6 : var1.atq()) {
               this.a(var6, true);
            }

            boolean var9 = false;
            boolean var10 = false;
            boolean var7 = false;
            var2.bqc();
            if (var4 != null) {
               var2.bqa();
            }

            boolean var8 = var2.bqd();
            var2.hb(false);
            if (var2.isSelected()) {
               var9 = true;
               var10 = var8 && var3;
            } else if (this.atp.equals(var2.bpZ())) {
               var7 = true;
            }

            if (var4 != null) {
               this.a(var4, var9, var10, var7);
            }
         }
      }
   }

   private void a(aCC var1) {
      aCd var2 = this.cZ(var1.getChannel());
      if (var2 == null) {
         LOGGER.warn("Could not find chat channel to update: {}", var1.getChannel());
      } else if (!var1.isSuccess()) {
         String var3;
         if (var1.bqH()) {
            var3 = LC.b("Failed to subscribe to channel {0}", var2.getName());
         } else {
            var3 = LC.b("Failed to unsubscribe from channel {0}", var2.getName());
         }

         db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat")).lN(var3).byS());
      } else {
         var2.setHidden(!var1.bqH());
         if (!var2.isHidden()) {
            var2.bpZ().setSelectedChat(var2);
            this.c(var2);
            var2.bqe();
            db.minecraft.q(new LM(this));
         }
      }
   }

   private void a(aCB var1) {
      if (var1.isSuccess()) {
         String var5;
         if (var1.bqG()) {
            var5 = LC.b("Successfully muted the user!");
         } else {
            var5 = LC.b("Successfully unmuted the user!");
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Chat")).lN(var5).a(aHH.a.SUCCESS).byS());
      } else {
         String var3 = var1.getErrorMessage();
         String var2;
         switch (var3) {
            case "NOT_ALLOWED":
               var2 = LC.b("You are not allowed to do this");
               break;
            case "ALREADY_MUTED":
               var2 = LC.b("User is already muted");
               break;
            case "NOT_MUTED":
               var2 = LC.b("User is not muted");
               break;
            case "UNKNOWN":
               var2 = LC.b("Unknown error");
               break;
            default:
               return;
         }

         if (var1.bqG()) {
            var3 = LC.b("Failed to mute user: {0}", var2);
         } else {
            var3 = LC.b("Failed to unmute user: {0}", var2);
         }

         db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat")).lN(var3).byS());
      }
   }

   private void a(aCm var1, boolean var2) {
      String var3 = var1.bqq();
      if (!this.blockedUsers.containsKey(UUID.fromString(var3))) {
         String var4 = var1.getUserName();
         String var5 = var1.getChannel();
         MessageAttachment[] var6 = null;
         if (var1.getAttachments() != null) {
            var6 = new MessageAttachment[var1.getAttachments().size()];

            for (int var7 = 0; var7 < var6.length; var7++) {
               net.badlion.clientcommon.type.chat.message.attachments.a var8 = var1.getAttachments().get(var7);
               MessageAttachment var9 = var8.bqo().createMessageAttachment();
               var9.setData(var8.toString());
               var6[var7] = var9;
            }
         }

         String var21 = Launch.BADLION_UUID.toString();
         if (!var3.isEmpty()) {
            Object var22 = this.cZ(var5);
            if (var22 == null && var5.startsWith("DM:")) {
               String[] var23 = var5.replace("DM:", "").split(":");
               if (var23.length == 2) {
                  String var10 = var23[0].equals(var21) ? var23[1] : var23[0];
                  var22 = new aCj(aBZ.BLC_DM, var3.equals(var21) ? var1.bqu() : var4, UUID.fromString(var10), var5);
                  this.a(aBZ.BLC_DM, (aCd)var22);
               }
            }

            if (var22 == null) {
               LOGGER.debug("Chat is null");
               return;
            }

            if (((aCd)var22).isHidden() && var5.startsWith("DM:")) {
               ((aCd)var22).setHidden(false);
            }

            yM var24 = db.getInstance().fI().r(iE.class);
            String var25 = var1.bqs() ? new String(Base64.getDecoder().decode(var1.getMessage()), StandardCharsets.UTF_8) : var1.getMessage();
            String var11 = var1.getMessageId();
            aCm.a var12 = var1.bqt();
            long var13 = var1.getDate();
            aCc var15 = var1.bqv();
            if (var15 == null) {
               var15 = aCc.NONE;
            }

            switch (var12) {
               case CHAT:
                  aCl var16 = null;
                  if (var3.equals("00000000-0000-0000-0000-000000000000")) {
                     if (this.cY(var25)) {
                        return;
                     }

                     if (var25.startsWith("MUTE")) {
                        String[] var27 = var25.split(" ");
                        var16 = new aCl(
                           (aCd)var22, "eef55197-d8f8-46d9-bab6-57818e38484d", var4, LC.b("{0} has been muted.", var27[1]), var13, var1.bqr(), var15, var6
                        );
                        var16.setMessageId(var11);
                        ((aCd)var22).a(var16, var2);
                     }
                  } else {
                     URI var28 = null;
                     if (var1.bqw() != null) {
                        try {
                           String var30 = var1.bqw();
                           if (var30 != null && !var30.isEmpty()) {
                              var28 = new URI(var30);
                           }
                        } catch (URISyntaxException var20) {
                           LOGGER.warn("Something went wrong trying to set a link to a chat icon!", var20);
                        }
                     }

                     var16 = new aCl((aCd)var22, var3, var4, var25, var13, var1.bqr(), var15, var6);
                     var16.setMessageId(var11);
                     var16.c(var28);
                     ((aCd)var22).a(var16, var2);
                  }

                  if (var24 != null && !var2 && ((aCd)var22).isSelected() && ((aCd)var22).bpZ() == this.atp) {
                     db.minecraft.q(new LN(this, var24, var16));
                     return;
                  }
                  break;
               case EDIT:
                  for (aCl var29 : ((aCd)var22).atq()) {
                     if (var11.equals(var29.getMessageId())) {
                        var29.setMessage(var25);
                     }
                  }
                  break;
               case DEL:
                  aCl var17 = null;

                  for (aCl var19 : ((aCd)var22).atq()) {
                     if (var19.getMessageId().equals(var11)) {
                        var17 = var19;
                        break;
                     }
                  }

                  ((aCd)var22).atq().remove(var17);
            }

            if (((aCd)var22).isSelected() && !var2 && var24 != null) {
               db.minecraft.q(new LO(this, var24));
            }
         }
      }
   }

   private void a(aCv var1) {
      if (!var1.isSuccess()) {
         String var12 = var1.getErrorMessage();
         String var10;
         switch (var12) {
            case "BAD_REQUEST":
               var10 = LC.b("Something went wrong trying to block the user");
               break;
            case "BLOCK_SELF":
               var10 = LC.b("You cannot block yourself!");
               break;
            case "BLOCK_STAFF":
               var10 = LC.b("You cannot block staff members!");
               break;
            case "UNKNOWN":
               var10 = LC.b("Unknown error");
               break;
            default:
               return;
         }

         if (var1.isBlocking()) {
            var12 = LC.b("Failed to block user: {0}", var10);
         } else {
            var12 = LC.b("Failed to block user: {0}", var10);
         }

         db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Chat")).lN(var12).byS());
      } else {
         String var2;
         if (var1.isBlocking()) {
            var2 = LC.b("Successfully blocked the user!");
            this.blockedUsers.put(var1.getUuid(), var1.getUsername());
            aGa var3 = db.getInstance().eZ().e(var1.getUuid());
            if (var3 != null) {
               aCd var4 = this.i(var3.getUuid());
               if (var4 != null) {
                  aBZ var5 = this.MI();
                  boolean var6 = var4.isSelected();
                  this.atn.get(var5).remove(var4);
                  if (var6) {
                     boolean var7 = false;

                     for (aCd var9 : this.atn.get(var5)) {
                        if (!var9.isHidden()) {
                           var5.setSelectedChat(var9);
                           var7 = true;
                           break;
                        }
                     }

                     if (!var7) {
                        var5.setSelectedChat(null);
                     }
                  }

                  yM var15 = db.getInstance().fI().r(iE.class);
                  if (var15 != null) {
                     ((iE)var15).pE();
                     if (var6) {
                        ((iE)var15).pF();
                     }
                  }
               }
            }
         } else {
            var2 = LC.b("Successfully unblocked the user!");
            this.blockedUsers.remove(var1.getUuid());
         }

         db.getInstance().fJ().a(new aHI().lM(LC.b("Chat")).lN(var2).a(aHH.a.SUCCESS).byS());
         yM var11 = db.getInstance().fI().r(iE.class);
         if (var11 != null) {
            this.a(var11, true, false, false);
         }
      }
   }

   private void a(aCb var1) {
      aCi var2 = new aCi(aBZ.BLC, var1.getName(), var1.getChannel(), var1.getIcon());
      this.a(aBZ.BLC, var2);
   }

   private void a(yM var1, boolean var2, boolean var3, boolean var4) {
      db.minecraft.q(new LP(this, var1, var2, var3, var4));
   }

   private boolean cY(String var1) {
      if (var1.equals("UNMUTED")) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Chat")).lN(LC.b("You have been unmuted")).a(aHH.a.WARNING).byS());
         return true;
      } else if (!var1.startsWith("MUTED")) {
         return false;
      } else {
         String[] var2 = var1.split(" ");
         if (var2.length >= 3) {
            Date var3 = new Date(Integer.parseInt(var2[1]));
            SimpleDateFormat var4 = new SimpleDateFormat("dd-MM-yy");
            StringBuilder var5 = new StringBuilder();

            for (int var6 = 2; var6 < var2.length; var6++) {
               var5.append(var2[var6]).append(" ");
            }

            db.getInstance()
               .fJ()
               .a(new aHI().lM(LC.b("Chat")).lN(LC.b("You have been muted until {0}. Reason: {1}", var4.format(var3), var5.toString())).a(aHH.a.WARNING).byS());
         }

         return true;
      }
   }

   public boolean a(String var1, UUID var2) {
      if (this.blockedUsers.containsKey(var2)) {
         db.getInstance()
            .fJ()
            .a(new aHI().lM(LC.b("Chat")).lN(LC.b("You cannot message this friend as you have them on your block list!")).a(aHH.a.ERROR).byS());
         return false;
      } else {
         ArrayList var3 = new ArrayList();
         var3.add(var2.toString());
         var3.add(Launch.BADLION_UUID.toString());
         Collections.sort(var3);
         Object var4 = this.a(aBZ.BLC_DM, "DM:" + (String)var3.get(0) + ":" + (String)var3.get(1));
         if (var4 == null) {
            var4 = new aCj(aBZ.BLC_DM, var1, var2, "DM:" + (String)var3.get(0) + ":" + (String)var3.get(1));
            this.a(aBZ.BLC_DM, (aCd)var4);
            ((aCd)var4).bqe();
         } else if (((aCd)var4).atq().isEmpty()) {
            ((aCd)var4).bqe();
         }

         aBZ.BLC_DM.setSelectedChat((aCd)var4);
         this.c((aCd)var4);
         return true;
      }
   }

   public void c(aCd var1) {
      aBZ var2 = var1.bpZ();
      ArrayList var3 = new ArrayList<>(this.atn.get(var2));
      var3.remove(var1);
      var3.add(0, var1);
      this.atn.get(var2).clear();
      this.atn.get(var2).addAll(var3);
   }

   public void a(aBZ var1, aCd var2) {
      this.atn.get(var1).add(var2);
   }

   public void b(aBZ var1) {
      this.atp = var1;
   }

   public aBZ MI() {
      return this.atp;
   }

   public aCd cZ(String var1) {
      for (aBZ var5 : aBZ.values()) {
         aCd var6 = this.a(var5, var1);
         if (var6 != null) {
            return var6;
         }
      }

      return null;
   }

   public aCd a(aBZ var1, String var2) {
      for (aCd var4 : this.atn.get(var1)) {
         if (var4.getChannel().equals(var2)) {
            return var4;
         }
      }

      return null;
   }

   public aCd i(UUID var1) {
      for (aCd var3 : this.atn.get(aBZ.BLC_DM)) {
         if (var3 instanceof aCj && ((aCj)var3).getUuid().equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public List<aCd> MJ() {
      ArrayList var1 = new ArrayList();

      for (aCd var3 : this.atn.get(aBZ.BLC)) {
         if (var3.isHidden()) {
            var1.add(var3);
         }
      }

      return var1;
   }

   public boolean MK() {
      for (aCd var2 : this.atn.get(aBZ.BLC)) {
         if (var2.getNumberOfUnreadMessages() > 0) {
            return true;
         }
      }

      return false;
   }

   public boolean ML() {
      for (aCd var2 : this.atn.get(aBZ.BLC_DM)) {
         if (var2.getNumberOfUnreadMessages() > 0) {
            return true;
         }
      }

      return false;
   }

   public Map<aBZ, Queue<aCd>> MM() {
      return this.atn;
   }

   public boolean j(UUID var1) {
      return this.blockedUsers.containsKey(var1);
   }

   public Map<UUID, String> MN() {
      return this.blockedUsers;
   }
}
