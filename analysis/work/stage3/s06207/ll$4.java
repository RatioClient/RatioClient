package mc;
import mc.io.netty.channel.Channel;
import mc.io.netty.channel.ChannelException;
import mc.io.netty.channel.ChannelInitializer;
import mc.io.netty.channel.ChannelOption;
import mc.io.netty.handler.timeout.ReadTimeoutHandler;

class ll$4 extends ChannelInitializer<Channel> {
   ll$4(ll var1) {
      this.this$0 = var1;
   }

   protected void initChannel(Channel var1) {
      try {
         var1.config().setOption(ChannelOption.TCP_NODELAY, true);
      } catch (ChannelException var3) {
      }

      var1.pipeline()
         .addLast("timeout", new ReadTimeoutHandler(30))
         .addLast("legacy_query", new lj(this.this$0))
         .addLast("splitter", new eq())
         .addLast("decoder", new en(fg.a))
         .addLast("prepender", new er())
         .addLast("encoder", new eo(fg.b));
      ek var2 = new ek(fg.a);
      ll.a(this.this$0).add(var2);
      var1.pipeline().addLast("packet_handler", var2);
      var2.a(new ln(ll.b(this.this$0), var2));
   }
}
