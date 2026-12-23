package mc;
import mc.io.netty.buffer.PooledByteBufAllocator;
import mc.io.netty.channel.Channel;
import mc.io.netty.channel.ChannelException;
import mc.io.netty.channel.ChannelInitializer;
import mc.io.netty.channel.ChannelOption;
import mc.io.netty.handler.timeout.ReadTimeoutHandler;

final class ek$5 extends ChannelInitializer<Channel> {
   ek$5(ek var1) {
      this.val$networkmanager = var1;
   }

   protected void initChannel(Channel var1) {
      try {
         var1.config().setOption(ChannelOption.TCP_NODELAY, true);
      } catch (ChannelException var3) {
      }

      var1.config().setAllocator(PooledByteBufAllocator.DEFAULT);
      var1.pipeline()
         .addLast("timeout", new ReadTimeoutHandler(30))
         .addLast("splitter", new eq())
         .addLast("decoder", new en(fg.b))
         .addLast("prepender", new er())
         .addLast("encoder", new eo(fg.a))
         .addLast("packet_handler", this.val$networkmanager);
   }
}
