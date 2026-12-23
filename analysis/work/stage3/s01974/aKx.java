package net.badlion.a;
import mc.*;

import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.HypixelPacket;

public abstract class aKx {
   public aKx() {
      HypixelModAPI.getInstance().setPacketSender(this::sendPacket);
   }

   protected abstract boolean sendPacket(HypixelPacket var1);

   public abstract void a(fH var1);

   public abstract void a(fI var1);
}
