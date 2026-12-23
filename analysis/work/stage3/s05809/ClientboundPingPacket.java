package net.hypixel.modapi.packet.impl.clientbound;
import mc.*;

import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundPingPacket extends ClientboundVersionedPacket {
   private static final int CURRENT_VERSION = 1;
   private String response;

   @Internal
   public ClientboundPingPacket(String var1) {
      super(1);
      this.response = var1;
   }

   @Internal
   public ClientboundPingPacket(PacketSerializer var1) {
      super(var1);
   }

   @Override
   protected boolean read(PacketSerializer var1) {
      if (!super.read(var1)) {
         return false;
      } else {
         this.response = var1.readString();
         return true;
      }
   }

   @Override
   public void write(PacketSerializer var1) {
      super.write(var1);
      var1.writeString(this.response);
   }

   @Override
   protected int getLatestVersion() {
      return 1;
   }

   public String getResponse() {
      return this.response;
   }

   @Override
   public String toString() {
      return "ClientboundPingPacket{response='" + this.response + '\'' + "} " + super.toString();
   }
}
