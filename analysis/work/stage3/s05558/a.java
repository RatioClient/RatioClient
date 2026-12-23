package net.badlion.clientcommon.type.chat.message.attachments;
import mc.*;

import net.badlion.a.aBN;

@aBN
public class a {
   private MessageAttachment.Types type;
   private String data;

   public a(MessageAttachment.Types var1, String var2) {
      this.type = var1;
      this.data = var2;
   }

   public MessageAttachment.Types bqo() {
      return this.type;
   }

   public String getData() {
      return this.data;
   }
}
