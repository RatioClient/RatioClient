package net.hypixel.modapi.packet.impl.serverbound;
import mc.*;

import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public class ServerboundPlayerInfoPacket extends ServerboundVersionedPacket {
   private static final int CURRENT_VERSION = 1;

   public ServerboundPlayerInfoPacket() {
      super(1);
   }

   @Internal
   public ServerboundPlayerInfoPacket(PacketSerializer var1) {
      super(var1);
   }
}
