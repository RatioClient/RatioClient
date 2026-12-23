package net.badlion.clientcommon.type.chat.message.attachments;
import mc.*;


import net.badlion.a.aBP;

public interface MessageAttachment {
   void setData(String var1);

   void bqp();

   String toJson();

   MessageAttachment.Types bqo();

   @aBP
   public static enum Types {
      MOD_PROFILE("Profile") {
         @Override
         public MessageAttachment createMessageAttachment() {
            return new d();
         }
      };

      private final String displayName;

      private Types(String var3) {
         this.displayName = var3;
      }

      public String getDisplayName() {
         return this.displayName;
      }

      public abstract MessageAttachment createMessageAttachment();
   }
}
