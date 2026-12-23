package net.hypixel.modapi.handler;
import mc.*;

import net.hypixel.modapi.packet.ClientboundHypixelPacket;

@FunctionalInterface
public interface ClientboundPacketHandler<T extends ClientboundHypixelPacket> {
   void handle(T var1);
}
