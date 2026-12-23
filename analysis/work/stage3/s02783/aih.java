package net.badlion.a;
import mc.*;

public class aih {
   private final long timestamp;
   private final afZ bgK;

   public aih(long var1, afZ var3) {
      this.timestamp = var1;
      this.bgK = var3;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public afZ aCj() {
      return this.bgK;
   }

   @Override
   public String toString() {
      return "ReplayPacket(timestamp=" + this.timestamp + ", packet=" + this.bgK + ')';
   }
}
