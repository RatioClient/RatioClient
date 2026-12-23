package net.hypixel.modapi.packet.impl.serverbound;
import mc.*;

import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.packet.impl.VersionedPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class ServerboundVersionedPacket extends VersionedPacket implements HypixelPacket {
   @Internal
   public ServerboundVersionedPacket(int var1) {
      super(var1);
   }

   @Internal
   public ServerboundVersionedPacket(PacketSerializer var1) {
      super(var1);
   }

   @Override
   protected boolean read(PacketSerializer var1) {
      this.version = var1.readVarInt();
      return true;
   }

   @Override
   public void write(PacketSerializer var1) {
      var1.writeVarInt(this.version);
   }
}
