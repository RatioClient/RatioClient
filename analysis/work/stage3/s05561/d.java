package net.badlion.clientcommon.type.chat.message.attachments;
import mc.*;

import java.util.Objects;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;

public class d implements MessageAttachment {
   private String csp;

   @Override
   public void setData(String var1) {
      this.csp = var1;
   }

   @Override
   public String toJson() {
      return Objects.requireNonNull(this.csp);
   }

   @Override
   public void bqp() {
      db.getInstance().fJ().a(new aHI().lM(LC.b("Attachment")).lN(LC.b("Downloading Mod Profile")).a(aHH.a.INFO).byS());
   }

   @Override
   public MessageAttachment.Types bqo() {
      return MessageAttachment.Types.MOD_PROFILE;
   }
}
