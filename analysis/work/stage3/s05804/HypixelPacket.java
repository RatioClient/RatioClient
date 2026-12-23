package net.hypixel.modapi.packet;
import mc.*;

import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public interface HypixelPacket {
   @Internal
   void write(PacketSerializer var1);

   @Internal
   default String getIdentifier() {
      return HypixelModAPI.getInstance().getRegistry().getIdentifier((Class<? extends HypixelPacket>)this.getClass());
   }
}
