package net.badlion.a;
import mc.*;

import mc.io.netty.channel.ChannelHandlerContext;
import mc.io.netty.channel.SimpleChannelInboundHandler;

public class aM extends SimpleChannelInboundHandler<ff> {
   private String fc;

   public aM(String var1) {
      this.fc = var1;
   }

   protected void b(ChannelHandlerContext var1, ff var2) {
      afR var3 = db.getInstance().fC();
      if (var3.isRecording()) {
         if (this.fc.equals("client")) {
            var3.e(new aN(var2));
         } else if (this.fc.equals("server")) {
            var3.a(new aN(var2));
         }
      }

      var1.fireChannelRead(var2);
   }
}
