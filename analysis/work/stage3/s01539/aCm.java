package net.badlion.a;
import mc.*;

import java.util.List;

@aBN
public class aCm {
   private String senderUuid;
   private int senderColor;
   private String userName;
   private String message;
   private boolean base64;
   private String channel;
   private aCm.a type;
   private String messageId;
   private long date;
   private String receiverUsername;
   private aCc userRank;
   private String iconURL;
   private List<net.badlion.clientcommon.type.chat.message.attachments.a> attachments;

   public String bqq() {
      return this.senderUuid;
   }

   public int bqr() {
      return this.senderColor;
   }

   public String getUserName() {
      return this.userName;
   }

   public String getMessage() {
      return this.message;
   }

   public boolean bqs() {
      return this.base64;
   }

   public String getChannel() {
      return this.channel;
   }

   public aCm.a bqt() {
      return this.type;
   }

   public String getMessageId() {
      return this.messageId;
   }

   public long getDate() {
      return this.date;
   }

   public String bqu() {
      return this.receiverUsername;
   }

   public aCc bqv() {
      return this.userRank;
   }

   public String bqw() {
      return this.iconURL;
   }

   public List<net.badlion.clientcommon.type.chat.message.attachments.a> getAttachments() {
      return this.attachments;
   }

   public static enum a {
      CHAT,
      EDIT,
      DEL;
   }
}
