package net.hypixel.modapi.packet.impl;
import mc.*;

import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.jetbrains.annotations.ApiStatus.Internal;

public abstract class VersionedPacket implements HypixelPacket {
   protected int version;

   @Internal
   public VersionedPacket(int var1) {
      this.version = var1;
   }

   @Internal
   public VersionedPacket(PacketSerializer var1) {
      this.read(var1);
   }

   protected abstract boolean read(PacketSerializer var1);

   @Override
   public void write(PacketSerializer var1) {
      var1.writeVarInt(this.version);
   }

   public int getVersion() {
      return this.version;
   }

   @Override
   public String toString() {
      return "VersionedPacket{version=" + this.version + '}';
   }
}
