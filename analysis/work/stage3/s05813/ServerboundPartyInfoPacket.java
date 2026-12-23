package net.hypixel.modapi.packet.impl.serverbound;
import mc.*;

import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ServerboundPartyInfoPacket extends ServerboundVersionedPacket {
   private static final int CURRENT_VERSION = 2;

   public ServerboundPartyInfoPacket() {
      super(2);
   }

   @Internal
   public ServerboundPartyInfoPacket(PacketSerializer var1) {
      super(var1);
   }
}
