package net.badlion.a;
import mc.*;

public final class ain implements Cloneable {
   private final long time;
   private byte[] bgM;

   public ain(long var1, byte[] var3) {
      this.time = var1;
      this.bgM = var3;
   }

   public long getTime() {
      return this.time;
   }

   public byte[] getPacketData() {
      return this.bgM;
   }

   public void d(byte[] var1) {
      this.bgM = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ain)) {
         return false;
      } else {
         ain var2 = (ain)var1;
         return this.time != var2.time ? false : var2.getPacketData().length == this.bgM.length;
      }
   }

   @Override
   public int hashCode() {
      int var1 = 1;
      var1 = var1 * 59 + (int)(this.time >>> 32 ^ this.time);
      return var1 * 59 + this.bgM.length;
   }

   @Override
   public String toString() {
      return "PacketData(time=" + this.time + ", packetData=" + this.bgM.length + ")";
   }
}
