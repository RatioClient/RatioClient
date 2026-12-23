package net.hypixel.modapi.packet.impl.serverbound;
import mc.*;

import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ServerboundPingPacket extends ServerboundVersionedPacket {
   private static final int CURRENT_VERSION = 1;

   public ServerboundPingPacket() {
      super(1);
   }

   @Internal
   public ServerboundPingPacket(PacketSerializer var1) {
      super(var1);
   }
}
