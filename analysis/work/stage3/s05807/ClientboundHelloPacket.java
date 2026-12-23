package net.hypixel.modapi.packet.impl.clientbound;
import mc.*;

import net.hypixel.data.region.Environment;
import net.hypixel.modapi.packet.ClientboundHypixelPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ClientboundHelloPacket implements ClientboundHypixelPacket {
   private final Environment environment;

   @Internal
   public ClientboundHelloPacket(Environment var1) {
      this.environment = var1;
   }

   @Internal
   public ClientboundHelloPacket(PacketSerializer var1) {
      this.environment = Environment.getById(var1.readVarInt()).orElseThrow(() -> new IllegalArgumentException("Invalid environment ID"));
      var1.discardRemaining();
   }

   @Override
   public void write(PacketSerializer var1) {
      var1.writeVarInt(this.environment.getId());
   }

   public Environment getEnvironment() {
      return this.environment;
   }

   @Override
   public String toString() {
      return "ClientboundHelloPacket{environment=" + this.environment + '}';
   }
}
