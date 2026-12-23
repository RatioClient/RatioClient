package net.badlion.a;
import mc.*;

import mc.io.netty.buffer.Unpooled;
import mc.io.netty.channel.ChannelHandlerContext;
import mc.io.netty.channel.SimpleChannelInboundHandler;
import mc.io.netty.channel.ChannelHandler.Sharable;
import net.hypixel.modapi.HypixelModAPI;
import net.hypixel.modapi.packet.HypixelPacket;
import net.hypixel.modapi.serializer.PacketSerializer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cN extends aKx {
   private static final Logger LOGGER = LogManager.getLogger(cN.class);
   private bcy ix = null;

   @Override
   protected boolean sendPacket(HypixelPacket var1) {
      if (this.ix != null && this.ix.a().g()) {
         em var2 = new em(Unpooled.buffer());
         var1.write(new PacketSerializer(var2));
         this.ix.a(new im(var1.getIdentifier(), var2));
         return true;
      } else {
         LOGGER.warn("Tried to send packet while not connected");
         return false;
      }
   }

   @Override
   public void a(fH var1) {
      if (!db.getInstance().fC().ayv()) {
         ek var2 = (ek)var1.lz().acX();
         this.ix = (bcy)var2.i();
         var2.k.pipeline().addBefore("packet_handler", "hypixel_mod_api_packet_handler", cN.a.iy);
      }
   }

   @Override
   public void a(fI var1) {
      this.ix = null;
   }

   @Sharable
   private static class a extends SimpleChannelInboundHandler<ff<?>> {
      private static final cN.a iy = new cN.a();

      protected void b(ChannelHandlerContext var1, ff<?> var2) {
         var1.fireChannelRead(var2);
         if (var2 instanceof gg) {
            gg var3 = (gg)var2;
            String var4 = var3.a();
            if (HypixelModAPI.getInstance().getRegistry().isRegistered(var4)) {
               em var5 = var3.b();
               var5.retain();
               db.jp.m(() -> {
                  try {
                     HypixelModAPI.getInstance().handle(var4, new PacketSerializer(var5));
                  } catch (Exception var6) {
                     cN.LOGGER.warn("Failed to handle packet {}", var4, var6);
                  } finally {
                     var5.release();
                  }
               });
            }
         }
      }
   }
}
