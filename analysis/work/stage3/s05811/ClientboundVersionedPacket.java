package net.hypixel.modapi.packet.impl.clientbound;
import mc.*;

import net.hypixel.modapi.packet.ClientboundHypixelPacket;
import net.hypixel.modapi.packet.impl.VersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class ClientboundVersionedPacket extends VersionedPacket implements ClientboundHypixelPacket {
   @Internal
   public ClientboundVersionedPacket(int var1) {
      super(var1);
   }

   @Internal
   public ClientboundVersionedPacket(PacketSerializer var1) {
      super(var1);
   }

   @Override
   protected boolean read(PacketSerializer var1) {
      this.version = var1.readVarInt();
      return this.isExpectedVersion();
   }

   @Override
   public void write(PacketSerializer var1) {
      var1.writeVarInt(this.version);
   }

   protected abstract int getLatestVersion();

   @Internal
   public boolean isExpectedVersion() {
      return this.getVersion() == this.getLatestVersion();
   }
}
