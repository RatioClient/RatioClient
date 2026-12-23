package net.badlion.a;
import mc.*;

import java.util.UUID;

@aBN
public class aCA {
   private UUID punishedUuid;
   private String punishmentType;
   private int punishmentLevel;
   private String reason;
   private boolean muted;
   private long mutedUntil;
   private int sopLevel;
   private aCA.a relatedMessage;

   public UUID bqy() {
      return this.punishedUuid;
   }

   public String bqz() {
      return this.punishmentType;
   }

   public int bqA() {
      return this.punishmentLevel;
   }

   public String getReason() {
      return this.reason;
   }

   public boolean bnh() {
      return this.muted;
   }

   public long bqB() {
      return this.mutedUntil;
   }

   public int bqC() {
      return this.sopLevel;
   }

   public aCA.a bqD() {
      return this.relatedMessage;
   }

   @aBN
   public static class a {
      private String id;
      private String senderId;
      private String senderUsername;
      private String channel;
      private long date;

      public String getId() {
         return this.id;
      }

      public String bqE() {
         return this.senderId;
      }

      public String bqF() {
         return this.senderUsername;
      }

      public String getChannel() {
         return this.channel;
      }

      public long getDate() {
         return this.date;
      }
   }
}
