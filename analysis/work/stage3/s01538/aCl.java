package net.badlion.a;
import mc.*;

import java.net.URI;
import java.util.UUID;
import net.badlion.clientcommon.type.chat.message.attachments.MessageAttachment;

public class aCl implements Wt {
   protected aCd YO;
   private final String uuid;
   protected String username;
   private String message;
   private String messageId;
   private final long date;
   private URI uri;
   private URI csm;
   private int color = -1;
   private aCc userRank = aCc.NONE;
   private MessageAttachment[] csn = null;
   public boolean cso = false;

   public aCl(aCd var1, String var2, String var3, String var4, long var5, int var7, aCc var8, MessageAttachment[] var9) {
      this.YO = var1;
      this.uuid = var2;
      this.username = var3;
      this.message = var4;
      this.date = var5;
      this.color = var7;
      this.userRank = var8;
      this.a(var9);
      this.init();
   }

   public aCl(aCd var1, String var2, String var3, String var4, long var5, int var7, aCc var8) {
      this.YO = var1;
      this.uuid = var2;
      this.username = var3;
      this.message = var4;
      this.date = var5;
      this.color = var7;
      this.userRank = var8;
      this.init();
   }

   public aCl(aCd var1, String var2, String var3, String var4, long var5, int var7) {
      this.YO = var1;
      this.uuid = var2;
      this.username = var3;
      this.message = var4;
      this.date = var5;
      this.color = var7;
      this.init();
   }

   public aCl(aCd var1, String var2, String var3, String var4, long var5, MessageAttachment[] var7) {
      this.YO = var1;
      this.uuid = var2;
      this.username = var3;
      this.message = var4;
      this.date = var5;
      this.a(var7);
      this.init();
   }

   public aCl(aCd var1, String var2, String var3, String var4, long var5) {
      this.YO = var1;
      this.uuid = var2;
      this.username = var3;
      this.message = var4;
      this.date = var5;
      this.init();
   }

   private void init() {
      UUID var1 = UUID.fromString(this.uuid);
      db.getInstance().fo().l(var1, this.username);
   }

   public long getDate() {
      return this.date;
   }

   public aCd bqj() {
      return this.YO;
   }

   public String getUuid() {
      return this.uuid;
   }

   public UUID bqk() {
      return UUID.fromString(this.uuid);
   }

   public String getUsername() {
      return this.username;
   }

   public String getMessageId() {
      return this.messageId;
   }

   public void setMessageId(String var1) {
      this.messageId = var1;
   }

   public void c(URI var1) {
      this.csm = var1;
   }

   public URI bql() {
      return this.csm;
   }

   public String getMessage() {
      return this.message;
   }

   public aCc bqm() {
      return this.userRank;
   }

   public int getColor() {
      return this.color;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   @Override
   public void e(boolean var1, int var2) {
      if (var2 == 15) {
         if (var1) {
            db.minecraft.b(this.uri);
         }

         this.uri = null;
         db.minecraft.k(db.jd.abP().acM());
         db.getInstance().fI().k(iE.class);
      }
   }

   public MessageAttachment[] bqn() {
      return this.csn;
   }

   public void a(MessageAttachment[] var1) {
      this.csn = var1.length > 0 ? var1 : null;
   }
}
