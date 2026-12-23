package net.hypixel.modapi.packet.impl.serverbound;
import mc.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.hypixel.modapi.packet.PacketRegistry;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

@Internal
public class ServerboundRegisterPacket extends ServerboundVersionedPacket {
   private static final int MAX_IDENTIFIER_LENGTH = 20;
   private static final int MAX_IDENTIFIERS = 5;
   private static final int CURRENT_VERSION = 1;
   private Map<String, Integer> subscribedEvents;

   public ServerboundRegisterPacket(PacketRegistry var1, Set<String> var2) {
      super(1);
      this.subscribedEvents = var1.getEventVersions(var2);
      if (this.subscribedEvents.size() > 5) {
         throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
      }
   }

   public ServerboundRegisterPacket(PacketSerializer var1) {
      super(var1);
   }

   @Override
   protected boolean read(PacketSerializer var1) {
      super.read(var1);
      int var2 = var1.readVarInt();
      if (var2 > 5) {
         throw new IllegalArgumentException("wantedPackets cannot contain more than 5 identifiers");
      } else {
         this.subscribedEvents = new HashMap<>(var2);

         for (int var3 = 0; var3 < var2; var3++) {
            this.subscribedEvents.put(var1.readString(20), var1.readVarInt());
         }

         return true;
      }
   }

   @Override
   public void write(PacketSerializer var1) {
      super.write(var1);
      var1.writeVarInt(this.subscribedEvents.size());

      for (Entry var3 : this.subscribedEvents.entrySet()) {
         var1.writeString((String)var3.getKey(), 20);
         var1.writeVarInt((Integer)var3.getValue());
      }
   }

   public Map<String, Integer> getSubscribedEvents() {
      return Collections.unmodifiableMap(this.subscribedEvents);
   }

   @Override
   public String toString() {
      return "ServerboundRegisterPacket{wantedPackets=" + this.subscribedEvents + "} " + super.toString();
   }
}
