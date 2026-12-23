package net.badlion.a;
import mc.*;

import java.util.UUID;

public class aHU {
   private final UUID cBo;
   private final UUID cBp;
   private final String senderName;
   private final UUID cBq;
   private final String receiverName;

   public aHU(UUID var1, UUID var2, String var3, UUID var4, String var5) {
      this.cBo = var1;
      this.cBp = var2;
      this.senderName = var3;
      this.cBq = var4;
      this.receiverName = var5;
   }

   public UUID bzc() {
      return this.cBo;
   }

   public UUID bzd() {
      return this.cBp;
   }

   public String bze() {
      return this.senderName;
   }

   public UUID bzf() {
      return this.cBq;
   }

   public String bzg() {
      return this.receiverName;
   }
}
